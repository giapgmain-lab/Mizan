import { LEARN_MORE_PART_1 } from "./learn-more-data-1.js";
import { LEARN_MORE_PART_2 } from "./learn-more-data-2.js";

const ALL_GUIDES = {
  ...LEARN_MORE_PART_1,
  ...LEARN_MORE_PART_2
};

const LM_EN = {
  learn_more: "Learn More",
  back_to_app: "Back to Main App",
  overview_title: "Understanding This Principle",
  verses_title: "Authentic Quranic Guidance",
  lesson_label: "Key Lesson",
  scenarios_title: "Contemporary Life Scenarios",
  how_to_respond: "How to Respond",
  steps_title: "Practical Daily Steps",
  reset_title: "If You Slipped — Gentle Reset",
  closing_ar: "وَاللَّهُ أَعْلَمُ",
  closing_title: "And Allah Knows Best",
  closing_body:
    "Elwazn shares these reflections strictly to support daily awareness and growth. We warmly encourage you to also read, verify, and reflect directly on the Quran for yourself.",
  return_today: "Return to Today's Checklist",
  cat_prayer: "Daily Prayer",
  cat_must_do: "Must-Do Obligation",
  cat_must_avoid: "Must-Avoid Boundary",
  cat_siyam: "Ramadan • Siyam",
  cat_quran: "Ramadan • Quran",
  cat_zakat: "Ramadan • Zakat & Charity",
  cat_focus: "Daily Focus Action",
  translating_label: "Translating guide (Quranic verses remain in English)…",
  translation_retry: "Retry",
  translation_note: "Quranic verses stay in Arabic and English."
};

