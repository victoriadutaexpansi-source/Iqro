package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.FormatSize
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.IqroAudioState
import com.example.data.model.IqroJilid
import com.example.data.model.IqroLesson
import com.example.data.model.IqroTile
import com.example.data.model.LessonProgress
import com.example.data.model.UserPreferences
import com.example.ui.components.ColorLegendStrip
import com.example.ui.components.ColoredArabicText
import com.example.ui.theme.ActiveAyahGoldBg
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.StarGold

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun IqroLessonScreen(
  jilid: IqroJilid,
  preferences: UserPreferences,
  audioState: IqroAudioState,
  progressMap: Map<String, LessonProgress>,
  onBackClick: () -> Unit,
  onPlayTile: (IqroTile) -> Unit,
  onPlaySequence: (IqroLesson) -> Unit,
  onStopAudio: () -> Unit,
  onClearAudioStatus: () -> Unit,
  onToggleLessonCompleted: (String) -> Unit,
  onCycleFontLevel: () -> Unit,
  onToggleLatin: () -> Unit,
  onToggleColorCoding: () -> Unit,
  onCycleSpeed: () -> Unit,
  onTraceTileClick: (IqroTile) -> Unit,
) {
  var selectedLessonIdx by remember(jilid.number) { mutableIntStateOf(0) }
  val lesson = jilid.lessons.getOrElse(selectedLessonIdx) { jilid.lessons.first() }
  val isLessonCompleted = progressMap[lesson.id]?.isCompleted == true
  val snackbarHostState = remember { SnackbarHostState() }
  val accentColor = Color(jilid.accentColorHex)

  LaunchedEffect(audioState.statusMessage) {
    val msg = audioState.statusMessage
    if (!msg.isNullOrBlank()) {
      snackbarHostState.showSnackbar(msg)
      onClearAudioStatus()
    }
  }

  Scaffold(
    snackbarHost = { SnackbarHost(snackbarHostState) },
    containerColor = MaterialTheme.colorScheme.background,
    topBar = {
      TopAppBar(
        colors =
          TopAppBarDefaults.topAppBarColors(
            containerColor = accentColor.copy(alpha = 0.08f)
          ),
        navigationIcon = {
          IconButton(
            onClick = onBackClick,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("back_from_lesson_button"),
          ) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Kembali")
          }
        },
        title = {
          Column {
            Text(text = jilid.title, style = MaterialTheme.typography.titleLarge)
            Text(
              text = jilid.subtitle,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
            )
          }
        },
      )
    },
  ) { innerPadding ->
    Box(
      modifier =
        Modifier.fillMaxSize()
          .background(
            Brush.verticalGradient(
              colors =
                listOf(
                  accentColor.copy(alpha = 0.08f),
                  MaterialTheme.colorScheme.background,
                  MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.22f),
                )
            )
          )
          .padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      LazyColumn(
        modifier = Modifier.fillMaxSize().widthIn(max = 720.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        // Lesson Tabs inside Jilid
        item(key = "lesson_tabs") {
          Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            jilid.lessons.forEachIndexed { idx, item ->
              val done = progressMap[item.id]?.isCompleted == true
              FilterChip(
                selected = idx == selectedLessonIdx,
                onClick = {
                  onStopAudio()
                  selectedLessonIdx = idx
                },
                leadingIcon =
                  if (done) {
                    {
                      Icon(
                        Icons.Rounded.CheckCircle,
                        contentDescription = "Selesai",
                        modifier = Modifier.size(16.dp),
                      )
                    }
                  } else null,
                label = { Text("Bab ${item.lessonNumber}") },
                modifier = Modifier.testTag("lesson_tab_${item.lessonNumber}"),
              )
            }
          }
        }

        // Reading & Color Settings
        item(key = "display_controls") {
          Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            FilterChip(
              selected = preferences.showColorCoding,
              onClick = onToggleColorCoding,
              leadingIcon = {
                Icon(Icons.Rounded.Palette, contentDescription = null, modifier = Modifier.size(18.dp))
              },
              label = { Text("Tulisan Warna") },
              modifier = Modifier.testTag("toggle_color_coding_chip"),
            )
            FilterChip(
              selected = preferences.showLatin,
              onClick = onToggleLatin,
              label = { Text("Teks Latin") },
              modifier = Modifier.testTag("toggle_latin_chip"),
            )
            val fontLabel =
              when (preferences.arabicFontLevel) {
                0 -> "Huruf Sedang"
                1 -> "Huruf Besar"
                else -> "Huruf Jumbo"
              }
            FilterChip(
              selected = false,
              onClick = onCycleFontLevel,
              leadingIcon = {
                Icon(Icons.Rounded.FormatSize, contentDescription = null, modifier = Modifier.size(18.dp))
              },
              label = { Text(fontLabel) },
              modifier = Modifier.testTag("cycle_font_chip"),
            )
            FilterChip(
              selected = preferences.playbackSpeed < 0.8f,
              onClick = onCycleSpeed,
              leadingIcon = {
                Icon(Icons.Rounded.Speed, contentDescription = null, modifier = Modifier.size(18.dp))
              },
              label = {
                Text(
                  when {
                    preferences.playbackSpeed < 0.8f -> "Suara: Pelan"
                    preferences.playbackSpeed < 0.95f -> "Suara: Sedang"
                    else -> "Suara: Normal"
                  }
                )
              },
              modifier = Modifier.testTag("cycle_speed_chip"),
            )
          }
        }

        // Lesson Guide Header Card
        item(key = "lesson_header_${lesson.id}") {
          Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = accentColor.copy(alpha = 0.1f)),
            border = BorderStroke(1.dp, accentColor.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.fillMaxWidth().padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Text(
                text = lesson.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = lesson.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )

              Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Row(
                  modifier = Modifier.padding(10.dp),
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                  verticalAlignment = Alignment.Top,
                ) {
                  Icon(
                    imageVector = Icons.Rounded.Lightbulb,
                    contentDescription = "Panduan warna",
                    tint = accentColor,
                    modifier = Modifier.size(18.dp),
                  )
                  Text(
                    text = lesson.colorGuideNote,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                }
              }

              AnimatedVisibility(visible = preferences.showColorCoding) {
                ColorLegendStrip(modifier = Modifier.fillMaxWidth())
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Button(
                  onClick = {
                    if (audioState.isSequenceActive && audioState.isPlaying) {
                      onStopAudio()
                    } else {
                      onPlaySequence(lesson)
                    }
                  },
                  colors =
                    ButtonDefaults.buttonColors(
                      containerColor = if (audioState.isSequenceActive) MaterialTheme.colorScheme.error else accentColor
                    ),
                  modifier =
                    Modifier.weight(1f)
                      .minimumInteractiveComponentSize()
                      .testTag("play_all_lesson_button"),
                  shape = RoundedCornerShape(14.dp),
                ) {
                  Icon(
                    imageVector =
                      if (audioState.isSequenceActive && audioState.isPlaying) Icons.Rounded.Stop
                      else Icons.Rounded.PlayArrow,
                    contentDescription = null,
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    if (audioState.isSequenceActive && audioState.isPlaying) "Berhenti"
                    else "Baca Semua Berurutan"
                  )
                }
              }
            }
          }
        }

        // Tiles Grid or Wide Strips
        item(key = "tiles_area_${lesson.id}") {
          if (lesson.isWideRow) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              lesson.tiles.forEach { tile ->
                val isActive = audioState.activeTileId == tile.id
                IqroTileCard(
                  tile = tile,
                  preferences = preferences,
                  isActive = isActive,
                  isBuffering = isActive && audioState.isBuffering,
                  isWide = true,
                  onClick = { onPlayTile(tile) },
                  onTraceClick = { onTraceTileClick(tile) },
                  modifier = Modifier.fillMaxWidth(),
                )
              }
            }
          } else {
            FlowRow(
              modifier = Modifier.fillMaxWidth(),
              maxItemsInEachRow = 2,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              lesson.tiles.forEach { tile ->
                val isActive = audioState.activeTileId == tile.id
                IqroTileCard(
                  tile = tile,
                  preferences = preferences,
                  isActive = isActive,
                  isBuffering = isActive && audioState.isBuffering,
                  isWide = false,
                  onClick = { onPlayTile(tile) },
                  onTraceClick = { onTraceTileClick(tile) },
                  modifier = Modifier.weight(1f),
                )
              }
            }
          }
        }

        // Complete Lesson Button
        item(key = "complete_lesson_footer") {
          Card(
            shape = RoundedCornerShape(20.dp),
            colors =
              CardDefaults.cardColors(
                containerColor =
                  if (isLessonCompleted) MaterialTheme.colorScheme.primaryContainer
                  else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
              ),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(16.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text =
                    if (isLessonCompleted) "Alhamdulillah, Bab ${lesson.lessonNumber} Selesai!"
                    else "Sudah lancar membaca bab ini?",
                  style = MaterialTheme.typography.titleMedium,
                )
                Text(
                  text =
                    if (isLessonCompleted) "Kamu mendapatkan 3 bintang untuk bab ini."
                    else "Ketuk tombol di samping untuk mencatat kemajuan belajar.",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
              Spacer(modifier = Modifier.width(12.dp))
              Button(
                onClick = { onToggleLessonCompleted(lesson.id) },
                modifier = Modifier.minimumInteractiveComponentSize().testTag("complete_lesson_button"),
              ) {
                Icon(
                  imageVector = if (isLessonCompleted) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                  contentDescription = null,
                  tint = if (isLessonCompleted) StarGold else MaterialTheme.colorScheme.onPrimary,
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(if (isLessonCompleted) "Selesai" else "Tandai Bisa")
              }
            }
          }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
      }
    }
  }
}

