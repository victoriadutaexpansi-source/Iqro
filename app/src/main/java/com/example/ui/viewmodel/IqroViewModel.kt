package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.audio.IqroAudioPlayer
import com.example.audio.IqroAudioState
import com.example.data.local.IqroCurriculumPart1
import com.example.data.local.IqroCurriculumPart2
import com.example.data.local.IqroDao
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizStatsEntity
import com.example.data.local.UserPreferencesRepository
import com.example.data.model.ColoredSegment
import com.example.data.model.HijaiyahLetter
import com.example.data.model.IqroJilid
import com.example.data.model.IqroLesson
import com.example.data.model.IqroTile
import com.example.data.model.LessonProgress
import com.example.data.model.UserPreferences
import com.example.data.model.WordColorRule
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class TracingItem(
  val label: String,
  val arabic: String,
  val latin: String,
  val phonetic: String,
  val segments: List<ColoredSegment>,
)

data class IqroHomeUiState(
  val jilids: List<IqroJilid> = IqroCurriculumPart2.allJilids,
  val hijaiyahLetters: List<HijaiyahLetter> = IqroCurriculumPart1.hijaiyahLetters,
  val progressMap: Map<String, LessonProgress> = emptyMap(),
  val completedLessonsCount: Int = 0,
  val totalLessonsCount: Int = 0,
  val totalStars: Int = 0,
  val lastOpenedJilid: Int = 1,
)