const LM_LOCALES = {
  ar: {
    learn_more: "اعرف المزيد",
    back_to_app: "العودة إلى التطبيق الرئيسي",
    overview_title: "فهم هذا المبدأ",
    verses_title: "آيات قرآنية موثقة",
    lesson_label: "الدرس الأساسي",
    scenarios_title: "مواقف من الحياة المعاصرة",
    how_to_respond: "كيف تتصرف بحكمة",
    steps_title: "خطوات عملية يومية",
    reset_title: "إذا تعثّرت — إعادة ضبط لطيفة",
    closing_title: "والله أعلم",
    closing_body:
      "يشارك الوزن هذه التأملات لدعم الوعي اليومي فقط. نشجعك بصدق على قراءة القرآن الكريم مباشرة وتدبّر آياته والتحقق بنفسك.",
    return_today: "العودة إلى قائمة اليوم",
    cat_prayer: "صلاة يومية",
    cat_must_do: "واجب يومي",
    cat_must_avoid: "حد يجب تجنبه",
    cat_siyam: "رمضان • صيام",
    cat_quran: "رمضان • قرآن",
    cat_zakat: "رمضان • زكاة وصدقة",
    cat_focus: "تركيز اليوم",
    translating_label: "جارٍ ترجمة الدليل (تبقى الآيات القرآنية بالعربية والإنجليزية)…",
    translation_retry: "إعادة المحاولة",
    translation_note: "تبقى الآيات القرآنية بالعربية والإنجليزية."
  },
  ur: {
    learn_more: "مزید جانیں",
    back_to_app: "مرکزی ایپ پر واپس جائیں",
    overview_title: "اس اصول کی سمجھ",
    verses_title: "مستند قرآنی رہنمائی",
    lesson_label: "اہم سبق",
    scenarios_title: "عصرِ حاضر کے عملی حالات",
    how_to_respond: "مناسب ردعمل",
    steps_title: "عملی روزمرہ اقدامات",
    reset_title: "اگر لغزش ہو جائے — نئی شروعات",
    closing_title: "اور اللہ بہتر جانتا ہے",
    closing_body:
      "الوزن یہ رہنمائی صرف روزمرہ شعور میں مدد کے لیے پیش کرتا ہے۔ ہم آپ کو تلقین کرتے ہیں کہ آپ خود بھی قرآنِ مجید کا مطالعہ اور تدبر کریں۔",
    return_today: "آج کی فہرست پر واپس جائیں",
    cat_prayer: "روزانہ نماز",
    cat_must_do: "روزانہ فرض / عمل",
    cat_must_avoid: "ممنوع حد",
    cat_siyam: "رمضان • صیام",
    cat_quran: "رمضان • قرآن",
    cat_zakat: "رمضان • زکوٰۃ و خیرات",
    cat_focus: "آج کا ہدف",
    translating_label: "رہنما کا ترجمہ ہو رہا ہے (قرآنی آیات انگریزی میں رہیں گی)…",
    translation_retry: "دوبارہ کوشش کریں",
    translation_note: "قرآنی آیات عربی اور انگریزی میں رہتی ہیں۔"
  },
  fa: {
    learn_more: "بیشتر بدانید",
    back_to_app: "بازگشت به برنامه اصلی",
    overview_title: "درک این اصل",
    verses_title: "راهنمای اصیل قرآنی",
    lesson_label: "نکته کلیدی",
    scenarios_title: "موقعیت‌های زندگی معاصر",
    how_to_respond: "نحوه پاسخ صحیح",
    steps_title: "گام‌های عملی روزانه",
    reset_title: "اگر لغزشی رخ داد — بازآغاز آرام",
    closing_title: "و خداوند داناتر است",
    closing_body:
      "الوزن این تأملات را تنها برای تقویت آگاهی روزانه ارائه می‌کند. صمیمانه توصیه می‌کنیم خودتان نیز مستقیماً قرآن را بخوانید و تدبر کنید.",
    return_today: "بازگشت به فهرست امروز",
    cat_prayer: "نماز روزانه",
    cat_must_do: "تکلیف روزانه",
    cat_must_avoid: "مرز پرهیز",
    cat_siyam: "رمضان • روزه",
    cat_quran: "رمضان • قرآن",
    cat_zakat: "رمضان • زکات و انفاق",
    cat_focus: "تمرکز امروز",
    translating_label: "در حال ترجمه راهنما (آیات قرآن به انگلیسی باقی می‌مانند)…",
    translation_retry: "تلاش مجدد",
    translation_note: "آیات قرآن به عربی و انگلیسی باقی می‌مانند."
  },
  bn: {
    learn_more: "আরও জানুন",
    back_to_app: "মূল অ্যাপে ফিরে যান",
    overview_title: "এই মূলনীতির গভীর ধারণা",
    verses_title: "প্রামাণিক কুরআনের নির্দেশনা",
    lesson_label: "মূল শিক্ষা",
    scenarios_title: "আধুনিক জীবনের বাস্তব উদাহরণ",
    how_to_respond: "কীভাবে সাড়া দেবেন",
    steps_title: "দৈনন্দিন বাস্তব পদক্ষেপ",
    reset_title: "ভুল হয়ে গেলে — শান্তভাবে ঘুরে দাঁড়ান",
    closing_title: "আর আল্লাহই সবচেয়ে ভালো জানেন",
    closing_body:
      "এলওয়াজন কেবল দৈনন্দিন সচেতনতা বাড়াতে এই ভাবনাগুলো তুলে ধরে। আমরা আপনাকে আন্তরিকভাবে অনুরোধ করি, আপনি নিজেও সরাসরি কুরআন পড়ুন এবং চিন্তা করুন।",
    return_today: "আজকের তালিকায় ফিরে যান",
    cat_prayer: "দৈনিক নামাজ",
    cat_must_do: "অবশ্য করণীয়",
    cat_must_avoid: "বর্জনীয় সীমা",
    cat_siyam: "রমজান • সিয়াম",
    cat_quran: "রমজান • কুরআন",
    cat_zakat: "রমজান • যাকাত ও দান",
    cat_focus: "আজকের ফোকাস",
    translating_label: "বিস্তারিত নির্দেশিকা অনুবাদ হচ্ছে (কুরআনের আয়াত ইংরেজিতে থাকবে)…",
    translation_retry: "আবার চেষ্টা করুন",
    translation_note: "কুরআনের আয়াত আরবি ও ইংরেজিতে রাখা হয়েছে।"
  },
  id: {
    learn_more: "Pelajari Lebih Lanjut",
    back_to_app: "Kembali ke Aplikasi Utama",
    overview_title: "Memahami Prinsip Ini",
    verses_title: "Petunjuk Al-Qur'an Autentik",
    lesson_label: "Pelajaran Utama",
    scenarios_title: "Skenario Kehidupan Modern",
    how_to_respond: "Cara Menyikapi",
    steps_title: "Langkah Praktis Harian",
    reset_title: "Jika Terpeleset — Mulai Ulang dengan Tenang",
    closing_title: "Dan Allah Maha Mengetahui",
    closing_body:
      "Elwazn membagikan refleksi ini untuk membantu kesadaran harian. Kami sangat menganjurkan Anda untuk membaca dan merenungi Al-Qur'an secara langsung.",
    return_today: "Kembali ke Daftar Hari Ini",
    cat_prayer: "Salat Harian",
    cat_must_do: "Kewajiban Harian",
    cat_must_avoid: "Batasan Dihindari",
    cat_siyam: "Ramadan • Siyam",
    cat_quran: "Ramadan • Al-Qur'an",
    cat_zakat: "Ramadan • Zakat & Sedekah",
    cat_focus: "Fokus Hari Ini",
    translating_label: "Menerjemahkan panduan (ayat Al-Qur'an tetap dalam bahasa Inggris)…",
    translation_retry: "Coba lagi",
    translation_note: "Ayat Al-Qur'an tetap dalam bahasa Arab & Inggris."
  },
  ms: {
    learn_more: "Ketahui Lebih Lanjut",
    back_to_app: "Kembali ke Aplikasi Utama",
    overview_title: "Memahami Prinsip Ini",
    verses_title: "Panduan al-Quran Sahih",
    lesson_label: "Pengajaran Utama",
    scenarios_title: "Situasi Kehidupan Moden",
    how_to_respond: "Cara Bertindak",
    steps_title: "Langkah Praktikal Harian",
    reset_title: "Jika Terkhilaf — Mulakan Semula",
    closing_title: "Dan Allah Lebih Mengetahui",
    closing_body:
      "Elwazn berkongsi renungan ini untuk membantu kesedaran harian. Kami menggalakkan anda membaca dan meneliti al-Quran secara langsung sendiri.",
    return_today: "Kembali ke Senarai Hari Ini",
    cat_prayer: "Solat Harian",
    cat_must_do: "Kewajipan Harian",
    cat_must_avoid: "Batasan Dijauhi",
    cat_siyam: "Ramadan • Siyam",
    cat_quran: "Ramadan • al-Quran",
    cat_zakat: "Ramadan • Zakat & Sedekah",
    cat_focus: "Fokus Hari Ini",
    translating_label: "Menterjemah panduan (ayat al-Quran kekal dalam bahasa Inggeris)…",
    translation_retry: "Cuba lagi",
    translation_note: "Ayat al-Quran kekal dalam bahasa Arab & Inggeris."
  },
  tr: {
    learn_more: "Daha Fazla Bilgi",
    back_to_app: "Ana Uygulamaya Dön",
    overview_title: "Bu İlkeyi Anlamak",
    verses_title: "Otantik Kur'an Rehberliği",
    lesson_label: "Temel Ders",
    scenarios_title: "Günümüz Yaşam Senaryoları",
    how_to_respond: "Nasıl Davranmalı",
    steps_title: "Pratik Günlük Adımlar",
    reset_title: "Hata Olduysa — Sakin Yeniden Başlangıç",
    closing_title: "En İyisini Allah Bilir",
    closing_body:
      "Elwazn bu hatırlatmaları yalnızca günlük farkındalığa destek olmak için paylaşır. Kur'an'ı doğrudan kendinizin de okuyup düşünmesini içtenlikle öneririz.",
    return_today: "Bugünün Listesine Dön",
    cat_prayer: "Günlük Namaz",
    cat_must_do: "Günlük Sorumluluk",
    cat_must_avoid: "Kaçınılacak Sınır",
    cat_siyam: "Ramazan • Sıyam",
    cat_quran: "Ramazan • Kur'an",
    cat_zakat: "Ramazan • Zekât ve Yardım",
    cat_focus: "Günün Odağı",
    translating_label: "Rehber çevriliyor (Kur'an ayetleri İngilizce kalır)…",
    translation_retry: "Tekrar dene",
    translation_note: "Kur'an ayetleri Arapça ve İngilizce olarak korunur."
  },
  fr: {
    learn_more: "En savoir plus",
    back_to_app: "Retour à l'application",
    overview_title: "Comprendre ce principe",
    verses_title: "Guidance coranique authentique",
    lesson_label: "Leçon clé",
    scenarios_title: "Scénarios de la vie moderne",
    how_to_respond: "Comment réagir",
    steps_title: "Actions concrètes au quotidien",
    reset_title: "En cas d'erreur — Repartir calmement",
    closing_title: "Et Allah sait mieux",
    closing_body:
      "Elwazn partage ces réflexions pour soutenir votre vigilance quotidienne. Nous vous encourageons vivement à lire et méditer directement le Coran par vous-même.",
    return_today: "Retour à la liste du jour",
    cat_prayer: "Prière quotidienne",
    cat_must_do: "Obligation quotidienne",
    cat_must_avoid: "Limite à éviter",
    cat_siyam: "Ramadan • Siyam",
    cat_quran: "Ramadan • Coran",
    cat_zakat: "Ramadan • Zakat & Charité",
    cat_focus: "Focus du jour",
    translating_label: "Traduction du guide en cours (les versets restent en anglais)…",
    translation_retry: "Réessayer",
    translation_note: "Les versets du Coran restent en arabe et en anglais."
  },
  es: {
    learn_more: "Aprender más",
    back_to_app: "Volver a la app principal",
    overview_title: "Comprender este principio",
    verses_title: "Guía coránica auténtica",
    lesson_label: "Lección clave",
    scenarios_title: "Escenarios de la vida moderna",
    how_to_respond: "Cómo responder",
    steps_title: "Pasos prácticos diarios",
    reset_title: "Si tropezaste — Reinicio sereno",
    closing_title: "Y Dios sabe mejor",
    closing_body:
      "Elwazn comparte estas reflexiones para apoyar tu conciencia diaria. Te animamos sinceramente a leer y reflexionar directamente en el Corán por ti mismo.",
    return_today: "Volver a la lista de hoy",
    cat_prayer: "Oración diaria",
    cat_must_do: "Deber diario",
    cat_must_avoid: "Límite a evitar",
    cat_siyam: "Ramadán • Siyam",
    cat_quran: "Ramadán • Corán",
    cat_zakat: "Ramadán • Zakat y caridad",
    cat_focus: "Enfoque de hoy",
    translating_label: "Traduciendo la guía (los versículos permanecen en inglés)…",
    translation_retry: "Reintentar",
    translation_note: "Los versículos del Corán permanecen en árabe e inglés."
  },
  hi: {
    learn_more: "और जानें",
    back_to_app: "मुख्य ऐप पर लौटें",
    overview_title: "इस सिद्धांत को समझें",
    verses_title: "प्रामाणिक क़ुरआनी मार्गदर्शन",
    lesson_label: "मुख्य सीख",
    scenarios_title: "आधुनिक जीवन के उदाहरण",
    how_to_respond: "सही प्रतिक्रिया",
    steps_title: "दैनिक व्यावहारिक कदम",
    reset_title: "चूक हो जाए तो — शांत नई शुरुआत",
    closing_title: "और अल्लाह ही सबसे बेहतर जानता है",
    closing_body:
      "एलवाज़्न ये विचार केवल दैनिक जागरूकता के लिए साझा करता है। हम आपको प्रेरित करते हैं कि आप स्वयं भी सीधे क़ुरआन पढ़ें और मनन करें।",
    return_today: "आज की सूची पर लौटें",
    cat_prayer: "दैनिक नमाज़",
    cat_must_do: "दैनिक कर्तव्य",
    cat_must_avoid: "बचने की सीमा",
    cat_siyam: "रमज़ान • सियाम",
    cat_quran: "रमज़ान • क़ुरआन",
    cat_zakat: "रमज़ान • ज़कात व दान",
    cat_focus: "आज का फोकस",
    translating_label: "मार्गदर्शिका का अनुवाद हो रहा है (क़ुरआन की आयतें अंग्रेज़ी में रहेंगी)…",
    translation_retry: "पुनः प्रयास करें",
    translation_note: "क़ुरआन की आयतें अरबी और अंग्रेज़ी में रखी गई हैं।"
  },
  zh: {
    learn_more: "了解更多",
    back_to_app: "返回主应用",
    overview_title: "理解这一原则",
    verses_title: "真实的《古兰经》指引",
    lesson_label: "核心启发",
    scenarios_title: "现代生活场景",
    how_to_respond: "如何妥善应对",
    steps_title: "每日实用步骤",
    reset_title: "如有疏失 — 平静重新开始",
    closing_title: "真主至知",
    closing_body:
      "Elwazn 分享这些反思旨在帮助日常省察。我们诚挚鼓励您亲自直接阅读并思考《古兰经》。",
    return_today: "返回今日清单",
    cat_prayer: "每日礼拜",
    cat_must_do: "每日必行",
    cat_must_avoid: "每日禁忌",
    cat_siyam: "斋月 • 斋戒",
    cat_quran: "斋月 • 古兰经",
    cat_zakat: "斋月 • 天课与施舍",
    cat_focus: "今日重点",
    translating_label: "正在翻译指南（《古兰经》经文保留英文）…",
    translation_retry: "重试",
    translation_note: "《古兰经》经文保留阿拉伯文与英文。"
  },
  ru: {
    learn_more: "Подробнее",
    back_to_app: "Вернуться в приложение",
    overview_title: "Понимание этого принципа",
    verses_title: "Подлинное наставление Корана",
    lesson_label: "Главный урок",
    scenarios_title: "Современные жизненные ситуации",
    how_to_respond: "Как поступить",
    steps_title: "Практические шаги на день",
    reset_title: "Если оступились — спокойное обновление",
    closing_title: "А Аллах знает лучше",
    closing_body:
      "Elwazn делится этими размышлениями лишь для поддержки ежедневной осознанности. Мы искренне советуем вам также самостоятельно читать и изучать Коран.",
    return_today: "Вернуться к списку на сегодня",
    cat_prayer: "Ежедневная молитва",
    cat_must_do: "Обязанность на день",
    cat_must_avoid: "Граница запрета",
    cat_siyam: "Рамадан • Пост",
    cat_quran: "Рамадан • Коран",
    cat_zakat: "Рамадан • Закят и милостыня",
    cat_focus: "Фокус дня",
    translating_label: "Переводим руководство (аяты Корана остаются на английском)…",
    translation_retry: "Повторить",
    translation_note: "Аяты Корана сохраняются на арабском и английском."
  },
  pt: {
    learn_more: "Saiba mais",
    back_to_app: "Voltar ao app principal",
    overview_title: "Compreendendo este princípio",
    verses_title: "Orientação autêntica do Alcorão",
    lesson_label: "Lição principal",
    scenarios_title: "Cenários da vida contemporânea",
    how_to_respond: "Como responder",
    steps_title: "Passos práticos diários",
    reset_title: "Se houver deslize — Recomeço sereno",
    closing_title: "E Deus sabe melhor",
    closing_body:
      "O Elwazn compartilha essas reflexões para apoiar a consciência diária. Encorajamos você a também ler e refletir diretamente sobre o Alcorão por conta própria.",
    return_today: "Voltar à lista de hoje",
    cat_prayer: "Oração diária",
    cat_must_do: "Dever diário",
    cat_must_avoid: "Limite a evitar",
    cat_siyam: "Ramadã • Siyam",
    cat_quran: "Ramadã • Alcorão",
    cat_zakat: "Ramadã • Zakat e caridade",
    cat_focus: "Foco de hoje",
    translating_label: "Traduzindo o guia (os versículos permanecem em inglês)…",
    translation_retry: "Tentar novamente",
    translation_note: "Os versículos do Alcorão ficam em árabe e inglês."
  },
  de: {
    learn_more: "Mehr erfahren",
    back_to_app: "Zurück zur Haupt-App",
    overview_title: "Dieses Prinzip verstehen",
    verses_title: "Authentische Koran-Weisung",
    lesson_label: "Kernbotschaft",
    scenarios_title: "Moderne Alltagsszenarien",
    how_to_respond: "Richtig reagieren",
    steps_title: "Praktische Alltagsschritte",
    reset_title: "Bei einem Fehltritt — Ruhiger Neustart",
    closing_title: "Und Allah weiß es am besten",
    closing_body:
      "Elwazn teilt diese Impulse zur täglichen Achtsamkeit. Wir ermutigen dich herzlich, den Koran auch selbst direkt zu lesen und zu reflektieren.",
    return_today: "Zurück zur heutigen Liste",
    cat_prayer: "Tägliches Gebet",
    cat_must_do: "Tägliche Pflicht",
    cat_must_avoid: "Zu vermeidende Grenze",
    cat_siyam: "Ramadan • Siyam",
    cat_quran: "Ramadan • Koran",
    cat_zakat: "Ramadan • Zakat & Spende",
    cat_focus: "Tagesfokus",
    translating_label: "Leitfaden wird übersetzt (Koranverse bleiben auf Englisch)…",
    translation_retry: "Erneut versuchen",
    translation_note: "Koranverse bleiben auf Arabisch und Englisch."
  },
  sw: {
    learn_more: "Jifunze Zaidi",
    back_to_app: "Rudi kwenye Programu Kuu",
    overview_title: "Kuelewa Kanuni Hii",
    verses_title: "Mwongozo Halisi wa Qur'ani",
    lesson_label: "Somo Kuu",
    scenarios_title: "Mifano ya Maisha ya Sasa",
    how_to_respond: "Jinsi ya Kujibu",
    steps_title: "Hatua za Vitendo Kila Siku",
    reset_title: "Ukikosea — Anza Tena kwa Utulivu",
    closing_title: "Na Mwenyezi Mungu Ndie Mjuzi Zaidi",
    closing_body:
      "Elwazn inashiriki tafakari hizi kusaidia uangalifu wa kila siku. Tunakuhimiza pia usome na kutafakari Qur'ani moja kwa moja wewe mwenyewe.",
    return_today: "Rudi kwenye Orodha ya Leo",
    cat_prayer: "Swala ya Kila Siku",
    cat_must_do: "Wajibu wa Kila Siku",
    cat_must_avoid: "Mpaka wa Kuepuka",
    cat_siyam: "Ramadhani • Siyam",
    cat_quran: "Ramadhani • Qur'ani",
    cat_zakat: "Ramadhani • Zaka na Sadaka",
    cat_focus: "Lengo la Leo",
    translating_label: "Inatafsiri mwongozo (aya za Qur'ani zinabaki kwa Kiingereza)…",
    translation_retry: "Jaribu tena",
    translation_note: "Aya za Qur'ani zinabaki kwa Kiarabu na Kiingereza."
  },
  ha: {
    learn_more: "Ƙara Sani",
    back_to_app: "Koma Babban Manhaja",
    overview_title: "Fahimtar Wannan Ka'ida",
    verses_title: "Sahihin Shiriyar Alkur'ani",
    lesson_label: "Babban Darasi",
    scenarios_title: "Misalan Rayuwar Yau",
    how_to_respond: "Yadda Za A Mayar da Martani",
    steps_title: "Matakan Aiki na Yau da Kullum",
    reset_title: "Idan An Yi Kuskure — Sabon Farawa",
    closing_title: "Kuma Allah Shi Ne Mafi Sani",
    closing_body:
      "Elwazn tana raba waɗannan tunani ne don taimakon kulawa ta yau da kullum. Muna ƙarfafa ka kai ma ka karanta Alkur'ani kai tsaye ka yi tunani.",
    return_today: "Koma Jerin Yau",
    cat_prayer: "Sallar Yau da Kullum",
    cat_must_do: "Abin da Ake Bukata",
    cat_must_avoid: "Iyakar da Ake Guje",
    cat_siyam: "Ramadan • Azumi",
    cat_quran: "Ramadan • Alkur'ani",
    cat_zakat: "Ramadan • Zakka da Sadaka",
    cat_focus: "Mayar da Hankali",
    translating_label: "Ana fassara jagora (ayoyin Alkur'ani suna nan da Turanci)…",
    translation_retry: "Sake gwadawa",
    translation_note: "Ayoyin Alkur'ani suna nan da Larabci da Turanci."
  },
  ps: {
    learn_more: "نور معلومات",
    back_to_app: "اصلي اپلېکېشن ته ستنېدل",
    overview_title: "د دې اصل پېژندنه",
    verses_title: "د قرآن کره لارښوونه",
    lesson_label: "اصلي درس",
    scenarios_title: "د اوسني ژوند بېلګې",
    how_to_respond: "سم غبرګون",
    steps_title: "ورځني عملي ګامونه",
    reset_title: "که تېروتنه وشي — آرام پیل",
    closing_title: "او الله ښه پوهېږي",
    closing_body:
      "الوزن دا څرګندونې يوازې د ورځني پام لپاره شریکوي. موږ تاسې هڅوو چې پخپله هم قرآن کریم مستقیم ولولئ او تدبر پکې وکړئ.",
    return_today: "د نن لېست ته ستنېدل",
    cat_prayer: "ورځنی لمونځ",
    cat_must_do: "ورځنۍ دنده",
    cat_must_avoid: "د پرهېز پوله",
    cat_siyam: "روژه • صیام",
    cat_quran: "روژه • قرآن",
    cat_zakat: "روژه • زکات او صدقه",
    cat_focus: "د نن تمرکز",
    translating_label: "لارښود ژباړل کېږي (قرآني آیاتونه په انګلیسي پاتې کېږي)…",
    translation_retry: "بیا هڅه وکړئ",
    translation_note: "قرآني آیاتونه په عربي او انګلیسي پاتې کېږي."
  },
  uz: {
    learn_more: "Batafsil",
    back_to_app: "Asosiy ilovaga qaytish",
    overview_title: "Ushbu tamoyilni tushunish",
    verses_title: "Asl Qur'oniy hidoyat",
    lesson_label: "Asosiy saboq",
    scenarios_title: "Zamonaviy hayotiy holatlar",
    how_to_respond: "Qanday javob berish kerak",
    steps_title: "Kundalik amaliy qadamlar",
    reset_title: "Xato bo'lsa — xotirjam yangi boshlanish",
    closing_title: "Alloh eng yaxshi Biluvchidir",
    closing_body:
      "Elwazn bu mulohazalarni kundalik hushyorlik uchun ulashadi. Sizni ham Qur'onni bevosita o'zingiz o'qib, tafakkur qilishga chorlaymiz.",
    return_today: "Bugungi ro'yxatga qaytish",
    cat_prayer: "Kundalik namoz",
    cat_must_do: "Kundalik vazifa",
    cat_must_avoid: "Saqlanish chegarasi",
    cat_siyam: "Ramazon • Ro'za",
    cat_quran: "Ramazon • Qur'on",
    cat_zakat: "Ramazon • Zakot va sadaqa",
    cat_focus: "Bugungi e'tibor",
    translating_label: "Qo'llanma tarjima qilinmoqda (Qur'on oyatlari ingliz tilida qoladi)…",
    translation_retry: "Qayta urinish",
    translation_note: "Qur'on oyatlari arab va ingliz tilida saqlanadi."
  },
  ta: {
    learn_more: "மேலும் அறிக",
    back_to_app: "முதன்மை செயலிக்கே திரும்புக",
    overview_title: "இந்தக் கோட்பாட்டைப் புரிந்துகொள்ளுதல்",
    verses_title: "நம்பகமான குர்ஆன் வழிகாட்டுதல்",
    lesson_label: "முக்கிய பாடம்",
    scenarios_title: "நவீன வாழ்க்கை சூழ்நிலைகள்",
    how_to_respond: "எவ்வாறு எதிர்கொள்வது",
    steps_title: "தினசரி நடைமுறைப் படிகள்",
    reset_title: "தவறு நடந்தால் — அமைதியான மீட்டமைப்பு",
    closing_title: "அல்லாஹ்வே மிக அறிந்தவன்",
    closing_body:
      "தினசரி விழிப்புணர்வுக்காக மட்டுமே Elwazn இந்தச் சிந்தனைகளைப் பகிர்கிறது. நீங்களும் நேரடியாக குர்ஆனைப் படித்துச் சிந்திக்குமாறு அன்புடன் கேட்டுக்கொள்கிறோம்.",
    return_today: "இன்றைய பட்டியலுக்குத் திரும்புக",
    cat_prayer: "தினசரி தொழுகை",
    cat_must_do: "தினசரி கடமை",
    cat_must_avoid: "தவிர்க்க வேண்டிய எல்லை",
    cat_siyam: "ரமலான் • நோன்பு",
    cat_quran: "ரமலான் • குர்ஆன்",
    cat_zakat: "ரமலான் • ஜகாத் & தர்மம்",
    cat_focus: "இன்றைய கவனம்",
    translating_label: "வழிகாட்டி மொழிபெயர்க்கப்படுகிறது (குர்ஆன் வசனங்கள் ஆங்கிலத்தில் இருக்கும்)…",
    translation_retry: "மீண்டும் முயல்க",
    translation_note: "குர்ஆன் வசனங்கள் அரபு மற்றும் ஆங்கிலத்தில் வைக்கப்படுகின்றன."
  }
};

