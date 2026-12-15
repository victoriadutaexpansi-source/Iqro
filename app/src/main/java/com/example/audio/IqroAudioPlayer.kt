package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import com.example.R
import com.example.data.model.IqroTile
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

data class IqroAudioState(
  val isPlaying: Boolean = false,
  val isSequenceActive: Boolean = false,
  val activeTileId: String? = null,
  val isBuffering: Boolean = false,
  val statusMessage: String? = null,
)

class IqroAudioPlayer(context: Context) {
  private val appContext = context.applicationContext
  private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

  @Volatile private var tts: TextToSpeech? = null
  @Volatile private var greetingPlayer: MediaPlayer? = null
  @Volatile private var isTtsReady = false
  @Volatile private var isIndonesianSupported = false
  @Volatile private var selectedIndonesianVoice: Voice? = null
  @Volatile private var activeVoicePitch: Float = FALLBACK_BOY_PITCH

  private val _state = MutableStateFlow(IqroAudioState())
  val state: StateFlow<IqroAudioState> = _state.asStateFlow()

  private var sequenceTiles: List<IqroTile> = emptyList()
  private var sequenceIndex: Int = 0
  private var currentSpeed: Float = 0.85f
  private var advanceJob: Job? = null

  init {
    try {
      val engine =
        TextToSpeech(appContext) { status ->
          if (status == TextToSpeech.SUCCESS) {
            scope.launch(Dispatchers.IO) {
              configureIndonesianBoyVoice()
              isTtsReady = true
            }
          }
        }
      engine.setOnUtteranceProgressListener(
        object : UtteranceProgressListener() {
          override fun onStart(utteranceId: String?) {}

          override fun onDone(utteranceId: String?) {
            scope.launch { handlePlaybackFinished() }
          }

          @Deprecated("Deprecated in Java")
          override fun onError(utteranceId: String?) {
            scope.launch { handlePlaybackFinished() }
          }

          override fun onError(utteranceId: String?, errorCode: Int) {
            scope.launch { handlePlaybackFinished() }
          }
        }
      )
      tts = engine
    } catch (_: Throwable) {
      isTtsReady = false
    }
  }

  private fun configureIndonesianBoyVoice() {
    val engine = tts ?: return
    try {
      val idLocale = Locale("id", "ID")
      val idRegionCheck = engine.isLanguageAvailable(idLocale)
      val idLangCheck = engine.isLanguageAvailable(Locale("id"))
      isIndonesianSupported =
        idRegionCheck >= TextToSpeech.LANG_AVAILABLE || idLangCheck >= TextToSpeech.LANG_AVAILABLE

      if (idRegionCheck >= TextToSpeech.LANG_AVAILABLE) {
        engine.language = idLocale
      } else if (idLangCheck >= TextToSpeech.LANG_AVAILABLE) {
        engine.language = Locale("id")
      }

      selectedIndonesianVoice = pickBestIndonesianBoyVoice(engine)
      selectedIndonesianVoice?.let { voice ->
        try {
          engine.voice = voice
        } catch (_: Throwable) {}
      }
      activeVoicePitch =
        if (selectedIndonesianVoice != null && isKnownMaleVoiceName(selectedIndonesianVoice!!.name)) {
          BOY_FROM_MALE_PITCH
        } else {
          FALLBACK_BOY_PITCH
        }
      engine.setPitch(activeVoicePitch)
    } catch (_: Throwable) {
      activeVoicePitch = FALLBACK_BOY_PITCH
    }
  }

  private fun isKnownMaleVoiceName(name: String): Boolean {
    val lower = name.lowercase(Locale.ROOT)
    return (lower.contains("male") && !lower.contains("female")) ||
      lower.contains("idd") ||
      lower.contains("ide") ||
      lower.contains("-b-") ||
      lower.contains("-d-") ||
      lower.endsWith("-b") ||
      lower.endsWith("-d")
  }

  private fun pickBestIndonesianBoyVoice(engine: TextToSpeech): Voice? {
    val voices =
      try {
        engine.voices.orEmpty()
      } catch (_: Throwable) {
        emptySet()
      }

    val indonesianVoices =
      voices.filter { voice ->
        voice.locale?.language.equals("id", ignoreCase = true) ||
          voice.name.startsWith("id-", ignoreCase = true) ||
          voice.name.startsWith("in-", ignoreCase = true)
      }
    if (indonesianVoices.isEmpty()) return null

    return indonesianVoices.maxByOrNull { voice ->
      val lowerName = voice.name.lowercase(Locale.ROOT)
      var score = 0
      if (!voice.isNetworkConnectionRequired) score += 50
      if (voice.locale?.country.equals("ID", ignoreCase = true)) score += 20
      if (voice.quality >= Voice.QUALITY_NORMAL) score += 15
      if (voice.latency <= Voice.LATENCY_NORMAL) score += 10
      // Prefer male Indonesian voices (e.g., idd/ide or -b/-d) for warm, clear pronunciation
      if (isKnownMaleVoiceName(lowerName)) {
        score += 40
      }
      if (
        lowerName.contains("female") ||
          lowerName.contains("idc") ||
          lowerName.contains("dfz") ||
          lowerName.contains("-a-") ||
          lowerName.contains("-c-") ||
          lowerName.endsWith("-a") ||
          lowerName.endsWith("-c")
      ) {
        score -= 25
      }
      score
    }
  }