class IqroViewModel(
  private val dao: IqroDao,
  private val preferencesRepository: UserPreferencesRepository,
  private val audioPlayer: IqroAudioPlayer,
) : ViewModel() {

  private val _tracingTarget = MutableStateFlow<TracingItem?>(null)
  val tracingTarget: StateFlow<TracingItem?> = _tracingTarget.asStateFlow()

  private var hasPlayedLaunchGreeting = false

  val preferences: StateFlow<UserPreferences> =
    preferencesRepository.preferences.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5000),
      initialValue = UserPreferences(),
    )

  val audioState: StateFlow<IqroAudioState> = audioPlayer.state

  val progressMap: StateFlow<Map<String, LessonProgress>> =
    dao
      .observeAllProgress()
      .map { list -> list.associate { it.lessonId to it.toDomain() } }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyMap(),
      )

  val quizStats: StateFlow<QuizStatsEntity> =
    dao
      .observeQuizStats()
      .map { it ?: QuizStatsEntity() }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = QuizStatsEntity(),
      )

  val homeUiState: StateFlow<IqroHomeUiState> =
    combine(progressMap, quizStats, preferences) { progress, qStats, prefs ->
        val allJilids = IqroCurriculumPart2.allJilids
        val totalLessons = allJilids.sumOf { it.lessons.size }
        val completedCount = progress.values.count { it.isCompleted }
        val lessonStars = progress.values.sumOf { it.starsEarned }
        IqroHomeUiState(
          jilids = allJilids,
          hijaiyahLetters = IqroCurriculumPart1.hijaiyahLetters,
          progressMap = progress,
          completedLessonsCount = completedCount,
          totalLessonsCount = totalLessons,
          totalStars = lessonStars + qStats.totalStars,
          lastOpenedJilid = prefs.lastOpenedJilid,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue =
          IqroHomeUiState(
            totalLessonsCount = IqroCurriculumPart2.allJilids.sumOf { it.lessons.size }
          ),
      )

  fun getJilid(number: Int): IqroJilid = IqroCurriculumPart2.findJilid(number)

  fun markJilidOpened(jilidNumber: Int) {
    viewModelScope.launch { preferencesRepository.setLastOpenedJilid(jilidNumber) }
  }

  fun playTile(tile: IqroTile) {
    audioPlayer.playTile(tile, preferences.value.playbackSpeed)
  }

  fun playLessonSequence(lesson: IqroLesson, startIndex: Int = 0) {
    audioPlayer.playLessonSequence(lesson.tiles, startIndex, preferences.value.playbackSpeed)
  }

  fun speakDemo(arabic: String, phonetic: String) {
    audioPlayer.speakRaw(arabic, phonetic, preferences.value.playbackSpeed)
  }

  fun playLaunchGreetingIfNeeded() {
    if (!hasPlayedLaunchGreeting) {
      hasPlayedLaunchGreeting = true
      audioPlayer.playElhasiqGreeting()
    }
  }

  fun playElhasiqGreeting() {
    audioPlayer.playElhasiqGreeting()
  }

  fun stopAudio() = audioPlayer.stop()

  fun clearAudioStatus() = audioPlayer.clearStatusMessage()

  fun toggleLessonCompleted(lessonId: String) {
    viewModelScope.launch {
      val existing = dao.getProgress(lessonId)
      val nextCompleted = !(existing?.isCompleted ?: false)
      val stars = if (nextCompleted) 3 else 0
      dao.upsertProgress(
        LessonProgressEntity(
          lessonId = lessonId,
          isCompleted = nextCompleted,
          starsEarned = stars,
          updatedAt = System.currentTimeMillis(),
        )
      )
    }
  }

  fun cycleFontLevel() {
    viewModelScope.launch {
      val next = (preferences.value.arabicFontLevel + 1) % 3
      preferencesRepository.setArabicFontLevel(next)
    }
  }

  fun toggleShowLatin() {
    viewModelScope.launch { preferencesRepository.setShowLatin(!preferences.value.showLatin) }
  }

  fun toggleShowColorCoding() {
    viewModelScope.launch {
      preferencesRepository.setShowColorCoding(!preferences.value.showColorCoding)
    }
  }

  fun cyclePlaybackSpeed() {
    viewModelScope.launch {
      val next =
        when {
          preferences.value.playbackSpeed < 0.8f -> 0.85f
          preferences.value.playbackSpeed < 0.95f -> 1.0f
          else -> 0.72f
        }
      preferencesRepository.setPlaybackSpeed(next)
    }
  }

  fun setTracingFromTile(tile: IqroTile) {
    _tracingTarget.value =
      TracingItem(
        label = tile.latin,
        arabic = tile.arabic,
        latin = tile.latin,
        phonetic = tile.ttsPhonetic,
        segments = tile.segments,
      )
  }

  fun setTracingFromLetter(letter: HijaiyahLetter, vowelMode: Int = 0) {
    val (arabic, latin, rule) =
      when (vowelMode) {
        1 -> Triple(letter.kasrah, letter.kasrahLatin, WordColorRule.KASRAH_BLUE)
        2 -> Triple(letter.dammah, letter.dammahLatin, WordColorRule.DAMMAH_GREEN)
        else -> Triple(letter.fathah, letter.fathahLatin, WordColorRule.FATHAH_RED)
      }
    _tracingTarget.value =
      TracingItem(
        label = "${letter.name} ($latin)",
        arabic = arabic,
        latin = latin,
        phonetic = latin,
        segments = listOf(ColoredSegment(arabic, rule)),
      )
  }

  fun recordQuizSuccess(starsGained: Int, streak: Int) {
    viewModelScope.launch {
      val current = dao.getQuizStats() ?: QuizStatsEntity()
      dao.upsertQuizStats(
        QuizStatsEntity(
          id = 1,
          totalStars = current.totalStars + starsGained,
          quizzesCompleted = current.quizzesCompleted + 1,
          bestStreak = maxOf(current.bestStreak, streak),
        )
      )
    }
  }

  fun getAllQuizTiles(): List<IqroTile> =
    IqroCurriculumPart2.allJilids.flatMap { j -> j.lessons.flatMap { it.tiles } }

  override fun onCleared() {
    super.onCleared()
    audioPlayer.release()
  }

  companion object {
    fun provideFactory(
      dao: IqroDao,
      preferencesRepository: UserPreferencesRepository,
      audioPlayer: IqroAudioPlayer,
    ): ViewModelProvider.Factory =
      object : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
          return IqroViewModel(dao, preferencesRepository, audioPlayer) as T
        }
      }
  }
}
