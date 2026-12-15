package com.example.data.local

import com.example.data.model.ColoredSegment
import com.example.data.model.IqroJilid
import com.example.data.model.IqroLesson
import com.example.data.model.IqroTile
import com.example.data.model.WordColorRule

object IqroCurriculumPart2 {
  private fun seg(text: String, rule: WordColorRule) = ColoredSegment(text, rule)

  private fun tile(
    id: String,
    arabic: String,
    latin: String,
    ttsPhonetic: String,
    segments: List<ColoredSegment>,
    tip: String = "",
    quranAudioRef: Pair<Int, Int>? = null,
  ) =
    IqroTile(
      id = id,
      arabic = arabic,
      latin = latin,
      ttsPhonetic = ttsPhonetic,
      segments = segments,
      tip = tip,
      quranAudioRef = quranAudioRef,
    )

  val jilid4 =
    IqroJilid(
      number = 4,
      title = "Iqro Jilid 4",
      arabicBadge = "بً بٍ بٌ • قَلْقَلَة",
      subtitle = "Tanwin (an, in, un), Sukun (huruf mati), & Qalqalah",
      accentColorHex = 0xFF9B51E0,
      lessons =
        listOf(
          IqroLesson(
            id = "j4_p1",
            jilidNumber = 4,
            lessonNumber = 1,
            title = "Tanwin: Fathatain (an), Kasratain (in), Dammatain (un)",
            subtitle = "Garis ganda di akhir kata menambah bunyi 'n'",
            colorGuideNote = "Ungu = Tanwin / Sukun! Perhatikan bunyi akhiran -an, -in, -un.",
            tiles =
              listOf(
                tile("j4_1_1", "بًا بٍِ بٌ", "ban - bin - bun", "ban, bin, bun", listOf(seg("بًا", WordColorRule.SUKUN_QALQALAH_PURPLE), seg(" ", WordColorRule.NORMAL), seg("بٍ", WordColorRule.SUKUN_QALQALAH_PURPLE), seg(" ", WordColorRule.NORMAL), seg("بٌ", WordColorRule.SUKUN_QALQALAH_PURPLE))),
                tile("j4_1_2", "اَحَدٌ", "aḥadun", "a ha dun", listOf(seg("اَحَدٌ", WordColorRule.SUKUN_QALQALAH_PURPLE))),
                tile("j4_1_3", "كِتَابًا", "kitāban", "ki taa ban", listOf(seg("كِتَابًا", WordColorRule.MAD_ORANGE)), "Tā panjang 2 ketukan, lalu akhiri dengan 'ban'."),
                tile("j4_1_4", "حَكِيْمٍ", "ḥakīmin", "ha kii min", listOf(seg("حَكِيْمٍ", WordColorRule.SUKUN_QALQALAH_PURPLE))),
                tile("j4_1_5", "عَلِيْمٌ", "'alīmun", "a lii mun", listOf(seg("عَلِيْمٌ", WordColorRule.SUKUN_QALQALAH_PURPLE))),
                tile("j4_1_6", "سَلَامٌ", "salāmun", "sa laa mun", listOf(seg("سَلَامٌ", WordColorRule.MAD_ORANGE))),
              ),
          ),
          IqroLesson(
            id = "j4_p2",
            jilidNumber = 4,
            lessonNumber = 2,
            title = "Huruf Sukun & Pantulan Qalqalah (ب ج د ط ق)",
            subtitle = "Huruf sukun berwarna ungu dibaca mati atau dipantulkan ringan",
            colorGuideNote = "Ungu = Qalqalah / Sukun! Jika huruf ق ط ب ج د bertanda sukun, pantulkan bunyinya secara ringan!",
            isWideRow = true,
            tiles =
              listOf(
                tile("j4_2_1", "لَمْ يَلِدْ", "lam yalid", "lam ya lid", listOf(seg("لَمْ", WordColorRule.SUKUN_QALQALAH_PURPLE), seg(" ", WordColorRule.NORMAL), seg("يَلِدْ", WordColorRule.SUKUN_QALQALAH_PURPLE)), "Mim sukun dibaca mati 'lam', Dal sukun dipantulkan 'yalid'!"),
                tile("j4_2_2", "يَدْخُلُ", "yadkhulu", "yad khu lu", listOf(seg("يَدْخُلُ", WordColorRule.SUKUN_QALQALAH_PURPLE)), "Pantulkan huruf Dal sukun: yad-khulu."),
                tile("j4_2_3", "يَقْرَأُ", "yaqro'u", "yaq ro u", listOf(seg("يَقْرَأُ", WordColorRule.SUKUN_QALQALAH_PURPLE)), "Pantulkan huruf Qof sukun: yaq-ro'u."),
                tile("j4_2_4", "اَبْوَابًا", "abwāban", "ab waa ban", listOf(seg("اَبْوَابًا", WordColorRule.SUKUN_QALQALAH_PURPLE)), "Pantulkan Ba sukun: ab-wāban."),
                tile("j4_2_5", "مَطْلَعِ", "maṭla'i", "mat la i", listOf(seg("مَطْلَعِ", WordColorRule.SUKUN_QALQALAH_PURPLE)), "Pantulkan Tho sukun: maṭ-la'i."),
                tile("j4_2_6", "اَجْرٌ", "ajrun", "aj run", listOf(seg("اَجْرٌ", WordColorRule.SUKUN_QALQALAH_PURPLE)), "Pantulkan Jim sukun: aj-run."),
              ),
          ),
        ),
    )

