package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Hearing
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.IqroCurriculumPart1
import com.example.data.local.QuizStatsEntity
import com.example.data.model.ColoredSegment
import com.example.data.model.IqroTile
import com.example.data.model.WordColorRule
import com.example.ui.components.ColoredArabicText
import com.example.ui.theme.CoralAccent
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.StarGold

private enum class IqroQuizMode(val label: String) {
  LISTEN_SYLLABLE("Tebak Suara"),
  GUESS_HARAKAT("Tebak Harakat"),
}

private data class IqroQuizOption(
  val id: String,
  val arabic: String,
  val segments: List<ColoredSegment>,
  val labelText: String,
)

private data class IqroQuizQuestion(
  val promptTitle: String,
  val promptArabic: String?,
  val promptSegments: List<ColoredSegment>,
  val speakArabic: String,
  val speakPhonetic: String,
  val correctId: String,
  val options: List<IqroQuizOption>,
)

@Composable
fun IqroQuizScreen(
  completedLessons: Int,
  totalLessons: Int,
  totalStars: Int,
  quizStats: QuizStatsEntity,
  allTiles: List<IqroTile>,
  showColorCoding: Boolean,
  onSpeakDemo: (arabic: String, phonetic: String) -> Unit,
  onRecordQuizSuccess: (starsGained: Int, streak: Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  var quizMode by remember { mutableStateOf(IqroQuizMode.LISTEN_SYLLABLE) }
  var questions by remember(quizMode, allTiles) {
    mutableStateOf(generateIqroQuestions(quizMode, allTiles))
  }
  var currentIndex by remember { mutableIntStateOf(0) }
  var selectedOptionId by remember { mutableStateOf<String?>(null) }
  var roundStars by remember { mutableIntStateOf(0) }
  var currentStreak by remember { mutableIntStateOf(0) }
  var bestRoundStreak by remember { mutableIntStateOf(0) }
  var isFinished by remember { mutableStateOf(false) }

  fun restartQuiz(mode: IqroQuizMode = quizMode) {
    quizMode = mode
    questions = generateIqroQuestions(mode, allTiles)
    currentIndex = 0
    selectedOptionId = null
    roundStars = 0
    currentStreak = 0
    bestRoundStreak = 0
    isFinished = false
  }

  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    Column(
      modifier =
        Modifier.fillMaxSize()
          .widthIn(max = 720.dp)
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 16.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(16.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          Image(
            painter = painterResource(id = R.drawable.img_lencana_hafiz),
            contentDescription = "Lencana Bintang Iqro",
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(72.dp).clip(RoundedCornerShape(18.dp)),
          )
          Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
              text = "Bintang Belajar Iqro",
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
              QuizStatPill("$completedLessons/$totalLessons Bab")
              QuizStatPill("$totalStars Bintang")
            }
            Text(
              text = "Latihan selesai: ${quizStats.quizzesCompleted} • Rekor beruntun: ${quizStats.bestStreak}",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
            )
          }
        }
      }

      SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        SegmentedButton(
          selected = quizMode == IqroQuizMode.LISTEN_SYLLABLE,
          onClick = { restartQuiz(IqroQuizMode.LISTEN_SYLLABLE) },
          shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
          icon = { Icon(Icons.Rounded.Hearing, contentDescription = null) },
          modifier = Modifier.testTag("iqro_quiz_listen"),
        ) {
          Text(IqroQuizMode.LISTEN_SYLLABLE.label)
        }
        SegmentedButton(
          selected = quizMode == IqroQuizMode.GUESS_HARAKAT,
          onClick = { restartQuiz(IqroQuizMode.GUESS_HARAKAT) },
          shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
          icon = { Icon(Icons.Rounded.Palette, contentDescription = null) },
          modifier = Modifier.testTag("iqro_quiz_harakat"),
        ) {
          Text(IqroQuizMode.GUESS_HARAKAT.label)
        }
      }

      if (questions.isEmpty()) {
        Text("Menyiapkan soal...", style = MaterialTheme.typography.bodyLarge)
      } else if (isFinished) {
        Card(
          shape = RoundedCornerShape(24.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.AutoAwesome,
              contentDescription = null,
              tint = StarGold,
              modifier = Modifier.size(48.dp),
            )
            Text(
              text = "Hebat, Latihan Selesai!",
              style = MaterialTheme.typography.headlineSmall,
              textAlign = TextAlign.Center,
            )
            Text(
              text = "Kamu benar $roundStars dari ${questions.size} soal! Beruntun terbaik: $bestRoundStreak.",
              style = MaterialTheme.typography.bodyLarge,
              textAlign = TextAlign.Center,
            )
            Button(
              onClick = { restartQuiz(quizMode) },
              modifier = Modifier.minimumInteractiveComponentSize().testTag("iqro_quiz_again"),
            ) {
              Icon(Icons.Rounded.Refresh, contentDescription = null)
              Spacer(modifier = Modifier.width(8.dp))
              Text("Latihan Lagi")
            }
          }
        }
      } else {
        val question = questions[currentIndex]
        val hasAnswered = selectedOptionId != null
        val isCorrect = selectedOptionId == question.correctId

        LinearProgressIndicator(
          progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
          modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
        )

        Text(
          text = "Soal ${currentIndex + 1} dari ${questions.size}",
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Card(
          shape = RoundedCornerShape(22.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Text(
              text = question.promptTitle,
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.primary,
            )

            Surface(
              color = MaterialTheme.colorScheme.secondaryContainer,
              shape = RoundedCornerShape(18.dp),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                if (question.promptArabic != null) {
                  ColoredArabicText(
                    segments = question.promptSegments,
                    fallbackArabic = question.promptArabic,
                    showColorCoding = showColorCoding,
                    fontSize = 54.sp,
                    lineHeight = 72.sp,
                  )
                }

                Button(
                  onClick = { onSpeakDemo(question.speakArabic, question.speakPhonetic) },
                  modifier = Modifier.minimumInteractiveComponentSize().testTag("iqro_quiz_play_sound"),
                ) {
                  Icon(Icons.Rounded.VolumeUp, contentDescription = "Dengar suara soal")
                  Spacer(modifier = Modifier.width(8.dp))
                  Text("Dengar Suara")
                }
              }
            }

            question.options.forEachIndexed { idx, option ->
              val isThisSelected = selectedOptionId == option.id
              val isThisCorrect = option.id == question.correctId

              val cardBg =
                when {
                  !hasAnswered -> MaterialTheme.colorScheme.surface
                  isThisCorrect -> MintSuccess.copy(alpha = 0.16f)
                  isThisSelected -> CoralAccent.copy(alpha = 0.16f)
                  else -> MaterialTheme.colorScheme.surface
                }
              val borderColor =
                when {
                  !hasAnswered -> MaterialTheme.colorScheme.primary.copy(alpha = 0.30f)
                  isThisCorrect -> MintSuccess
                  isThisSelected -> CoralAccent
                  else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                }

              Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = cardBg),
                border = BorderStroke(1.5.dp, borderColor),
                modifier =
                  Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(enabled = !hasAnswered) {
                      selectedOptionId = option.id
                      if (isThisCorrect) {
                        roundStars += 1
                        currentStreak += 1
                        if (currentStreak > bestRoundStreak) bestRoundStreak = currentStreak
                      } else {
                        currentStreak = 0
                      }
                    }
                    .testTag("iqro_quiz_option_$idx"),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth().padding(14.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  if (option.arabic.isNotBlank()) {
                    ColoredArabicText(
                      segments = option.segments,
                      fallbackArabic = option.arabic,
                      showColorCoding = showColorCoding,
                      fontSize = 32.sp,
                      lineHeight = 46.sp,
                      textAlign = TextAlign.Start,
                    )
                  } else {
                    Text(
                      text = option.labelText,
                      style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    )
                  }

                  if (hasAnswered && isThisCorrect) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = "Benar", tint = MintSuccess)
                  } else if (hasAnswered && isThisSelected) {
                    Icon(Icons.Rounded.Close, contentDescription = "Kurang tepat", tint = CoralAccent)
                  }
                }
              }
            }

            AnimatedVisibility(visible = hasAnswered) {
              Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                  color =
                    if (isCorrect) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.errorContainer,
                  shape = RoundedCornerShape(14.dp),
                  modifier = Modifier.fillMaxWidth(),
                ) {
                  Text(
                    text =
                      if (isCorrect) "Pintar sekali! Jawabanmu benar (+1 Bintang)"
                      else "Belum tepat! Coba ketuk tombol 'Dengar Suara' lagi ya.",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(12.dp),
                  )
                }

                Button(
                  onClick = {
                    if (currentIndex + 1 < questions.size) {
                      currentIndex += 1
                      selectedOptionId = null
                    } else {
                      isFinished = true
                      onRecordQuizSuccess(roundStars, bestRoundStreak)
                    }
                  },
                  modifier = Modifier.fillMaxWidth().minimumInteractiveComponentSize().testTag("iqro_quiz_next"),
                ) {
                  Text(if (currentIndex + 1 < questions.size) "Soal Berikutnya" else "Lihat Hasil")
                }
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))
    }
  }
}