@Composable
private fun IqroTileCard(
  tile: IqroTile,
  preferences: UserPreferences,
  isActive: Boolean,
  isBuffering: Boolean,
  isWide: Boolean,
  onClick: () -> Unit,
  onTraceClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val scale by animateFloatAsState(targetValue = if (isActive) 1.02f else 1.0f, label = "tileScale")
  val arabicSize =
    when (preferences.arabicFontLevel) {
      0 -> if (isWide) 28.sp else 32.sp
      1 -> if (isWide) 34.sp else 40.sp
      else -> if (isWide) 42.sp else 48.sp
    }
  val lineHeight =
    when (preferences.arabicFontLevel) {
      0 -> 46.sp
      1 -> 56.sp
      else -> 66.sp
    }

  Card(
    shape = RoundedCornerShape(20.dp),
    colors =
      CardDefaults.cardColors(
        containerColor = if (isActive) ActiveAyahGoldBg else MaterialTheme.colorScheme.surface
      ),
    elevation = CardDefaults.cardElevation(defaultElevation = if (isActive) 4.dp else 2.dp),
    border =
      BorderStroke(
        width = if (isActive) 2.5.dp else 1.5.dp,
        color = if (isActive) StarGold else MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
      ),
    modifier =
      modifier
        .scale(scale)
        .clip(RoundedCornerShape(20.dp))
        .clickable(onClick = onClick)
        .testTag("iqro_tile_${tile.id}"),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(14.dp),
      horizontalAlignment = if (isWide) Alignment.End else Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(
          color =
            if (isActive) StarGold.copy(alpha = 0.25f)
            else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
          shape = RoundedCornerShape(50),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            if (isBuffering) {
              CircularProgressIndicator(modifier = Modifier.size(14.dp), strokeWidth = 2.dp)
            } else {
              Icon(
                imageVector = if (isActive) Icons.Rounded.GraphicEq else Icons.Rounded.VolumeUp,
                contentDescription = "Dengar ${tile.latin}",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp),
              )
            }
            Text(
              text = if (isActive) "Bunyi..." else "Dengar",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.primary,
            )
          }
        }

        OutlinedButton(
          onClick = onTraceClick,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("trace_tile_${tile.id}"),
          contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
        ) {
          Icon(
            imageVector = Icons.Rounded.Edit,
            contentDescription = "Tulis ${tile.latin}",
            modifier = Modifier.size(15.dp),
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text("Tulis", style = MaterialTheme.typography.labelMedium)
        }
      }

      ColoredArabicText(
        segments = tile.segments,
        fallbackArabic = tile.arabic,
        showColorCoding = preferences.showColorCoding,
        fontSize = arabicSize,
        lineHeight = lineHeight,
        textAlign = if (isWide) TextAlign.Right else TextAlign.Center,
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
      )

      AnimatedVisibility(visible = preferences.showLatin) {
        Text(
          text = tile.latin,
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.primary,
          textAlign = if (isWide) TextAlign.Start else TextAlign.Center,
          modifier = Modifier.fillMaxWidth(),
        )
      }

      if (tile.tip.isNotBlank()) {
        Text(
          text = tile.tip,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = if (isWide) TextAlign.Start else TextAlign.Center,
          modifier = Modifier.fillMaxWidth(),
        )
      }
    }
  }
}
