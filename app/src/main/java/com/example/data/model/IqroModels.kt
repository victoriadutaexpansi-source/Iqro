package com.example.data.model

import androidx.compose.ui.graphics.Color

enum class WordColorRule(
  val labelId: String,
  val shortHint: String,
  val lightColor: Color,
  val darkColor: Color,
) {
  FATHAH_RED(
    labelId = "Fathah (a)",
    shortHint = "Garis di atas, bunyi 'a'",
    lightColor = Color(0xFFFF3B4E),
    darkColor = Color(0xFFFF7B7D),
  ),
  KASRAH_BLUE(
    labelId = "Kasrah (i)",
    shortHint = "Garis di bawah, bunyi 'i'",
    lightColor = Color(0xFF0084FF),
    darkColor = Color(0xFF70B5FF),
  ),
  DAMMAH_GREEN(
    labelId = "Dammah (u)",
    shortHint = "Waw kecil di atas, bunyi 'u'",
    lightColor = Color(0xFF00AD6F),
    darkColor = Color(0xFF5CE2AC),
  ),
  MAD_ORANGE(
    labelId = "Panjang (Mad)",
    shortHint = "Dibaca panjang 2–5 ketukan",
    lightColor = Color(0xFFFF7A00),
    darkColor = Color(0xFFFFB25E),
  ),
  SUKUN_QALQALAH_PURPLE(
    labelId = "Sukun / Pantul",
    shortHint = "Huruf mati, tanwin, atau Qalqalah",
    lightColor = Color(0xFF8B4DFF),
    darkColor = Color(0xFFC29BFF),
  ),
  GHUNNAH_TASYDID_PINK(
    labelId = "Tasydid / Dengung",
    shortHint = "Ditekan atau didengungkan 2 ketukan",
    lightColor = Color(0xFFFF2E85),
    darkColor = Color(0xFFFF79AD),
  ),
  NORMAL(
    labelId = "Biasa",
    shortHint = "Huruf dasar",
    lightColor = Color(0xFF172B3A),
    darkColor = Color(0xFFEAF5FF),
  ),
}

data class ColoredSegment(
  val text: String,
  val rule: WordColorRule,
)

data class IqroTile(
  val id: String,
  val arabic: String,
  val latin: String,
  val ttsPhonetic: String,
  val segments: List<ColoredSegment>,
  val tip: String = "",
  val quranAudioRef: Pair<Int, Int>? = null, // Optional (surah, ayah) for real Qari audio in Jilid 6
) {
  fun qariAudioUrl(): String? {
    val ref = quranAudioRef ?: return null
    val s = ref.first.toString().padStart(3, '0')
    val a = ref.second.toString().padStart(3, '0')
    return "https://everyayah.com/data/Husary_Muallim_128kbps/$s$a.mp3"
  }
}

data class IqroLesson(
  val id: String,
  val jilidNumber: Int,
  val lessonNumber: Int,
  val title: String,
  val subtitle: String,
  val colorGuideNote: String,
  val isWideRow: Boolean = false,
  val tiles: List<IqroTile>,
)

data class IqroJilid(
  val number: Int,
  val title: String,
  val arabicBadge: String,
  val subtitle: String,
  val accentColorHex: Long,
  val lessons: List<IqroLesson>,
)

data class HijaiyahLetter(
  val number: Int,
  val isolated: String,
  val name: String,
  val fathah: String,
  val kasrah: String,
  val dammah: String,
  val fathahLatin: String,
  val kasrahLatin: String,
  val dammahLatin: String,
  val makhrajTip: String,
)

data class LessonProgress(
  val lessonId: String,
  val isCompleted: Boolean = false,
  val starsEarned: Int = 0,
)

data class UserPreferences(
  val arabicFontLevel: Int = 1, // 0=Sedang, 1=Besar, 2=Jumbo
  val showLatin: Boolean = true,
  val showColorCoding: Boolean = true,
  val playbackSpeed: Float = 0.85f,
  val lastOpenedJilid: Int = 1,
)
