package com.example.data.local

import com.example.data.model.ColoredSegment
import com.example.data.model.HijaiyahLetter
import com.example.data.model.IqroJilid
import com.example.data.model.IqroLesson
import com.example.data.model.IqroTile
import com.example.data.model.WordColorRule

object IqroCurriculumPart1 {

  val hijaiyahLetters: List<HijaiyahLetter> =
    listOf(
      HijaiyahLetter(1, "ا", "Alif", "اَ", "اِ", "اُ", "a", "i", "u", "Suara ringan terbuka dari rongga mulut."),
      HijaiyahLetter(2, "ب", "Ba", "بَ", "بِ", "بُ", "ba", "bi", "bu", "Rapatkan kedua bibir lalu lepas ringan."),
      HijaiyahLetter(3, "ت", "Ta", "تَ", "تِ", "تُ", "ta", "ti", "tu", "Ujung lidah menyentuh pangkal gigi seri atas."),
      HijaiyahLetter(4, "ث", "Tsa", "ثَ", "ثِ", "ثُ", "tsa", "tsi", "tsu", "Ujung lidah menyentuh lembut ujung gigi seri atas."),
      HijaiyahLetter(5, "ج", "Jim", "جَ", "جِ", "جُ", "ja", "ji", "ju", "Tengah lidah menyentuh langit-langit atas."),
      HijaiyahLetter(6, "ح", "Ha", "حَ", "حِ", "حُ", "ḥa", "ḥi", "ḥu", "Suara bersih berhembus dari tengah tenggorokan."),
      HijaiyahLetter(7, "خ", "Kho", "خَ", "خِ", "خُ", "kho", "khi", "khu", "Dari tenggorokan atas, agak tebal seperti mendengkur halus."),
      HijaiyahLetter(8, "د", "Dal", "دَ", "دِ", "دُ", "da", "di", "du", "Ujung lidah menempel di pangkal gigi seri atas."),
      HijaiyahLetter(9, "ذ", "Dzal", "ذَ", "ذِ", "ذُ", "dza", "dzi", "dzu", "Ujung lidah di ujung gigi atas, berdesis lembut."),
      HijaiyahLetter(10, "ر", "Ro", "رَ", "رِ", "رُ", "ro", "ri", "ru", "Punggung ujung lidah menyentuh gusi atas."),
      HijaiyahLetter(11, "ز", "Zai", "زَ", "زِ", "زُ", "za", "zi", "zu", "Ujung lidah dekat gigi seri bawah dengan desis."),
      HijaiyahLetter(12, "س", "Sin", "سَ", "سِ", "سُ", "sa", "si", "su", "Desis tipis dan ringan melalui celah gigi."),
      HijaiyahLetter(13, "ش", "Syin", "شَ", "شِ", "شُ", "sya", "syi", "syu", "Tengah lidah ke langit-langit dengan hembusan angin menyebar."),
      HijaiyahLetter(14, "ص", "Shod", "صَ", "صِ", "صُ", "sho", "shi", "shu", "Huruf tebal, pangkal lidah terangkat ke langit-langit."),
      HijaiyahLetter(15, "ض", "Dhod", "ضَ", "ضِ", "ضُ", "dho", "dhi", "dhu", "Tepi lidah menyentuh geraham atas dengan suara tebal."),
      HijaiyahLetter(16, "ط", "Tho", "طَ", "طِ", "طُ", "tho", "thi", "thu", "Ujung lidah di pangkal gigi atas, dibaca tebal."),
      HijaiyahLetter(17, "ظ", "Zho", "ظَ", "ظِ", "ظُ", "zho", "zhi", "zhu", "Ujung lidah di ujung gigi atas, dibaca tebal."),
      HijaiyahLetter(18, "ع", "'Ain", "عَ", "عِ", "عُ", "'a", "'i", "'u", "Keluar jelas dari tengah tenggorokan."),
      HijaiyahLetter(19, "غ", "Ghoin", "غَ", "غِ", "غُ", "gho", "ghi", "ghu", "Dari tenggorokan atas, bulat dan agak tebal."),
      HijaiyahLetter(20, "ف", "Fa", "فَ", "فِ", "فُ", "fa", "fi", "fu", "Ujung gigi atas menyentuh bibir bawah bagian dalam."),
      HijaiyahLetter(21, "ق", "Qof", "قَ", "قِ", "قُ", "qo", "qi", "qu", "Pangkal lidah menyentuh langit-langit lunak, suara bulat."),
      HijaiyahLetter(22, "ك", "Kaf", "كَ", "كِ", "كُ", "ka", "ki", "ku", "Pangkal lidah sedikit ke depan dari Qof, suara tipis."),
      HijaiyahLetter(23, "ل", "Lam", "لَ", "لِ", "لُ", "la", "li", "lu", "Tepi ujung lidah menyentuh gusi atas."),
      HijaiyahLetter(24, "م", "Mim", "مَ", "مِ", "مُ", "ma", "mi", "mu", "Kedua bibir tertutup ringan sambil mengalirkan suara lewat hidung."),
      HijaiyahLetter(25, "ن", "Nun", "نَ", "نِ", "نُ", "na", "ni", "nu", "Ujung lidah ke gusi atas, sedikit dengung ringan."),
      HijaiyahLetter(26, "و", "Waw", "وَ", "وِ", "وُ", "wa", "wi", "wu", "Moncongkan kedua bibir membentuk huruf 'w'."),
      HijaiyahLetter(27, "هـ", "Ha", "هَ", "هِ", "هُ", "ha", "hi", "hu", "Hembusan lembut dari pangkal tenggorokan (dada)."),
      HijaiyahLetter(28, "ي", "Ya", "يَ", "يِ", "يُ", "ya", "yi", "yu", "Tengah lidah terangkat ringan ke langit-langit."),
    )

