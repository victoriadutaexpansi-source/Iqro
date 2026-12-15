package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.IqroCurriculumPart1
import com.example.data.model.ColoredSegment
import com.example.data.model.WordColorRule
import com.example.ui.components.ColoredArabicText
import com.example.ui.theme.CoralAccent
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.HoneySecondary
import com.example.ui.theme.SkyTertiary
import com.example.ui.viewmodel.TracingItem

private data class BrushSegment(
  val points: List<Offset>,
  val color: Color,
  val width: Float,
)

private val rainbowColors =
  listOf(
    Color(0xFFFF3B4E),
    Color(0xFFFF8C00),
    Color(0xFF00B884),
    Color(0xFF0088FF),
    Color(0xFF9B51E0),
    Color(0xFFFF2E85),
  )

@Composable
fun IqroWritingScreen(
  externalTarget: TracingItem?,
  showColorCoding: Boolean,
  onSpeakDemo: (arabic: String, phonetic: String) -> Unit,
  modifier: Modifier = Modifier,
) {
  var selectedVowelMode by remember { mutableIntStateOf(0) } // 0=Fathah(Merah), 1=Kasrah(Biru), 2=Dammah(Hijau)
  var selectedLetterIdx by remember { mutableIntStateOf(1) } // Default Ba
  var useExternalTarget by remember(externalTarget) { mutableStateOf(externalTarget != null) }

  val currentLetter = IqroCurriculumPart1.hijaiyahLetters[selectedLetterIdx]
  val activeItem: TracingItem =
    if (useExternalTarget && externalTarget != null) {
      externalTarget
    } else {
      val (arabic, latin, rule) =
        when (selectedVowelMode) {
          1 -> Triple(currentLetter.kasrah, currentLetter.kasrahLatin, WordColorRule.KASRAH_BLUE)
          2 -> Triple(currentLetter.dammah, currentLetter.dammahLatin, WordColorRule.DAMMAH_GREEN)
          else -> Triple(currentLetter.fathah, currentLetter.fathahLatin, WordColorRule.FATHAH_RED)
        }
      TracingItem(
        label = "${currentLetter.name} ($latin)",
        arabic = arabic,
        latin = latin,
        phonetic = latin,
        segments = listOf(ColoredSegment(arabic, rule)),
      )
    }

  val strokes = remember { mutableStateListOf<BrushSegment>() }
  var currentPoints by remember { mutableStateOf<List<Offset>>(emptyList()) }
  var isRainbowMode by remember { mutableStateOf(true) }
  var selectedColor by remember { mutableStateOf(WordColorRule.FATHAH_RED.lightColor) }
  var rainbowIdx by remember { mutableIntStateOf(0) }
  var showGridLines by remember { mutableStateOf(true) }

  val palette =
    listOf(
      WordColorRule.FATHAH_RED.lightColor,
      WordColorRule.KASRAH_BLUE.lightColor,
      WordColorRule.DAMMAH_GREEN.lightColor,
      WordColorRule.MAD_ORANGE.lightColor,
      WordColorRule.SUKUN_QALQALAH_PURPLE.lightColor,
      EmeraldPrimary,
      HoneySecondary,
      SkyTertiary,
      CoralAccent,
    ).distinct().take(5)

  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    Column(
      modifier =
        Modifier.fillMaxSize().widthIn(max = 720.dp).padding(horizontal = 16.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(12.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Image(
            painter = painterResource(id = R.drawable.img_belajar_menulis),
            contentDescription = "Ilustrasi papan tulis warna",
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(56.dp).clip(RoundedCornerShape(14.dp)),
          )
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Papan Tulis Warna Hijaiyah & Iqro",
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSecondaryContainer,
            )
            Text(
              text = "Tulis mengikuti garis huruf dari kanan ke kiri pakai kuas warna-warni!",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSecondaryContainer,
            )
          }
        }
      }

      // Harakat switcher & Hijaiyah letters strip
      Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        if (externalTarget != null) {
          FilterChip(
            selected = useExternalTarget,
            onClick = {
              useExternalTarget = true
              strokes.clear()
            },
            label = { Text("Pilihan: ${externalTarget.label}") },
          )
        }
        FilterChip(
          selected = !useExternalTarget && selectedVowelMode == 0,
          onClick = {
            useExternalTarget = false
            selectedVowelMode = 0
            strokes.clear()
          },
          label = { Text("Fathah (Merah)") },
        )
        FilterChip(
          selected = !useExternalTarget && selectedVowelMode == 1,
          onClick = {
            useExternalTarget = false
            selectedVowelMode = 1
            strokes.clear()
          },
          label = { Text("Kasrah (Biru)") },
        )
        FilterChip(
          selected = !useExternalTarget && selectedVowelMode == 2,
          onClick = {
            useExternalTarget = false
            selectedVowelMode = 2
            strokes.clear()
          },
          label = { Text("Dammah (Hijau)") },
        )
      }

      // 28 Hijaiyah picker strip
      Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        IqroCurriculumPart1.hijaiyahLetters.forEachIndexed { idx, letter ->
          val isSelected = !useExternalTarget && selectedLetterIdx == idx
          FilterChip(
            selected = isSelected,
            onClick = {
              useExternalTarget = false
              selectedLetterIdx = idx
              strokes.clear()
            },
            label = { Text("${letter.isolated} ${letter.name}") },
          )
        }
      }

      // Info & Audio Button
      Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = activeItem.label,
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.primary,
            )
            if (!useExternalTarget) {
              Text(
                text = currentLetter.makhrajTip,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
          Spacer(modifier = Modifier.width(8.dp))
          Button(
            onClick = { onSpeakDemo(activeItem.arabic, activeItem.phonetic) },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("writing_play_sound_button"),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
          ) {
            Icon(Icons.Rounded.VolumeUp, contentDescription = "Putar suara", modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Suara")
          }
        }
      }

      // Tracing Slate
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .weight(1f)
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(
              2.dp,
              MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
              RoundedCornerShape(24.dp),
            )
            .testTag("iqro_tracing_canvas"),
        contentAlignment = Alignment.Center,
      ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
          ColoredArabicText(
            segments = activeItem.segments,
            fallbackArabic = activeItem.arabic,
            showColorCoding = showColorCoding,
            fontSize = if (activeItem.arabic.length > 10) 56.sp else 118.sp,
            lineHeight = if (activeItem.arabic.length > 10) 80.sp else 140.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(16.dp).alpha(0.32f),
          )
        }

        Canvas(
          modifier =
            Modifier.fillMaxSize().pointerInput(activeItem.arabic, isRainbowMode, selectedColor) {
              detectDragGestures(
                onDragStart = { offset -> currentPoints = listOf(offset) },
                onDrag = { change, _ ->
                  change.consume()
                  currentPoints = currentPoints + change.position
                },
                onDragEnd = {
                  if (currentPoints.isNotEmpty()) {
                    val strokeColor =
                      if (isRainbowMode) {
                        val c = rainbowColors[rainbowIdx % rainbowColors.size]
                        rainbowIdx += 1
                        c
                      } else {
                        selectedColor
                      }
                    strokes.add(BrushSegment(currentPoints, strokeColor, 16f))
                    currentPoints = emptyList()
                  }
                },
                onDragCancel = { currentPoints = emptyList() },
              )
            }
        ) {
          if (showGridLines) {
            val dash = PathEffect.dashPathEffect(floatArrayOf(12f, 12f), 0f)
            drawLine(
              color = Color(0xFFB3E0FF),
              start = Offset(0f, size.height * 0.5f),
              end = Offset(size.width, size.height * 0.5f),
              strokeWidth = 2f,
              pathEffect = dash,
            )
            drawLine(
              color = Color(0xFFD4EEFF),
              start = Offset(size.width * 0.5f, 0f),
              end = Offset(size.width * 0.5f, size.height),
              strokeWidth = 1.5f,
              pathEffect = dash,
            )
          }

          strokes.forEach { stroke -> drawSmoothStroke(stroke.points, stroke.color, stroke.width) }
          if (currentPoints.isNotEmpty()) {
            val activeCol =
              if (isRainbowMode) rainbowColors[rainbowIdx % rainbowColors.size] else selectedColor
            drawSmoothStroke(currentPoints, activeCol, 16f)
          }
        }

        Text(
          text = "← Tarik dari kanan ke kiri",
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
          modifier = Modifier.align(Alignment.TopEnd).padding(12.dp),
        )
      }

      // Brush Color & Controls
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          // Rainbow brush button
          Box(
            modifier =
              Modifier.size(38.dp)
                .clip(CircleShape)
                .background(Brush.sweepGradient(rainbowColors))
                .border(
                  width = if (isRainbowMode) 3.dp else 1.dp,
                  color = if (isRainbowMode) MaterialTheme.colorScheme.onBackground else Color.White,
                  shape = CircleShape,
                )
                .clickable { isRainbowMode = true }
                .testTag("rainbow_brush_button"),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Rounded.AutoAwesome,
              contentDescription = "Kuas warna pelangi",
              tint = Color.White,
              modifier = Modifier.size(18.dp),
            )
          }

          palette.forEach { color ->
            val selected = !isRainbowMode && selectedColor == color
            Box(
              modifier =
                Modifier.size(34.dp)
                  .clip(CircleShape)
                  .background(color)
                  .border(
                    width = if (selected) 3.dp else 1.dp,
                    color = if (selected) MaterialTheme.colorScheme.onBackground else Color.White,
                    shape = CircleShape,
                  )
                  .clickable {
                    isRainbowMode = false
                    selectedColor = color
                  }
            )
          }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          OutlinedButton(
            onClick = { showGridLines = !showGridLines },
            modifier = Modifier.minimumInteractiveComponentSize(),
            contentPadding = PaddingValues(horizontal = 10.dp),
          ) {
            Icon(Icons.Rounded.GridOn, contentDescription = "Garis bantu", modifier = Modifier.size(18.dp))
          }
          OutlinedButton(
            onClick = { if (strokes.isNotEmpty()) strokes.removeAt(strokes.lastIndex) },
            enabled = strokes.isNotEmpty(),
            modifier = Modifier.minimumInteractiveComponentSize().testTag("writing_undo_button"),
            contentPadding = PaddingValues(horizontal = 10.dp),
          ) {
            Icon(Icons.AutoMirrored.Rounded.Undo, contentDescription = "Urungkan", modifier = Modifier.size(18.dp))
          }
          OutlinedButton(
            onClick = { strokes.clear() },
            enabled = strokes.isNotEmpty(),
            modifier = Modifier.minimumInteractiveComponentSize().testTag("writing_clear_button"),
            contentPadding = PaddingValues(horizontal = 10.dp),
          ) {
            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Bersihkan", modifier = Modifier.size(18.dp))
          }
        }
      }
    }
  }
}

private fun DrawScope.drawSmoothStroke(
  points: List<Offset>,
  color: Color,
  width: Float,
) {
  if (points.size == 1) {
    drawCircle(color = color, radius = width / 2f, center = points.first())
    return
  }
  val path =
    Path().apply {
      moveTo(points.first().x, points.first().y)
      for (i in 1 until points.size) {
        val prev = points[i - 1]
        val curr = points[i]
        val mid = Offset((prev.x + curr.x) / 2f, (prev.y + curr.y) / 2f)
        quadraticTo(prev.x, prev.y, mid.x, mid.y)
      }
      lineTo(points.last().x, points.last().y)
    }
  drawPath(
    path = path,
    color = color,
    style = Stroke(width = width, cap = StrokeCap.Round, join = StrokeJoin.Round),
  )
}