  fun playTile(tile: IqroTile, speed: Float) {
    stop()
    currentSpeed = speed
    sequenceTiles = listOf(tile)
    sequenceIndex = 0
    _state.update {
      it.copy(
        isPlaying = true,
        isSequenceActive = false,
        activeTileId = tile.id,
        statusMessage = null,
      )
    }
    startCurrentTile()
  }

  fun playLessonSequence(tiles: List<IqroTile>, startIndex: Int = 0, speed: Float) {
    if (tiles.isEmpty()) return
    stop()
    currentSpeed = speed
    sequenceTiles = tiles
    sequenceIndex = startIndex.coerceIn(0, tiles.lastIndex)
    _state.update {
      it.copy(
        isPlaying = true,
        isSequenceActive = true,
        activeTileId = tiles[sequenceIndex].id,
        statusMessage = null,
      )
    }
    startCurrentTile()
  }

  fun speakRaw(arabic: String, phoneticFallback: String, speed: Float = 0.85f) {
    stop()
    currentSpeed = speed
    speakViaIndonesianBoyTts(phoneticText = phoneticFallback, utteranceId = "raw_demo")
  }

  fun playElhasiqGreeting() {
    stop()
    scope.launch(Dispatchers.IO) {
      try {
        val afd = appContext.resources.openRawResourceFd(R.raw.sfx_elhasiq_mengaji)
        val mp =
          MediaPlayer().apply {
            setAudioAttributes(
              AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .build()
            )
            setOnPreparedListener { player ->
              try {
                player.start()
              } catch (_: Throwable) {
                releaseGreetingPlayer()
              }
            }
            setOnCompletionListener { releaseGreetingPlayer() }
            setOnErrorListener { _, _, _ ->
              releaseGreetingPlayer()
              true
            }
          }
        greetingPlayer = mp
        afd.use { descriptor ->
          mp.setDataSource(descriptor.fileDescriptor, descriptor.startOffset, descriptor.length)
        }
        mp.prepareAsync()
      } catch (_: Throwable) {
        releaseGreetingPlayer()
      }
    }
  }

  private fun releaseGreetingPlayer() {
    val mp = greetingPlayer
    greetingPlayer = null
    if (mp != null) {
      try {
        if (mp.isPlaying) mp.stop()
      } catch (_: Throwable) {}
      try {
        mp.release()
      } catch (_: Throwable) {}
    }
  }

  fun clearStatusMessage() {
    _state.update { it.copy(statusMessage = null) }
  }

  fun stop() {
    advanceJob?.cancel()
    advanceJob = null
    releaseGreetingPlayer()
    try {
      tts?.stop()
    } catch (_: Exception) {}
    _state.update {
      IqroAudioState(isPlaying = false, isSequenceActive = false, activeTileId = null)
    }
  }

  fun release() {
    stop()
    scope.cancel()
    try {
      tts?.shutdown()
    } catch (_: Exception) {}
    tts = null
  }

  private fun startCurrentTile() {
    val tile = sequenceTiles.getOrNull(sequenceIndex)
    if (tile == null) {
      stop()
      return
    }

    _state.update {
      it.copy(
        isPlaying = true,
        activeTileId = tile.id,
        isBuffering = false,
      )
    }

    speakViaIndonesianBoyTts(phoneticText = tile.ttsPhonetic, utteranceId = "tile_${tile.id}")
  }

  private fun speakViaIndonesianBoyTts(phoneticText: String, utteranceId: String) {
    val engine = tts
    if (!isTtsReady || engine == null) {
      _state.update {
        it.copy(
          isPlaying = false,
          isSequenceActive = false,
          statusMessage = "Suara anak laki-laki sedang disiapkan, coba ketuk sekali lagi.",
        )
      }
      return
    }

    val cleanIndonesianText = normalizeIndonesianPhonetic(phoneticText)
    try {
      engine.setPitch(activeVoicePitch)
      engine.setSpeechRate(currentSpeed.coerceIn(0.65f, 1.15f))
      val result = engine.speak(cleanIndonesianText, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
      if (result == TextToSpeech.ERROR) {
        handlePlaybackFinished()
      }
    } catch (_: Throwable) {
      handlePlaybackFinished()
    }
  }

  private fun normalizeIndonesianPhonetic(raw: String): String {
    return raw
      .replace("ḥ", "h")
      .replace("Ḥ", "H")
      .replace("ṣ", "s")
      .replace("Ṣ", "S")
      .replace("ṭ", "t")
      .replace("Ṭ", "T")
      .replace("ẓ", "z")
      .replace("Ẓ", "Z")
      .replace("ḍ", "d")
      .replace("Ḍ", "D")
      .replace("ā", "aa")
      .replace("ī", "ii")
      .replace("ū", "uu")
      .replace("'", " ")
      .replace("’", " ")
      .replace(Regex("\\s+"), " ")
      .trim()
  }

  private fun handlePlaybackFinished() {
    if (_state.value.isSequenceActive && sequenceIndex + 1 < sequenceTiles.size) {
      advanceJob?.cancel()
      advanceJob =
        scope.launch {
          delay(420L)
          sequenceIndex += 1
          startCurrentTile()
        }
    } else {
      _state.update {
        it.copy(isPlaying = false, isSequenceActive = false, activeTileId = null, isBuffering = false)
      }
    }
  }

  companion object {
    private const val BOY_FROM_MALE_PITCH = 1.60f
    private const val FALLBACK_BOY_PITCH = 1.48f
  }
}
