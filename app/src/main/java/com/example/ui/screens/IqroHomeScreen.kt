package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ColoredSegment
import com.example.data.model.HijaiyahLetter
import com.example.data.model.IqroJilid
import com.example.data.model.WordColorRule
import com.example.ui.components.ColorLegendStrip
import com.example.ui.components.ColoredArabicText
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.StarGold
import com.example.ui.viewmodel.IqroHomeUiState

@Composable
fun IqroHomeScreen(
  uiState: IqroHomeUiState,
  showColorCoding: Boolean,
  onJilidClick: (Int) -> Unit,
  onPlayHijaiyahDemo: (HijaiyahLetter) -> Unit,
  onTraceHijaiyahClick: (HijaiyahLetter) -> Unit,
  onPlayGreeting: () -> Unit = {},
  modifier: Modifier = Modifier,
) {
  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 720.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item(key = "hero") {
        IqroHeroBanner(
          uiState = uiState,
          onContinueClick = { onJilidClick(uiState.lastOpenedJilid) },
          onPlayGreeting = onPlayGreeting,
        )
      }

      item(key = "color_legend_box") {
        Card(
          shape = RoundedCornerShape(20.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Text(
              text = "Panduan Tulisan Warna Anak",
              style = MaterialTheme.typography.titleMedium,
            )
            Text(
              text = "Setiap warna membantu anak membedakan bunyi vokal, panjang bacaan, pantulan, dan dengung:",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            ColorLegendStrip(modifier = Modifier.fillMaxWidth())
          }
        }
      }

      item(key = "hijaiyah_carousel") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "28 Huruf Hijaiyah (Ketuk untuk Suara)",
              style = MaterialTheme.typography.titleLarge,
            )
          }

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            items(uiState.hijaiyahLetters, key = { it.number }) { letter ->
              HijaiyahQuickCard(
                letter = letter,
                showColorCoding = showColorCoding,
                onSpeakClick = { onPlayHijaiyahDemo(letter) },
                onTraceClick = { onTraceHijaiyahClick(letter) },
              )
            }
          }
        }
      }

      item(key = "jilid_section_header") {
        Text(
          text = "Pilih Buku Iqro (Jilid 1 – 6)",
          style = MaterialTheme.typography.titleLarge,
          modifier = Modifier.padding(top = 4.dp),
        )
      }

      items(uiState.jilids, key = { it.number }) { jilid ->
        val completedInJilid =
          jilid.lessons.count { uiState.progressMap[it.id]?.isCompleted == true }
        JilidCard(
          jilid = jilid,
          completedCount = completedInJilid,
          onClick = { onJilidClick(jilid.number) },
        )
      }

      item { Spacer(modifier = Modifier.height(16.dp)) }
    }
  }
}