export function lmText(lang, key) {
  const loc = LM_LOCALES[lang];
  return (loc && loc[key]) || LM_EN[key] || key;
}

export function getLearnMoreGuide(id, fallback = {}) {
  if (ALL_GUIDES[id]) return ALL_GUIDES[id];
  return {
    id,
    categoryKey: fallback.categoryKey || "focus",
    categoryLabel: fallback.categoryLabel || "Daily Focus Action",
    arabicTitle: "الْمِيزَان",
    title: fallback.title || "Daily Quranic Reflection",
    subtitle: "A focused daily step toward balance, sincerity, and steady character.",
    overview:
      fallback.summary ||
      "Small, intentional actions practiced consistently reshape our attention, speech, and habits over time. Rather than waiting for perfection, the Quran calls us toward truthful awareness, steady effort, and immediate renewal whenever we fall short.",
    verses: [
      {
        arabic: "إِنَّ اللَّهَ يَأْمُرُ بِالْعَدْلِ وَالْإِحْسَانِ",
        translation: "Indeed, God commands justice and excellence.",
        ref: fallback.verseRef || "Surah An-Nahl 16:90",
        lesson: "Even a small daily commitment carries dignity when done with sincerity and fairness."
      },
      {
        arabic: "إِنَّ الْحَسَنَاتِ يُذْهِبْنَ السَّيِّئَاتِ",
        translation: "Indeed, good deeds wipe away bad deeds.",
        ref: "Surah Hud 11:114",
        lesson: "Consistent positive action repairs drift and restores forward momentum."
      }
    ],
    scenarios: [
      {
        context: "Work & Study",
        title: "During a crowded schedule",
        detail: "When deadlines compete for your attention, meaningful habits are the first thing pushed aside.",
        response: "Shrink the step down to two calm minutes and tie it to an existing routine or prayer window."
      },
      {
        context: "Digital Life",
        title: "When notifications pull you off course",
        detail: "Phone alerts and feeds break intention before you even realize you switched tasks.",
        response: "Place your phone face down for 10 minutes and finish this single intentional step first."
      }
    ],
    practicalSteps: [
      "Pause for one quiet breath and state a simple, sincere intention.",
      "Complete this step without seeking praise, screenshots, or validation.",
      "If today felt messy, take the smallest honest version now and reset calmly for tomorrow."
    ],
    resetNote: ""
  };
}