  val jilid5 =
    IqroJilid(
      number = 5,
      title = "Iqro Jilid 5",
      arabicBadge = "اَلْـ • رَبَّ • اِنَّ",
      subtitle = "Alif Lam, Tasydid (ditekan), & Ghunnah (dengung 2 ketukan)",
      accentColorHex = 0xFFFF4081,
      lessons =
        listOf(
          IqroLesson(
            id = "j5_p1",
            jilidNumber = 5,
            lessonNumber = 1,
            title = "Alif Lam Qamariyah vs Alif Lam Syamsiyah",
            subtitle = "Ungu = 'Al' dibaca jelas • Pink = melebur ke huruf bertasydid",
            colorGuideNote = "Ungu = Alif Lam Qamariyah ('Al' jelas). Pink = Alif Lam Syamsiyah (langsung masuk ke huruf tasydid).",
            isWideRow = true,
            tiles =
              listOf(
                tile("j5_1_1", "اَلْحَمْدُ", "al-ḥamdu", "al ham du", listOf(seg("اَلْحَمْدُ", WordColorRule.SUKUN_QALQALAH_PURPLE)), "Lam sukun dibaca jelas: al-ḥamdu."),
                tile("j5_1_2", "اَلْقَمَرُ", "al-qomaru", "al qo ma ru", listOf(seg("اَلْقَمَرُ", WordColorRule.SUKUN_QALQALAH_PURPLE)), "Lam sukun jelas: al-qomaru."),
                tile("j5_1_3", "اَلشَّمْسُ", "asy-syamsu", "asy syam su", listOf(seg("اَلشَّمْسُ", WordColorRule.GHUNNAH_TASYDID_PINK)), "Lam tidak dibaca, langsung tekan ke Syin: asy-syamsu."),
                tile("j5_1_4", "اَلرَّحْمٰنُ", "ar-raḥmānu", "ar rohmaa nu", listOf(seg("اَلرَّحْمٰنُ", WordColorRule.GHUNNAH_TASYDID_PINK)), "Langsung masuk ke huruf Ro bertasydid: ar-raḥmān."),
                tile("j5_1_5", "اَلنَّاسُ", "an-nāsu", "an naa su", listOf(seg("اَلنَّاسُ", WordColorRule.GHUNNAH_TASYDID_PINK)), "Masuk ke Nun bertasydid dan dengungkan 2 ketukan!"),
              ),
          ),
          IqroLesson(
            id = "j5_p2",
            jilidNumber = 5,
            lessonNumber = 2,
            title = "Tasydid & Ghunnah (Dengung نّ dan مّ)",
            subtitle = "Kata pink bertasydid ditekan; huruf نّ dan مّ didengungkan",
            colorGuideNote = "Pink = Tasydid / Ghunnah! Tahan dengung di hidung selama 2 ketukan pada huruf Nun (نّ) & Mim (مّ) bertasydid.",
            isWideRow = true,
            tiles =
              listOf(
                tile("j5_2_1", "رَبَّ رَبِّ رَبُّ", "rabba - rabbi - rabbu", "rabba, rabbi, rabbu", listOf(seg("رَبَّ", WordColorRule.GHUNNAH_TASYDID_PINK), seg(" ", WordColorRule.NORMAL), seg("رَبِّ", WordColorRule.KASRAH_BLUE), seg(" ", WordColorRule.NORMAL), seg("رَبُّ", WordColorRule.DAMMAH_GREEN)), "Tekan huruf Ba bertasydid seperti dua huruf b."),
                tile("j5_2_2", "اِنَّ", "inna", "in na", listOf(seg("اِنَّ", WordColorRule.GHUNNAH_TASYDID_PINK)), "Ghunnah: dengungkan Nun bertasydid 2 ketukan."),
                tile("j5_2_3", "ثُمَّ", "tsumma", "sum ma", listOf(seg("ثُمَّ", WordColorRule.GHUNNAH_TASYDID_PINK)), "Ghunnah: dengungkan Mim bertasydid 2 ketukan."),
                tile("j5_2_4", "اِيَّاكَ", "iyyāka", "iy yaa ka", listOf(seg("اِيَّاكَ", WordColorRule.GHUNNAH_TASYDID_PINK)), "Tekan Ya bertasydid lalu panjangkan 'yā'."),
                tile("j5_2_5", "تَبَّتْ يَدَا", "tabbat yadā", "tab bat ya daa", listOf(seg("تَبَّتْ", WordColorRule.GHUNNAH_TASYDID_PINK), seg(" ", WordColorRule.NORMAL), seg("يَدَا", WordColorRule.MAD_ORANGE))),
              ),
          ),
        ),
    )