@Composable
private fun IqroHeroBanner(
  uiState: IqroHomeUiState,
  onContinueClick: () -> Unit,
  onPlayGreeting: () -> Unit,
) {
  Card(
    shape = RoundedCornerShape(26.dp),
    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Box(modifier = Modifier.fillMaxWidth()) {
      Image(
        painter = painterResource(id = R.drawable.img_hero_kartun_iqro_1797261487674),
        contentDescription = "Ilustrasi kartun anak memakai peci sedang membaca Al-Qur'an",
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxWidth().height(256.dp),
      )
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .height(256.dp)
            .background(
              Brush.horizontalGradient(
                colors =
                  listOf(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.82f),
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                    Color.Transparent,
                  )
              )
            )
      )
      Column(
        modifier = Modifier.fillMaxWidth().height(256.dp).padding(18.dp),
        verticalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.72f), shape = RoundedCornerShape(50)) {
            Text(
              text = "Metode Iqro • Suara Anak Laki-Laki",
              color = Color.White,
              style = MaterialTheme.typography.labelMedium,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            )
          }

          Surface(color = StarGold.copy(alpha = 0.96f), shape = RoundedCornerShape(50)) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = "Bintang terkumpul",
                tint = Color(0xFF4D2800),
                modifier = Modifier.size(16.dp),
              )
              Text(
                text = "${uiState.totalStars} Bintang",
                color = Color(0xFF4D2800),
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        val textShadow = Shadow(color = Color(0x88002B45), offset = Offset(0f, 2f), blurRadius = 6f)
        Column(
          modifier = Modifier.fillMaxWidth(0.72f),
          verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier =
              Modifier.clip(RoundedCornerShape(10.dp))
                .clickable(onClick = onPlayGreeting)
                .minimumInteractiveComponentSize()
                .testTag("elhasiq_greeting_button"),
          ) {
            Text(
              text = "ELHASIQ",
              style =
                MaterialTheme.typography.headlineMedium.copy(
                  fontWeight = FontWeight.ExtraBold,
                  letterSpacing = 2.sp,
                  shadow = textShadow,
                ),
              color = StarGold,
            )
            Icon(
              imageVector = Icons.Rounded.VolumeUp,
              contentDescription = "Putar ajakan mengaji Elhasiq",
              tint = StarGold,
              modifier = Modifier.size(20.dp),
            )
          }
          Text(
            text = "Yuk Belajar Membaca Iqro!",
            style = MaterialTheme.typography.headlineSmall.copy(shadow = textShadow),
            color = Color.White,
          )
          Text(
            text =
              "Selesai ${uiState.completedLessonsCount} dari ${uiState.totalLessonsCount} pelajaran. Ketuk huruf berwarna untuk dengar cara membacanya!",
            style = MaterialTheme.typography.bodyMedium.copy(shadow = textShadow),
            color = Color.White,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
          Spacer(modifier = Modifier.height(2.dp))
          Button(
            onClick = onContinueClick,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("continue_iqro_button"),
            shape = RoundedCornerShape(16.dp),
            colors =
              ButtonDefaults.buttonColors(
                containerColor = StarGold,
                contentColor = Color(0xFF3E2200),
              ),
          ) {
            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "Lanjut: Iqro Jilid ${uiState.lastOpenedJilid}",
              style = MaterialTheme.typography.labelLarge,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun HijaiyahQuickCard(
  letter: HijaiyahLetter,
  showColorCoding: Boolean,
  onSpeakClick: () -> Unit,
  onTraceClick: () -> Unit,
) {
  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
    modifier =
      Modifier.width(128.dp)
        .clip(RoundedCornerShape(20.dp))
        .clickable(onClick = onSpeakClick)
        .testTag("hijaiyah_card_${letter.number}"),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(12.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = letter.name,
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.primary,
        )
        Icon(
          imageVector = Icons.Rounded.VolumeUp,
          contentDescription = "Dengar huruf ${letter.name}",
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(16.dp),
        )
      }

      ColoredArabicText(
        segments =
          listOf(
            ColoredSegment(letter.fathah, WordColorRule.FATHAH_RED),
            ColoredSegment(" ", WordColorRule.NORMAL),
            ColoredSegment(letter.kasrah, WordColorRule.KASRAH_BLUE),
            ColoredSegment(" ", WordColorRule.NORMAL),
            ColoredSegment(letter.dammah, WordColorRule.DAMMAH_GREEN),
          ),
        fallbackArabic = "${letter.fathah} ${letter.kasrah} ${letter.dammah}",
        showColorCoding = showColorCoding,
        fontSize = 24.sp,
        lineHeight = 36.sp,
      )

      Text(
        text = "${letter.fathahLatin} • ${letter.kasrahLatin} • ${letter.dammahLatin}",
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable(onClick = onTraceClick),
      ) {
        Text(
          text = "Latih Tulis",
          style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onSecondaryContainer,
          textAlign = TextAlign.Center,
          modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp, horizontal = 8.dp),
        )
      }
    }
  }
}

@Composable
private fun JilidCard(
  jilid: IqroJilid,
  completedCount: Int,
  onClick: () -> Unit,
) {
  val accent = Color(jilid.accentColorHex)
  val total = jilid.lessons.size
  val isDone = total > 0 && completedCount == total

  Card(
    shape = RoundedCornerShape(22.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    border = BorderStroke(1.8.dp, accent.copy(alpha = 0.55f)),
    modifier =
      Modifier.fillMaxWidth()
        .clip(RoundedCornerShape(22.dp))
        .clickable(onClick = onClick)
        .testTag("jilid_card_${jilid.number}"),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Box(
          modifier = Modifier.size(50.dp).clip(CircleShape).background(accent.copy(alpha = 0.18f)),
          contentAlignment = Alignment.Center,
        ) {
          Text(
            text = "${jilid.number}",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = accent,
          )
        }

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Text(
              text = jilid.title,
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.onSurface,
            )
            if (isDone) {
              Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = "Jilid selesai",
                tint = MintSuccess,
                modifier = Modifier.size(18.dp),
              )
            }
          }
          Text(
            text = jilid.subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }

        Surface(
          color = accent.copy(alpha = 0.12f),
          shape = RoundedCornerShape(14.dp),
        ) {
          Text(
            text = jilid.arabicBadge,
            fontFamily = ArabicFontFamily,
            fontSize = 22.sp,
            color = accent,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
          )
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        LinearProgressIndicator(
          progress = { if (total == 0) 0f else completedCount.toFloat() / total.toFloat() },
          color = accent,
          trackColor = accent.copy(alpha = 0.15f),
          modifier = Modifier.weight(1f).height(8.dp).clip(RoundedCornerShape(4.dp)),
        )
        Text(
          text = "$completedCount/$total Bab",
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Icon(
          imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
          contentDescription = "Buka ${jilid.title}",
          tint = accent,
          modifier = Modifier.size(18.dp),
        )
      }
    }
  }
}