@Composable
private fun QuizStatPill(label: String) {
  Surface(
    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
    shape = RoundedCornerShape(50),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Icon(Icons.Rounded.Star, contentDescription = null, tint = StarGold, modifier = Modifier.size(15.dp))
      Text(text = label, style = MaterialTheme.typography.labelMedium)
    }
  }
}

private fun generateIqroQuestions(
  mode: IqroQuizMode,
  allTiles: List<IqroTile>,
): List<IqroQuizQuestion> {
  if (mode == IqroQuizMode.LISTEN_SYLLABLE) {
    val pool = allTiles.filter { it.arabic.length <= 16 }.distinctBy { it.arabic }
    if (pool.size < 4) return emptyList()
    return pool.shuffled().take(5).map { target ->
      val distractors = pool.filter { it.id != target.id }.shuffled().take(2)
      val options =
        (listOf(target) + distractors)
          .shuffled()
          .map {
            IqroQuizOption(
              id = it.id,
              arabic = it.arabic,
              segments = it.segments,
              labelText = it.latin,
            )
          }
      IqroQuizQuestion(
        promptTitle = "Dengarkan suaranya, lalu pilih tulisan Arab yang tepat:",
        promptArabic = null,
        promptSegments = emptyList(),
        speakArabic = target.arabic,
        speakPhonetic = target.ttsPhonetic,
        correctId = target.id,
        options = options,
      )
    }
  } else {
    val letters = IqroCurriculumPart1.hijaiyahLetters.shuffled().take(5)
    return letters.mapIndexed { index, letter ->
      val type = index % 3
      val (arabic, phonetic, rule, correctId) =
        when (type) {
          0 -> Quad(letter.fathah, letter.fathahLatin, WordColorRule.FATHAH_RED, "fathah")
          1 -> Quad(letter.kasrah, letter.kasrahLatin, WordColorRule.KASRAH_BLUE, "kasrah")
          else -> Quad(letter.dammah, letter.dammahLatin, WordColorRule.DAMMAH_GREEN, "dammah")
        }

      val options =
        listOf(
          IqroQuizOption("fathah", "", emptyList(), "Fathah — bunyi 'a' (Merah)"),
          IqroQuizOption("kasrah", "", emptyList(), "Kasrah — bunyi 'i' (Biru)"),
          IqroQuizOption("dammah", "", emptyList(), "Dammah — bunyi 'u' (Hijau)"),
        )

      IqroQuizQuestion(
        promptTitle = "Harakat apakah yang ada pada huruf berwarna ini?",
        promptArabic = arabic,
        promptSegments = listOf(ColoredSegment(arabic, rule)),
        speakArabic = arabic,
        speakPhonetic = phonetic,
        correctId = correctId,
        options = options,
      )
    }
  }
}

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)