  val jilid6 =
    IqroJilid(
      number = 6,
      title = "Iqro Jilid 6",
      arabicBadge = "تَجْوِيد • آيَات",
      subtitle = "Tajwid dasar (Ikhfa, Idgham, Mad) & latihan baca surat pendek",
      accentColorHex = 0xFF00B884,
      lessons =
        listOf(
          IqroLesson(
            id = "j6_p1",
            jilidNumber = 6,
            lessonNumber = 1,
            title = "Tajwid Dasar: Ikhfa, Idgham, & Iqlab",
            subtitle = "Gabungan aturan warna agar siap membaca Al-Qur'an tartil",
            colorGuideNote = "Pink = Dengung (Idgham Bighunnah / Ikhfa / Iqlab) • Ungu = Sukun / Qalqalah • Oranye = Mad Panjang.",
            isWideRow = true,
            tiles =
              listOf(
                tile("j6_1_1", "مِنْ شَرِّ", "min syarri", "min syar ri", listOf(seg("مِنْ", WordColorRule.GHUNNAH_TASYDID_PINK), seg(" ", WordColorRule.NORMAL), seg("شَرِّ", WordColorRule.KASRAH_BLUE)), "Ikhfa: samarkan bunyi 'n' pada 'min' menuju Syin."),
                tile("j6_1_2", "مَنْ يَّقُوْلُ", "may yaqūlu", "may ya quu lu", listOf(seg("مَنْ", WordColorRule.GHUNNAH_TASYDID_PINK), seg(" ", WordColorRule.NORMAL), seg("يَّقُوْلُ", WordColorRule.MAD_ORANGE)), "Idgham Bighunnah: Nun sukun melebur berdengung ke Ya."),
                tile("j6_1_3", "مِنْۢ بَعْدِ", "mim ba'di", "mim ba di", listOf(seg("مِنْۢ", WordColorRule.GHUNNAH_TASYDID_PINK), seg(" ", WordColorRule.NORMAL), seg("بَعْدِ", WordColorRule.SUKUN_QALQALAH_PURPLE)), "Iqlab: Nun sukun bertemu Ba berubah menjadi bunyi 'm' berdengung."),
                tile("j6_1_4", "وَلَمْ يَكُنْ لَّهٗ", "wa lam yakul lahū", "wa lam ya kul la huu", listOf(seg("وَلَمْ", WordColorRule.SUKUN_QALQALAH_PURPLE), seg(" ", WordColorRule.NORMAL), seg("يَكُنْ", WordColorRule.NORMAL), seg(" ", WordColorRule.NORMAL), seg("لَّهٗ", WordColorRule.MAD_ORANGE)), "Idgham Bilaghunnah: Nun melebur ke Lam tanpa dengung."),
              ),
          ),
          IqroLesson(
            id = "j6_p2",
            jilidNumber = 6,
            lessonNumber = 2,
            title = "Praktek Surat Al-Ikhlas (Suara Anak Laki-Laki)",
            subtitle = "Ketuk setiap ayat untuk mendengar bacaan suara anak laki-laki bahasa Indonesia",
            colorGuideNote = "Tulisan berwarna memandu panjang bacaan (Oranye), pantulan Qalqalah (Ungu), dan dengung/tasydid (Pink).",
            isWideRow = true,
            tiles =
              listOf(
                tile(
                  "j6_2_1",
                  "قُلْ هُوَ اللّٰهُ اَحَدٌ",
                  "Qul huwallāhu aḥad",
                  "qul huwallahu ahad",
                  listOf(
                    seg("قُلْ", WordColorRule.SUKUN_QALQALAH_PURPLE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("هُوَ", WordColorRule.DAMMAH_GREEN),
                    seg(" ", WordColorRule.NORMAL),
                    seg("اللّٰهُ", WordColorRule.MAD_ORANGE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("اَحَدٌ", WordColorRule.SUKUN_QALQALAH_PURPLE),
                  ),
                  "Pantulkan huruf Dal (د) di akhir ayat!",
                  quranAudioRef = 112 to 1,
                ),
                tile(
                  "j6_2_2",
                  "اَللّٰهُ الصَّمَدُ",
                  "Allāhuṣ-ṣamad",
                  "allahus somad",
                  listOf(
                    seg("اَللّٰهُ", WordColorRule.MAD_ORANGE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("الصَّمَدُ", WordColorRule.GHUNNAH_TASYDID_PINK),
                  ),
                  "Tekan Shad bertasydid dan pantulkan Dal di akhir.",
                  quranAudioRef = 112 to 2,
                ),
                tile(
                  "j6_2_3",
                  "لَمْ يَلِدْ وَلَمْ يُوْلَدْ",
                  "Lam yalid wa lam yūlad",
                  "lam yalid wa lam yulad",
                  listOf(
                    seg("لَمْ", WordColorRule.SUKUN_QALQALAH_PURPLE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("يَلِدْ", WordColorRule.SUKUN_QALQALAH_PURPLE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("وَلَمْ", WordColorRule.SUKUN_QALQALAH_PURPLE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("يُوْلَدْ", WordColorRule.MAD_ORANGE),
                  ),
                  "Pantulkan Dal pada 'yalid' dan 'yūlad'.",
                  quranAudioRef = 112 to 3,
                ),
                tile(
                  "j6_2_4",
                  "وَلَمْ يَكُنْ لَّهٗ كُفُوًا اَحَدٌ",
                  "Wa lam yakul lahū kufuwan aḥad",
                  "wa lam yakul lahu kufuwan ahad",
                  listOf(
                    seg("وَلَمْ", WordColorRule.SUKUN_QALQALAH_PURPLE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("يَكُنْ", WordColorRule.FATHAH_RED),
                    seg(" ", WordColorRule.NORMAL),
                    seg("لَّهٗ", WordColorRule.MAD_ORANGE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("كُفُوًا", WordColorRule.DAMMAH_GREEN),
                    seg(" ", WordColorRule.NORMAL),
                    seg("اَحَدٌ", WordColorRule.SUKUN_QALQALAH_PURPLE),
                  ),
                  "Nun melebur ke Lam ('yakul-lahū') dan akhiri dengan pantulan Dal.",
                  quranAudioRef = 112 to 4,
                ),
              ),
          ),
          IqroLesson(
            id = "j6_p3",
            jilidNumber = 6,
            lessonNumber = 3,
            title = "Praktek Surat An-Nas (Suara Anak Laki-Laki)",
            subtitle = "Latihan bacaan dengung Ghunnah (Pink) dan Ikhfa",
            colorGuideNote = "Perhatikan kata berwarna Pink: dengungkan huruf Nun bertasydid (نَّ) selama 2 ketukan!",
            isWideRow = true,
            tiles =
              listOf(
                tile(
                  "j6_3_1",
                  "قُلْ اَعُوْذُ بِرَبِّ النَّاسِ",
                  "Qul a'ūżu birabbin-nās",
                  "qul a'udzu birabbin nas",
                  listOf(
                    seg("قُلْ", WordColorRule.SUKUN_QALQALAH_PURPLE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("اَعُوْذُ", WordColorRule.MAD_ORANGE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("بِرَبِّ", WordColorRule.KASRAH_BLUE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("النَّاسِ", WordColorRule.GHUNNAH_TASYDID_PINK),
                  ),
                  "Dengungkan 'an-nās' 2 ketukan.",
                  quranAudioRef = 114 to 1,
                ),
                tile(
                  "j6_3_2",
                  "مَلِكِ النَّاسِ",
                  "Malikin-nās",
                  "malikin nas",
                  listOf(
                    seg("مَلِكِ", WordColorRule.KASRAH_BLUE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("النَّاسِ", WordColorRule.GHUNNAH_TASYDID_PINK),
                  ),
                  quranAudioRef = 114 to 2,
                ),
                tile(
                  "j6_3_3",
                  "اِلٰهِ النَّاسِ",
                  "Ilāhin-nās",
                  "ilahin nas",
                  listOf(
                    seg("اِلٰهِ", WordColorRule.MAD_ORANGE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("النَّاسِ", WordColorRule.GHUNNAH_TASYDID_PINK),
                  ),
                  quranAudioRef = 114 to 3,
                ),
                tile(
                  "j6_3_4",
                  "مِنْ شَرِّ الْوَسْوَاسِ الْخَنَّاسِ",
                  "Min syarril-waswāsil-khannās",
                  "min syarril waswasil khannas",
                  listOf(
                    seg("مِنْ", WordColorRule.GHUNNAH_TASYDID_PINK),
                    seg(" ", WordColorRule.NORMAL),
                    seg("شَرِّ", WordColorRule.KASRAH_BLUE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("الْوَسْوَاسِ", WordColorRule.MAD_ORANGE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("الْخَنَّاسِ", WordColorRule.GHUNNAH_TASYDID_PINK),
                  ),
                  quranAudioRef = 114 to 4,
                ),
                tile(
                  "j6_3_5",
                  "الَّذِيْ يُوَسْوِسُ فِيْ صُدُوْرِ النَّاسِ",
                  "Allażī yuwaswisu fī ṣudūrin-nās",
                  "alladzi yuwaswisu fi shudurin nas",
                  listOf(
                    seg("الَّذِيْ", WordColorRule.MAD_ORANGE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("يُوَسْوِسُ", WordColorRule.SUKUN_QALQALAH_PURPLE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("فِيْ", WordColorRule.MAD_ORANGE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("صُدُوْرِ", WordColorRule.DAMMAH_GREEN),
                    seg(" ", WordColorRule.NORMAL),
                    seg("النَّاسِ", WordColorRule.GHUNNAH_TASYDID_PINK),
                  ),
                  quranAudioRef = 114 to 5,
                ),
                tile(
                  "j6_3_6",
                  "مِنَ الْجِنَّةِ وَالنَّاسِ",
                  "Minal-jinnati wan-nās",
                  "minal jinnati wan nas",
                  listOf(
                    seg("مِنَ", WordColorRule.KASRAH_BLUE),
                    seg(" ", WordColorRule.NORMAL),
                    seg("الْجِنَّةِ", WordColorRule.GHUNNAH_TASYDID_PINK),
                    seg(" ", WordColorRule.NORMAL),
                    seg("وَالنَّاسِ", WordColorRule.GHUNNAH_TASYDID_PINK),
                  ),
                  quranAudioRef = 114 to 6,
                ),
              ),
          ),
        ),
    )

  val allJilids: List<IqroJilid> =
    listOf(
      IqroCurriculumPart1.jilid1,
      IqroCurriculumPart1.jilid2,
      IqroCurriculumPart1.jilid3,
      jilid4,
      jilid5,
      jilid6,
    )

  fun findJilid(number: Int): IqroJilid =
    allJilids.firstOrNull { it.number == number } ?: allJilids.first()
}
