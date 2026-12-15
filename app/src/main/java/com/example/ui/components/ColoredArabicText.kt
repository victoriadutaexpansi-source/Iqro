package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.example.data.model.ColoredSegment
import com.example.data.model.WordColorRule
import com.example.ui.theme.ArabicFontFamily

@Composable
fun ColoredArabicText(
  segments: List<ColoredSegment>,
  fallbackArabic: String,
  showColorCoding: Boolean,
  fontSize: TextUnit,
  lineHeight: TextUnit,
  textAlign: TextAlign = TextAlign.Center,
  modifier: Modifier = Modifier,
) {
  val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
  val defaultColor = MaterialTheme.colorScheme.onSurface

  val annotated =
    buildAnnotatedString {
      if (!showColorCoding || segments.isEmpty()) {
        withStyle(SpanStyle(color = defaultColor)) { append(fallbackArabic) }
      } else {
        segments.forEach { segment ->
          val segColor =
            if (segment.rule == WordColorRule.NORMAL) defaultColor
            else if (isDark) segment.rule.darkColor
            else segment.rule.lightColor
          withStyle(SpanStyle(color = segColor)) { append(segment.text) }
        }
      }
    }

  CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
    Text(
      text = annotated,
      fontFamily = ArabicFontFamily,
      fontSize = fontSize,
      lineHeight = lineHeight,
      textAlign = textAlign,
      modifier = modifier,
    )
  }
}

@Composable
fun ColorLegendStrip(modifier: Modifier = Modifier) {
  val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
  val legendRules =
    listOf(
      WordColorRule.FATHAH_RED,
      WordColorRule.KASRAH_BLUE,
      WordColorRule.DAMMAH_GREEN,
      WordColorRule.MAD_ORANGE,
      WordColorRule.SUKUN_QALQALAH_PURPLE,
      WordColorRule.GHUNNAH_TASYDID_PINK,
    )

  Row(
    modifier = modifier.horizontalScroll(rememberScrollState()),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    legendRules.forEach { rule ->
      val dotColor = if (isDark) rule.darkColor else rule.lightColor
      Surface(
        shape = RoundedCornerShape(50),
        color = dotColor.copy(alpha = 0.12f),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(dotColor))
          Text(
            text = rule.labelId,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = dotColor,
          )
        }
      }
    }
  }
}