function makeNode(tag, className, text) {
  const n = document.createElement(tag);
  if (className) n.className = className;
  if (text !== undefined && text !== null) n.textContent = text;
  return n;
}

export function renderLearnMoreView(container, guide, lang, onBack, options = {}) {
  while (container.firstChild) container.removeChild(container.firstChild);
  const isAvoid = guide.categoryKey === "must_avoid";
  const catLabel = lmText(lang, `cat_${guide.categoryKey}`) || guide.categoryLabel;
  const { isTranslating = false, error = "", onRetry = null } = options;

  // Persistent sticky top bar
  const topBar = makeNode("header", "lm-topbar");
  const topInner = makeNode("div", "lm-topbar-inner");
  const backTop = makeNode("button", "lm-back-pill");
  backTop.type = "button";
  backTop.id = "btn-lm-back-top";
  backTop.append(makeNode("span", "lm-back-arrow", "←"), makeNode("span", "", lmText(lang, "back_to_app")));
  backTop.addEventListener("click", onBack);

  const topBadge = makeNode("span", `lm-cat-badge${isAvoid ? " avoid" : ""}`, catLabel);
  topInner.append(backTop, topBadge);
  topBar.appendChild(topInner);
  container.appendChild(topBar);

  // Main editorial article body
  const main = makeNode("main", "lm-main");

  // Hero sanctuary banner
  const hero = makeNode("section", `lm-hero${isAvoid ? " avoid" : ""}`);
  hero.appendChild(makeNode("span", "lm-hero-pill", catLabel));
  const arTitle = makeNode("p", "calligraphy lm-hero-ar", guide.arabicTitle);
  arTitle.setAttribute("lang", "ar");
  arTitle.setAttribute("dir", "rtl");
  hero.appendChild(arTitle);
  hero.appendChild(makeNode("h1", "display-serif lm-hero-title", guide.title));
  hero.appendChild(makeNode("p", "lm-hero-sub", guide.subtitle));
  if (Array.isArray(guide.verses) && guide.verses.length) {
    const refsRow = makeNode("div", "lm-hero-refs");
    guide.verses.forEach((v) => refsRow.appendChild(makeNode("span", "lm-hero-ref-chip", v.ref)));
    hero.appendChild(refsRow);
  }
  main.appendChild(hero);

  // Subtle translation status or retry bar (for non-English languages)
  if (lang && lang !== "en" && (isTranslating || error)) {
    const statusBar = makeNode("div", `lm-translate-bar${error ? " error" : ""}`);
    if (isTranslating) {
      const spinner = makeNode("span", "lm-spinner");
      spinner.setAttribute("aria-hidden", "true");
      statusBar.append(spinner, makeNode("span", "lm-translate-text", lmText(lang, "translating_label")));
    } else if (error) {
      statusBar.appendChild(makeNode("span", "lm-translate-text", error));
      if (typeof onRetry === "function") {
        const retryBtn = makeNode("button", "lm-retry-btn", lmText(lang, "translation_retry"));
        retryBtn.type = "button";
        retryBtn.addEventListener("click", onRetry);
        statusBar.appendChild(retryBtn);
      }
    }
    main.appendChild(statusBar);
  }

  // Overview card
  const ov = makeNode("section", "lm-card");
  ov.appendChild(makeNode("h2", "display-serif lm-section-title", lmText(lang, "overview_title")));
  ov.appendChild(makeNode("p", "lm-body-text", guide.overview));
  main.appendChild(ov);

  // Quranic verses section
  if (Array.isArray(guide.verses) && guide.verses.length) {
    const vWrap = makeNode("section", "lm-group");
    vWrap.appendChild(makeNode("h2", "display-serif lm-group-title", lmText(lang, "verses_title")));
    guide.verses.forEach((v) => {
      const vc = makeNode("article", "lm-verse-card");
      const va = makeNode("p", "calligraphy lm-verse-ar", v.arabic);
      va.setAttribute("lang", "ar");
      va.setAttribute("dir", "rtl");
      vc.appendChild(va);
      if (lang !== "ar" && v.translation) {
        vc.appendChild(makeNode("p", "lm-verse-tr", `“${v.translation}”`));
      }
      const refWrap = makeNode("div", "lm-verse-ref-wrap");
      refWrap.appendChild(makeNode("span", "lm-verse-ref-pill", v.ref));
      vc.appendChild(refWrap);
      if (v.lesson) {
        vc.appendChild(makeNode("p", "lm-verse-lesson", `${lmText(lang, "lesson_label")}: ${v.lesson}`));
      }
      vWrap.appendChild(vc);
    });
    main.appendChild(vWrap);
  }

  // Contemporary life scenarios
  if (Array.isArray(guide.scenarios) && guide.scenarios.length) {
    const sWrap = makeNode("section", "lm-group");
    sWrap.appendChild(makeNode("h2", "display-serif lm-group-title", lmText(lang, "scenarios_title")));
    const grid = makeNode("div", "lm-scenarios-grid");
    guide.scenarios.forEach((sc) => {
      const scCard = makeNode("article", "lm-scenario-card");
      scCard.appendChild(makeNode("span", "lm-scenario-ctx", sc.context));
      scCard.appendChild(makeNode("h3", "lm-scenario-title", sc.title));
      scCard.appendChild(makeNode("p", "lm-scenario-detail", sc.detail));
      const respBox = makeNode("div", "lm-scenario-resp");
      respBox.appendChild(makeNode("span", "lm-resp-label", lmText(lang, "how_to_respond")));
      respBox.appendChild(makeNode("p", "lm-resp-text", sc.response));
      scCard.appendChild(respBox);
      grid.appendChild(scCard);
    });
    sWrap.appendChild(grid);
    main.appendChild(sWrap);
  }

  // Practical steps
  if (Array.isArray(guide.practicalSteps) && guide.practicalSteps.length) {
    const stepsCard = makeNode("section", "lm-card lm-steps-card");
    stepsCard.appendChild(makeNode("h2", "display-serif lm-section-title", lmText(lang, "steps_title")));
    const list = makeNode("ol", "lm-steps-list");
    guide.practicalSteps.forEach((st) => list.appendChild(makeNode("li", "", st)));
    stepsCard.appendChild(list);
    main.appendChild(stepsCard);
  }

  // Gentle reset box (for Must-Avoid items)
  if (guide.resetNote) {
    const rCard = makeNode("section", "lm-card lm-reset-card");
    rCard.appendChild(makeNode("h2", "display-serif lm-section-title lm-reset-title", lmText(lang, "reset_title")));
    rCard.appendChild(makeNode("p", "lm-body-text", guide.resetNote));
    main.appendChild(rCard);
  }

  // Closing humility banner: And Allah Knows Best
  const closing = makeNode("section", "lm-closing-card");
  const cAr = makeNode("p", "calligraphy lm-closing-ar", lmText(lang, "closing_ar"));
  cAr.setAttribute("lang", "ar");
  cAr.setAttribute("dir", "rtl");
  closing.appendChild(cAr);
  closing.appendChild(makeNode("h2", "display-serif lm-closing-title", lmText(lang, "closing_title")));
  closing.appendChild(makeNode("p", "lm-closing-body", lmText(lang, "closing_body")));
  main.appendChild(closing);

  // Prominent bottom Back to Main App button
  const backBottom = makeNode("button", "lm-back-bottom");
  backBottom.type = "button";
  backBottom.id = "btn-lm-back-bottom";
  backBottom.append(makeNode("span", "", "←"), makeNode("span", "", lmText(lang, "return_today")));
  backBottom.addEventListener("click", onBack);
  main.appendChild(backBottom);

  container.appendChild(main);
}