  private fun seg(text: String, rule: WordColorRule) = ColoredSegment(text, rule)

  private fun tile(
    id: String,
    arabic: String,
    latin: String,
    ttsPhonetic: String,
    segments: List<ColoredSegment>,
    tip: String = "",
  ) = IqroTile(id = id, arabic = arabic, latin = latin, ttsPhonetic = ttsPhonetic, segments = segments, tip = tip)

  val jilid1 =
    IqroJilid(
      number = 1,
      title = "Iqro Jilid 1",
      arabicBadge = "اَ بَ تَ",
      subtitle = "Mengenal huruf Hijaiyah & harakat Fathah ('a')",
      accentColorHex = 0xFFFF4D6D,
      lessons =
        listOf(
          IqroLesson(
            id = "j1_p1",
            jilidNumber = 1,
            lessonNumber = 1,
            title = "Huruf Awal: A - Ba - Ta - Tsa",
            subtitle = "Semua bertanda Fathah (merah = bunyi 'a' pendek dan tegas)",
            colorGuideNote = "Merah = Fathah (garis di atas dibaca 'a'). Ketuk setiap kotak untuk mendengar suaranya!",
            tiles =
              listOf(
                tile("j1_1_1", "اَ", "a", "a", listOf(seg("اَ", WordColorRule.FATHAH_RED)), "Alif berfathah dibaca 'a' pendek."),
                tile("j1_1_2", "بَ", "ba", "ba", listOf(seg("بَ", WordColorRule.FATHAH_RED)), "Ba berfathah, rapatkan bibir lalu baca 'ba'."),
                tile("j1_1_3", "تَ", "ta", "ta", listOf(seg("تَ", WordColorRule.FATHAH_RED)), "Ta berfathah dengan 2 titik di atas."),
                tile("j1_1_4", "ثَ", "tsa", "sa", listOf(seg("ثَ", WordColorRule.FATHAH_RED)), "Tsa dengan 3 titik di atas, ujung lidah di ujung gigi."),
                tile("j1_1_5", "اَ بَ", "a - ba", "a ba", listOf(seg("اَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("بَ", WordColorRule.FATHAH_RED)), "Baca sambung cepat: a-ba."),
                tile("j1_1_6", "بَ تَ", "ba - ta", "ba ta", listOf(seg("بَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("تَ", WordColorRule.FATHAH_RED)), "Baca pendek: ba-ta."),
                tile("j1_1_7", "تَ ثَ", "ta - tsa", "ta sa", listOf(seg("تَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("ثَ", WordColorRule.FATHAH_RED)), "Bedakan bunyi 'ta' dan 'tsa'."),
                tile("j1_1_8", "بَ تَ ثَ", "ba - ta - tsa", "ba ta sa", listOf(seg("بَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("تَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("ثَ", WordColorRule.FATHAH_RED)), "Latihan 3 huruf berurutan."),
              ),
          ),
          IqroLesson(
            id = "j1_p2",
            jilidNumber = 1,
            lessonNumber = 2,
            title = "Huruf Ja - Ha - Kho - Da - Dza",
            subtitle = "Membedakan titik di tengah, tanpa titik, dan titik di atas",
            colorGuideNote = "Perhatikan letak titik huruf! Merah = Fathah dibaca pendek tanpa dipanjangkan.",
            tiles =
              listOf(
                tile("j1_2_1", "جَ", "ja", "ja", listOf(seg("جَ", WordColorRule.FATHAH_RED)), "Jim punya 1 titik di tengah perutnya."),
                tile("j1_2_2", "حَ", "ḥa", "ha", listOf(seg("حَ", WordColorRule.FATHAH_RED)), "Ha tidak bertitik, bunyi bersih dari tengah tenggorokan."),
                tile("j1_2_3", "خَ", "kho", "kho", listOf(seg("خَ", WordColorRule.FATHAH_RED)), "Kho bertitik 1 di atas kepala."),
                tile("j1_2_4", "دَ", "da", "da", listOf(seg("دَ", WordColorRule.FATHAH_RED)), "Dal tidak bertitik."),
                tile("j1_2_5", "ذَ", "dza", "dza", listOf(seg("ذَ", WordColorRule.FATHAH_RED)), "Dzal punya 1 titik di atas."),
                tile("j1_2_6", "جَ حَ خَ", "ja - ḥa - kho", "ja ha kho", listOf(seg("جَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("حَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("خَ", WordColorRule.FATHAH_RED))),
                tile("j1_2_7", "خَ دَ ذَ", "kho - da - dza", "kho da dza", listOf(seg("خَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("دَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("ذَ", WordColorRule.FATHAH_RED))),
                tile("j1_2_8", "بَ جَ دَ", "ba - ja - da", "ba ja da", listOf(seg("بَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("جَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("دَ", WordColorRule.FATHAH_RED))),
              ),
          ),
          IqroLesson(
            id = "j1_p3",
            jilidNumber = 1,
            lessonNumber = 3,
            title = "Huruf Ro - Zai - Sa - Sya - Sho - Dho",
            subtitle = "Melatih huruf tipis dan huruf tebal",
            colorGuideNote = "Sho (صَ) dan Dho (ضَ) dibaca lebih bulat dan tebal daripada Sa (سَ) dan Da (دَ).",
            tiles =
              listOf(
                tile("j1_3_1", "رَ", "ro", "ro", listOf(seg("رَ", WordColorRule.FATHAH_RED))),
                tile("j1_3_2", "زَ", "za", "za", listOf(seg("زَ", WordColorRule.FATHAH_RED))),
                tile("j1_3_3", "سَ", "sa", "sa", listOf(seg("سَ", WordColorRule.FATHAH_RED))),
                tile("j1_3_4", "شَ", "sya", "sya", listOf(seg("شَ", WordColorRule.FATHAH_RED))),
                tile("j1_3_5", "صَ", "sho", "sho", listOf(seg("صَ", WordColorRule.FATHAH_RED))),
                tile("j1_3_6", "ضَ", "dho", "dho", listOf(seg("ضَ", WordColorRule.FATHAH_RED))),
                tile("j1_3_7", "سَ شَ صَ", "sa - sya - sho", "sa sya sho", listOf(seg("سَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("شَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("صَ", WordColorRule.FATHAH_RED))),
                tile("j1_3_8", "رَ زَ ضَ", "ro - za - dho", "ro za dho", listOf(seg("رَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("زَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("ضَ", WordColorRule.FATHAH_RED))),
              ),
          ),
          IqroLesson(
            id = "j1_p4",
            jilidNumber = 1,
            lessonNumber = 4,
            title = "Huruf Tho sampai Ya (طَ - يَ)",
            subtitle = "Menyelesaikan seluruh huruf Hijaiyah berfathah",
            colorGuideNote = "Latih terus membaca huruf secara acak agar hafal bentuknya tanpa mengeja!",
            tiles =
              listOf(
                tile("j1_4_1", "طَ ظَ", "tho - zho", "tho zho", listOf(seg("طَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("ظَ", WordColorRule.FATHAH_RED))),
                tile("j1_4_2", "عَ غَ", "'a - gho", "a gho", listOf(seg("عَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("غَ", WordColorRule.FATHAH_RED))),
                tile("j1_4_3", "فَ قَ", "fa - qo", "fa qo", listOf(seg("فَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("قَ", WordColorRule.FATHAH_RED))),
                tile("j1_4_4", "كَ لَ مَ", "ka - la - ma", "ka la ma", listOf(seg("كَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("لَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("مَ", WordColorRule.FATHAH_RED))),
                tile("j1_4_5", "نَ وَ هَ", "na - wa - ha", "na wa ha", listOf(seg("نَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("وَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("هَ", WordColorRule.FATHAH_RED))),
                tile("j1_4_6", "يَ عَ لَ", "ya - 'a - la", "ya a la", listOf(seg("يَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("عَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("لَ", WordColorRule.FATHAH_RED))),
              ),
          ),
        ),
    )

  val jilid2 =
    IqroJilid(
      number = 2,
      title = "Iqro Jilid 2",
      arabicBadge = "كَتَبَ • قَالَ",
      subtitle = "Huruf sambung & bacaan panjang Fathah + Alif ('ā')",
      accentColorHex = 0xFFFF8C00,
      lessons =
        listOf(
          IqroLesson(
            id = "j2_p1",
            jilidNumber = 2,
            lessonNumber = 1,
            title = "Membaca Kata Sambung Pendek",
            subtitle = "Kata berwarna merah dibaca pendek, cepat, dan terputus-putus",
            colorGuideNote = "Merah = semua huruf berfathah pendek (1 ketukan). Perhatikan perubahan bentuk huruf saat bersambung!",
            tiles =
              listOf(
                tile("j2_1_1", "بَتَ", "bata", "ba ta", listOf(seg("بَتَ", WordColorRule.FATHAH_RED)), "Ba di awal, Ta di akhir."),
                tile("j2_1_2", "ثَبَتَ", "tsabata", "sa ba ta", listOf(seg("ثَبَتَ", WordColorRule.FATHAH_RED))),
                tile("j2_1_3", "كَتَبَ", "kataba", "ka ta ba", listOf(seg("كَتَبَ", WordColorRule.FATHAH_RED)), "Artinya: Dia telah menulis."),
                tile("j2_1_4", "جَعَلَ", "ja'ala", "ja a la", listOf(seg("جَعَلَ", WordColorRule.FATHAH_RED))),
                tile("j2_1_5", "ذَهَبَ", "dzahaba", "dza ha ba", listOf(seg("ذَهَبَ", WordColorRule.FATHAH_RED))),
                tile("j2_1_6", "خَلَقَ", "kholaqa", "kho la qo", listOf(seg("خَلَقَ", WordColorRule.FATHAH_RED)), "Artinya: Dia telah menciptakan."),
                tile("j2_1_7", "نَصَرَ", "nashoro", "na sho ro", listOf(seg("نَصَرَ", WordColorRule.FATHAH_RED))),
                tile("j2_1_8", "فَعَلَ", "fa'ala", "fa a la", listOf(seg("فَعَلَ", WordColorRule.FATHAH_RED))),
              ),
          ),
          IqroLesson(
            id = "j2_p2",
            jilidNumber = 2,
            lessonNumber = 2,
            title = "Bacaan Panjang dengan Alif (Mad Thabi'i)",
            subtitle = "Kata oranye memiliki Alif mati sehingga dibaca panjang 2 ketukan",
            colorGuideNote = "Oranye = Bacaan Panjang (Mad)! Tarik suara 'ā' selama 2 ayunan ketika ada Alif sesudah Fathah.",
            isWideRow = true,
            tiles =
              listOf(
                tile("j2_2_1", "قَالَ", "qālā", "qoo la", listOf(seg("قَالَ", WordColorRule.MAD_ORANGE)), "Qof berfathah + Alif dibaca panjang 'qā', Lam pendek 'la'."),
                tile("j2_2_2", "كَانَ", "kānā", "kaa na", listOf(seg("كَانَ", WordColorRule.MAD_ORANGE)), "Kaf + Alif dibaca panjang 'kā'."),
                tile("j2_2_3", "تَابَ", "tāba", "taa ba", listOf(seg("تَابَ", WordColorRule.MAD_ORANGE))),
                tile("j2_2_4", "مَا وَمَا", "mā wa mā", "maa wa maa", listOf(seg("مَا", WordColorRule.MAD_ORANGE), seg(" ", WordColorRule.NORMAL), seg("وَمَا", WordColorRule.MAD_ORANGE)), "Bandingkan 'wa' pendek dengan 'mā' panjang."),
                tile("j2_2_5", "كَتَبَ كَاتَبَ", "kataba - kātaba", "ka ta ba, kaa ta ba", listOf(seg("كَتَبَ", WordColorRule.FATHAH_RED), seg("  ", WordColorRule.NORMAL), seg("كَاتَبَ", WordColorRule.MAD_ORANGE)), "Merah = pendek semua; Oranye = 'kā' panjang 2 ketukan!"),
                tile("j2_2_6", "جَاهَدَ", "jāhada", "jaa ha da", listOf(seg("جَاهَدَ", WordColorRule.MAD_ORANGE))),
              ),
          ),
        ),
    )

  val jilid3 =
    IqroJilid(
      number = 3,
      title = "Iqro Jilid 3",
      arabicBadge = "بِ بِـ • بُ بُـ",
      subtitle = "Mengenal harakat Kasrah ('i'), Dammah ('u'), dan Mad Ya/Waw",
      accentColorHex = 0xFF0099FF,
      lessons =
        listOf(
          IqroLesson(
            id = "j3_p1",
            jilidNumber = 3,
            lessonNumber = 1,
            title = "Harakat Kasrah (Biru = 'i') & Dammah (Hijau = 'u')",
            subtitle = "Kenali bunyi 'i' di bawah huruf dan 'u' di atas huruf",
            colorGuideNote = "Merah = a • Biru = i • Hijau = u. Latih perbedaan vokal a-i-u dengan jelas!",
            tiles =
              listOf(
                tile("j3_1_1", "اَ اِ اُ", "a - i - u", "a, i, u", listOf(seg("اَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("اِ", WordColorRule.KASRAH_BLUE), seg(" ", WordColorRule.NORMAL), seg("اُ", WordColorRule.DAMMAH_GREEN))),
                tile("j3_1_2", "بَ بِ بُ", "ba - bi - bu", "ba, bi, bu", listOf(seg("بَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("بِ", WordColorRule.KASRAH_BLUE), seg(" ", WordColorRule.NORMAL), seg("بُ", WordColorRule.DAMMAH_GREEN))),
                tile("j3_1_3", "تَ تِ تُ", "ta - ti - tu", "ta, ti, tu", listOf(seg("تَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("تِ", WordColorRule.KASRAH_BLUE), seg(" ", WordColorRule.NORMAL), seg("تُ", WordColorRule.DAMMAH_GREEN))),
                tile("j3_1_4", "جَ جِ جُ", "ja - ji - ju", "ja, ji, ju", listOf(seg("جَ", WordColorRule.FATHAH_RED), seg(" ", WordColorRule.NORMAL), seg("جِ", WordColorRule.KASRAH_BLUE), seg(" ", WordColorRule.NORMAL), seg("جُ", WordColorRule.DAMMAH_GREEN))),
                tile("j3_1_5", "كُتِبَ", "kutiba", "ku ti ba", listOf(seg("كُتِبَ", WordColorRule.DAMMAH_GREEN)), "Gabungan u - i - a: ku-ti-ba."),
                tile("j3_1_6", "عُلِمَ", "'ulima", "u li ma", listOf(seg("عُلِمَ", WordColorRule.KASRAH_BLUE)), "Gabungan u - i - a: 'u-li-ma."),
                tile("j3_1_7", "خُلِقَ", "khuliqo", "khu li qo", listOf(seg("خُلِقَ", WordColorRule.DAMMAH_GREEN))),
                tile("j3_1_8", "سَمِعَ", "sami'a", "sa mi a", listOf(seg("سَمِعَ", WordColorRule.KASRAH_BLUE))),
              ),
          ),
          IqroLesson(
            id = "j3_p2",
            jilidNumber = 3,
            lessonNumber = 2,
            title = "Bacaan Panjang 'ī' (Kasrah + Ya) & 'ū' (Dammah + Waw)",
            subtitle = "Huruf oranye dibaca panjang 2 ketukan",
            colorGuideNote = "Oranye = Mad Panjang! Kasrah bertemu Ya sukun dibaca 'ī', Dammah bertemu Waw sukun dibaca 'ū'.",
            isWideRow = true,
            tiles =
              listOf(
                tile("j3_2_1", "فِيْ", "fī", "fii", listOf(seg("فِيْ", WordColorRule.MAD_ORANGE)), "Fa kasrah + Ya sukun = fī (panjang 2 ketukan)."),
                tile("j3_2_2", "قِيْلَ", "qīla", "qii la", listOf(seg("قِيْلَ", WordColorRule.MAD_ORANGE))),
                tile("j3_2_3", "نُوْرُ", "nūru", "nuu ru", listOf(seg("نُوْرُ", WordColorRule.MAD_ORANGE)), "Nun dammah + Waw sukun = nū (panjang 2 ketukan)."),
                tile("j3_2_4", "يَقُوْلُ", "yaqūlu", "ya quu lu", listOf(seg("يَقُوْلُ", WordColorRule.MAD_ORANGE))),
                tile("j3_2_5", "عَلِيْمٌ كَرِيْمٌ", "'alīmun karīmun", "a lii mun, ka rii mun", listOf(seg("عَلِيْمٌ", WordColorRule.MAD_ORANGE), seg("  ", WordColorRule.NORMAL), seg("كَرِيْمٌ", WordColorRule.MAD_ORANGE))),
                tile("j3_2_6", "غَفُوْرٌ رَحِيْمٌ", "ghafūrur raḥīmun", "gho fuu rur ro hii mun", listOf(seg("غَفُوْرٌ", WordColorRule.MAD_ORANGE), seg("  ", WordColorRule.NORMAL), seg("رَحِيْمٌ", WordColorRule.MAD_ORANGE))),
              ),
          ),
        ),
    )
}
