// Full localized checklist catalog for 9 Muslim-world languages: ar, ur, fa, bn, id, ms, tr, ps, uz
export const CHECKLIST_I18N_A = {
  bn: {
    pillars: {
      MIND: "মনন ও প্রশান্তি",
      INTEGRITY: "সততা ও উৎকর্ষ",
      FINANCE: "আর্থিক নীতি",
      SPEECH: "কথা ও সম্পর্ক",
      BALANCE: "ভারসাম্য ও স্বাস্থ্য"
    },
    energy: { LOW: "কম শক্তি", STEADY: "স্থির", ENERGIZED: "উদ্যমী" },
    prayers: {
      fajr: ["ফজর", "ভোর", "ইমেইল, খবর বা সোশ্যাল মিডিয়া খোলার আগে শান্তভাবে সকাল শুরু করুন।"],
      dhuhr: ["জোহর", "দুপুর", "কাজের মাঝে ১০ মিনিট নীরব বিরতি রেখে মন ও মনোযোগ ঠিক করুন।"],
      asr: ["আসর", "বিকেল", "দিনের ক্লান্তি ও বিভ্রান্তি বাড়ার সময় বিকেলের নামাজকে রক্ষা করুন।"],
      maghrib: ["মাগরিব", "সন্ধ্যা", "কাজের মোড থেকে পরিবার, বিশ্রাম ও কৃতজ্ঞতার সময়ে ফিরে আসুন।"],
      isha: ["এশা", "রাত", "দেরি রাতের স্ক্রলিংয়ের আগে সততা ও শান্তি নিয়ে দিনটি শেষ করুন।"]
    },
    tasks: {
      t1: ["ফোন আনলক করার আগে ৩টি শান্ত শ্বাস নিন", "ডিজিটাল কোলাহল শুরুর আগেই নীরবতা আপনার মনোযোগ স্থির করে।"],
      t2: ["নিজেকে দেওয়া একটি ছোট প্রতিশ্রুতি পূরণ করুন", "ছোট অঙ্গীকার রক্ষা করা আত্মবিশ্বাসকে নীরবে গড়ে তোলে।"],
      t3: ["অ্যাপ সরিয়ে রেখে একবারের অপ্রয়োজনীয় স্ক্রল এড়িয়ে যান", "ইচ্ছাশক্তির চেয়ে শান্তির পরিবেশ তৈরি করা বেশি কার্যকর।"],
      t4: ["জটিল মেসেজের জবাব দেওয়ার আগে ২ সেকেন্ড থামুন", "সামান্য বিরতি তাত্ক্ষণিক প্রতিক্রিয়াকে চিন্তাশীল জবাবে বদলে দেয়।"],
      t5: ["আজ রাতে কাজের স্ক্রিন বন্ধ করার একটি শান্ত সময় ঠিক করুন", "পর্যাপ্ত বিশ্রাম আগামীকালের স্বচ্ছতা ও ধৈর্য রক্ষা করে।"]
    },
    mustDos: {
      md_truth: ["সততা ও সত্যবাদিতার চর্চা করুন", "কাজে সঠিক তথ্য দিন, প্রয়োজনে এআই সহায়তার কথা জানান এবং বাড়িয়ে বলা এড়িয়ে চলুন।"],
      md_promises: ["প্রতিশ্রুতি, চুক্তি ও সময়সীমা রক্ষা করুন", "কাজ সময়মতো জমা দিন; দেরি হলে আগে জানিয়ে স্পষ্টভাবে নতুন সময় ঠিক করুন।"],
      md_fairness: ["ন্যায়বিচার ও ন্যায্যতার সাথে কাজ করুন", "সহকর্মীদের সঠিক স্বীকৃতি দিন, স্বচ্ছ মূল্য নির্ধারণ করুন এবং পক্ষপাতহীনভাবে বিচার করুন।"],
      md_gratitude: ["আল্লাহর স্মরণ ও কৃতজ্ঞতার জন্য বিরতি নিন", "স্ক্রিনমুক্ত দুটি শান্ত মুহূর্ত নিয়ে আল্লাহকে স্মরণ করুন ও কাউকে আন্তরিক ধন্যবাদ জানান।"],
      md_family: ["পিতা-মাতা ও পরিবারের প্রতি সম্মান ও যত্ন নিন", "পিতা-মাতা বা আত্মীয়দের সাথে ধৈর্য ধরে কথা বলুন, মনোযোগ দিয়ে শুনুন ও সহায়তা করুন।"],
      md_giving: ["প্রয়োজনীয় মানুষদের দান ও সহায়তা করুন", "প্রচারের জন্য নয়—নীরবে অর্থ, খাবার, দক্ষতা বা পরামর্শ দিয়ে কাউকে সহায়তা করুন।"],
      md_kind_speech: ["শান্ত ও সম্মানজনক ভাষা ব্যবহার করুন", "মেসেজ ও মিটিংয়ে ভদ্র থাকুন; মানুষকে ছোট না করে কেবল দুর্বল যুক্তির সমালোচনা করুন।"],
      md_clean_wealth: ["হালাল উপার্জন করুন ও অপচয় এড়িয়ে চলুন", "অতিরিক্ত খরচ ও কৃপণতার মাঝে ভারসাম্য রাখুন এবং খাবার অপচয় করবেন না।"],
      md_humility: ["বিনয়ের সাথে চলুন ও ছোটখাটো ত্রুটি ক্ষমা করুন", "অজুহাত না দিয়ে ভুল স্বীকার করুন এবং যানজট বা অনলাইন তর্কে শান্ত থাকুন।"],
      md_verify: ["জ্ঞান অর্জন করুন ও তথ্য যাচাই করুন", "আজ নতুন কিছু শিখুন এবং শেয়ার করার আগে সংবাদ বা ক্লিপের সত্যতা যাচাই করুন।"]
    },
    mustAvoids: {
      ma_ego: ["অহংকার, খ্যাতি বা অবস্থানের দাসত্ব", "আধুনিক উদাহরণ: লাইক বা প্রশংসার জন্য নীতি ছাড়া, কিংবা লোকদেখানো খরচ করা।", "২৪ ঘণ্টা ভ্যানিটি মেট্রিক্স বন্ধ রাখুন এবং কেউ দেখবে না এমন একটি ভালো কাজ করুন।"],
      ma_deception: ["মিথ্যা, প্রতারণা বা বিভ্রান্তিকর প্রচার", "আধুনিক উদাহরণ: ভুয়া রিপোর্ট তৈরি, ত্রুটি লুকানো বা যাচাইহীন তথ্য সত্য বলে চালানো।", "অস্বস্তিকর হলেও আজ একটি ভুল বক্তব্য সরাসরি সংশোধন করুন।"],
      ma_backbiting: ["গিবত, গুজব বা উপহাস করা", "আধুনিক উদাহরণ: গ্রুপ চ্যাটে সহকর্মীর সমালোচনা, গুজব ছড়ানো বা অনলাইনে উপহাস করা।", "গুজবের গ্রুপ মিউট করুন এবং কেবল তাই বলুন যা সামনে বলতে পারবেন।"],
      ma_usury: ["সুদ নেওয়া বা শোষণমূলক মুনাফা", "আধুনিক উদাহরণ: অসহায় ঋণগ্রহীতার ওপর অতিরিক্ত সুদ বা অন্যায় ঋণের শর্ত চাপানো।", "আপনার নিয়ন্ত্রিত ঋণ বা মূল্য নির্ধারণ ন্যায্য ও শোষণমুক্ত রাখুন।"],
      ma_cheating: ["প্রতারণা, ঠকানো বা পারিশ্রমিক আটকে রাখা", "আধুনিক উদাহরণ: খরচে বাড়তি হিসাব, পাইরেটেড সফটওয়্যার ব্যবহার বা কাজের টাকা না দেওয়া।", "পাওনা দ্রুত পরিশোধ করুন এবং নিজের হিসাব-নিকাশ সৎভাবে যাচাই করুন।"],
      ma_parents_neglect: ["পিতা-মাতার প্রতি রূঢ়তা বা সম্পর্ক ছিন্ন করা", "আধুনিক উদাহরণ: চাপে রাগ ঝাড়া, নীরব বর্জন বা বারবার খোঁজখবর এড়িয়ে যাওয়া।", "আজই একটি আন্তরিক ক্ষমা প্রার্থনা বা ৫ মিনিটের শান্ত খোঁজখবর পাঠান।"],
      ma_indecency: ["শালীনতা ও ডিজিটাল পবিত্রতার সীমা লঙ্ঘন", "আধুনিক উদাহরণ: গভীর রাতে অশালীন ব্রাউজিং, অনুপযুক্ত মেসেজ বা গোপন খারাপ অভ্যাস।", "আজ রাতে অ্যাপ লিমিট চালু করুন এবং ফোন শোবার ঘরের বাইরে চার্জে রাখুন।"],
      ma_intoxicants: ["মাদকদ্রব্য বা চেতনানাশক আসক্তি", "আধুনিক উদাহরণ: মদ, মাদক বা এমন অভ্যাস যা বিচারবুদ্ধি নষ্ট করে ও দায়িত্ব ভুলায়।", "ট্রিগার সরিয়ে ফেলুন এবং চাপের সময় হাঁটা, পানি ও নামাজের আশ্রয় নিন।"],
      ma_aggression: ["ক্রোধ, বুলিং বা অন্যের ক্ষতি করা", "আধুনিক উদাহরণ: রাগের মাথায় মেসেজ, দুর্বলের প্রতি ধমক বা রোড রেজ।", "রাগের জবাব আগে নোটে লিখুন এবং পাঠানোর আগে ১৫ মিনিট অপেক্ষা করুন।"],
      ma_waste_envy: ["অপচয়, লোভ, মজুতদারি বা হিংসা", "আধুনিক উদাহরণ: খাবার ফেলা, দেখানোর জন্য কেনাকাটা বা অন্যের জীবনের সাথে তুলনা করা।", "তুলনা বাড়ানো ৩টি অ্যাকাউন্ট আনফলো করুন এবং যা আছে তা থেকে দান করুন।"],
      ma_rumors: ["যাচাইহীন গুজব ছড়ানো বা মিথ্যা দোষারোপ", "আধুনিক উদাহরণ: না যাচাই করে ভাইরাল ভিডিও ফরওয়ার্ড করা বা ভুল অভিযোগ তোলা।", "ফরওয়ার্ড করার আগে দুটি নির্ভরযোগ্য সূত্র থেকে যাচাই করুন, নয়তো নীরব থাকুন।"],
      ma_corruption: ["ঘুষ, স্বজনপ্রীতি বা আমানত ভঙ্গ", "আধুনিক উদাহরণ: অবৈধ কমিশন নেওয়া, অন্যায় নিয়োগ বা গোপনীয় তথ্য ফাঁস করা।", "ব্যক্তিগত কথোপকথন গোপন রাখুন এবং স্বার্থের সংঘাত হলে সরে দাঁড়ান।"]
    },
    ui: {
      reset_step: "সংশোধন পদক্ষেপ:",
      locked: "লক করা",
      unlocks_at: "মাস্টার জার্নিতে খুলবে:",
      done_left: "সম্পন্ন • বাকি",
      reset_sub: "হিসাবরক্ষার ধাক্কা প্রযোজ্য। নিচের ট্রিগারগুলো বন্ধ করতে মনোযোগ দিন।",
      preparing: "আপনার দৈনিক কুরআনিক চেকলিস্ট তৈরি হচ্ছে...",
      syncing_note: "আপনার অ্যাকাউন্টের চেকলিস্ট সিঙ্ক হচ্ছে — এখনই টিক দিতে পারেন।"
    }
  },
  ar: {
    pillars: {
      MIND: "الذهن والتفكر",
      INTEGRITY: "الأمانة والإتقان",
      FINANCE: "أخلاقيات المال",
      SPEECH: "القول والعلاقات",
      BALANCE: "التوازن والصحة"
    },
    energy: { LOW: "طاقة منخفضة", STEADY: "مستقرة", ENERGIZED: "نشيطة" },
    prayers: {
      fajr: ["الفجر", "قبل الشروق", "ابدأ صباحك بهدوء قبل فتح البريد أو الأخبار أو مواقع التواصل."],
      dhuhr: ["الظهر", "منتصف النهار", "خصص 10 دقائق هادئة لإعادة ضبط تركيزك في منتصف العمل."],
      asr: ["العصر", "بعد الظهر", "احمِ وقفتك في آخر النهار حين يزداد التعب والتشتت."],
      maghrib: ["المغرب", "الغروب", "انتقل بهدوء من وضع العمل إلى العائلة والراحة والامتنان."],
      isha: ["العشاء", "الليل", "اختم يومك بصدق وطمأنينة قبل التصفح الليلي المتأخر."]
    },
    tasks: {
      t1: ["خذ 3 أنفاس هادئة قبل فتح هاتفك", "السكون الواعي يعيد تركيزك قبل بدء الضجيج الرقمي."],
      t2: ["أنجز وعداً صغيراً قطعته على نفسك", "الوفاء بالوعود الصغيرة يعيد بناء الثقة بالنفس."],
      t3: ["تجنب التصفح العشوائي بإغلاق التطبيق", "تقليل المشتتات أجدى من الاعتماد على الإرادة فقط."],
      t4: ["تمهّل ثانيتين قبل الرد على رسالة متوترة", "مساحة قصيرة تحوّل ردة الفعل إلى إجابة حكيمة."],
      t5: ["حدد وقتاً هادئاً لإغلاق شاشات العمل الليلة", "الراحة تحمي وضوح الغد وصبرك العاطفي."]
    },
    mustDos: {
      md_truth: ["ممارسة الصدق والأمانة", "شارك أرقاماً دقيقة في العمل وتجنب المبالغة في التقارير والسيرة الذاتية."],
      md_promises: ["الوفاء بالوعود والعقود والمواعيد", "سلّم التزاماتك في وقتها؛ وعند التأخير أبلغ مبكراً بوضوح."],
      md_fairness: ["العمل بالعدل والإنصاف", "انسب الفضل لزملائك وسعّر بشفافية واحكم بالحقائق لا بالتحيّز."],
      md_gratitude: ["وقفة للذكر والامتنان", "خذ لحظتين بلا شاشة لذكر الله وشكر من ساعدك بصدق."],
      md_family: ["برّ الوالدين ورعاية العائلة", "تواصل بصبر مع والديك وأقاربك واستمع دون مقاطعة."],
      md_giving: ["العطاء ودعم المحتاجين", "خصص مالاً أو طعاماً أو مهارة لمساعدة محتاج بهدوء ودون استعراض."],
      md_kind_speech: ["استخدام القول الطيب والهادئ", "حافظ على اللطف في الرسائل والاجتماعات وناقش الأفكار باحترام."],
      md_clean_wealth: ["الكسب الطيب وتجنب الإسراف", "أنفق باعتدال وتجنب هدر الطعام واكسب من قيمة واضحة وحلال."],
      md_humility: ["التواضع والتسامح", "اعترف بالخطأ دون أعذار دفاعية وتماسك عند الزحام والخلافات."],
      md_verify: ["طلب العلم والتحقق من الأخبار", "تعلّم شيئاً نافعاً وتحقق من العناوين والمقاطع قبل نشرها."]
    },
    mustAvoids: {
      ma_ego: ["اتباع الهوى والكبر وحب الظهور", "مثال معاصر: التنازل عن القيم لأجل الإعجابات أو التفاخر بالمشتريات.", "أغلق مؤشرات الإعجاب 24 ساعة واعمل خيراً لا يراه أحد."],
      ma_deception: ["الكذب والغش والتضليل", "مثال معاصر: تزوير الأرقام أو إخفاء العيوب أو نشر معلومات غير موثقة.", "صحح اليوم عبارة غير دقيقة مباشرة رغم صعوبتها."],
      ma_backbiting: ["الغيبة والنميمة والسخرية", "مثال معاصر: انتقاد زميل في محادثات جانبية أو تداول شائعات المجموعات.", "غادر أو اكتم مجموعة الغيبة وتحدث بما تقوله أمام الشخص."],
      ma_usury: ["الربا أو الربح الاستغلالي", "مثال معاصر: فرض فوائد مجحفة أو استغلال ديون المضطرين.", "راجع شروط الإقراض والتسعير لديك لتبقى عادلة."],
      ma_cheating: ["الغش أو أكل الحقوق أو منع الأجر", "مثال معاصر: تضخيم النفقات أو قرصنة البرامج أو تأخير أجر العامل.", "سدّد المستحقات فوراً وراجع سجلات وقتك بصدق."],
      ma_parents_neglect: ["العقوق أو قطيعة الرحم", "مثال معاصر: الانفعال على الوالدين أو الصمت العقابي وإهمال التواصل.", "أرسل اعتذاراً صادقاً أو اطمئن بخمس دقائق هادئة."],
      ma_indecency: ["تجاوز حدود الحياء والنقاء الرقمي", "مثال معاصر: التصفح غير اللائق ليلاً أو المحادثات المخالفة للقيم.", "فعّل حدود التطبيقات واشحن هاتفك خارج غرفة النوم."],
      ma_intoxicants: ["المسكرات وما يذهب العقل", "مثال معاصر: الكحول والمخدرات أو التخدير الهروبي عن المسؤوليات.", "أزل المحفزات واستبدل التوتر بالمشي والماء والصلاة."],
      ma_aggression: ["الغضب والتنمر وإيذاء الآخرين", "مثال معاصر: رسائل غاضبة أو تخويف من هم أصغر أو غضب الطريق.", "اكتب ردك في الملاحظات وانتظر 15 دقيقة قبل الإرسال."],
      ma_waste_envy: ["الإسراف والطمع والحسد", "مثال معاصر: رمي الطعام الصالح أو الشراء بدافع المقارنة.", "ألغِ متابعة 3 حسابات تثير المقارنة وتصدق بما لديك."],
      ma_rumors: ["نشر الشائعات أو الاتهام الباطل", "مثال معاصر: إعادة إرسال مقاطع مثيرة للغضب دون تحقق.", "تحقق من مصدرين موثوقين أو التزم الصمت."],
      ma_corruption: ["الرشوة والمحسوبية وخيانة الأمانة", "مثال معاصر: قبول عمولات غير مشروعة أو تسريب بيانات العمل.", "صُن الخصوصية وتنحّ عن أي تضارب مصالح."]
    },
    ui: {
      reset_step: "خطوة التعديل:",
      locked: "مغلق",
      unlocks_at: "يُفتح عند:",
      done_left: "مكتمل • متبقٍ",
      reset_sub: "تم تفعيل التراجع. ركّز على إيقاف المثيرات أدناه.",
      preparing: "جارٍ تجهيز قائمة المحاسبة اليومية...",
      syncing_note: "جارٍ مزامنة حسابك — يمكنك البدء بالتسجيل الآن."
    }
  },
  ur: {
    pillars: { MIND: "ذہن اور غور", INTEGRITY: "دیانت اور معیار", FINANCE: "مالی اخلاقیات", SPEECH: "گفتگو اور تعلقات", BALANCE: "توازن اور صحت" },
    energy: { LOW: "کم توانائی", STEADY: "مستقل", ENERGIZED: "پرجوش" },
    prayers: {
      fajr: ["فجر", "سحر", "ای میل یا سوشل میڈیا کھولنے سے پہلے سکون کے ساتھ دن کا آغاز کریں۔"],
      dhuhr: ["ظہر", "دوپہر", "کام کے بیچ 10 منٹ نکال کر توجہ کو تازہ کریں۔"],
      asr: ["عصر", "سہ پہر", "تھکن اور خلفشار کے وقت عصر کی نماز کی حفاظت کریں۔"],
      maghrib: ["مغرب", "غروب", "کام کے ماحول سے خاندان، آرام اور شکر کی طرف لوٹیں۔"],
      isha: ["عشا", "رات", "دیر رات اسکرولنگ سے پہلے سچائی اور سکون کے ساتھ دن مکمل کریں۔"]
    },
    tasks: {
      t1: ["فون کھولنے سے پہلے 3 پرسکون سانسیں لیں", "ڈیجیٹل شور سے پہلے خاموشی ذہن کو ٹھہراتی ہے۔"],
      t2: ["خود سے کیا ہوا ایک چھوٹا وعدہ پورا کریں", "چھوٹے عہد نبھانے سے خود اعتمادی بڑھتی ہے۔"],
      t3: ["ایپ بند کر کے غیر ضروری اسکرولنگ چھوڑیں", "ماحول بدلنا صرف ارادے پر انحصار سے بہتر ہے۔"],
      t4: ["نازک پیغام کے جواب سے پہلے 2 سیکنڈ رکیں", "مختصر وقفہ غصے کو سمجھدار جواب میں بدل دیتا ہے۔"],
      t5: ["آج رات کام کی اسکرین بند کرنے کا وقت مقرر کریں", "آرام کل کے صبر اور وضاحت کی حفاظت کرتا ہے۔"]
    },
    mustDos: {
      md_truth: ["سچائی اور دیانت داری اختیار کریں", "کام پر درست اعداد و شمار بتائیں اور مبالغہ آرائی سے بچیں۔"],
      md_promises: ["وعدے، معاہدے اور وقت کی پابندی کریں", "ذمہ داریاں وقت پر پوری کریں اور تاخیر کی پہلے اطلاع دیں۔"],
      md_fairness: ["انصاف اور برابری سے کام کریں", "ساتھیوں کو پورا کریڈٹ دیں اور غیر جانبداری سے فیصلہ کریں۔"],
      md_gratitude: ["ذکر اور شکر کے لیے وقفہ لیں", "اسکرین سے دور دو پرسکون لمحوں میں اللہ کو یاد کریں۔"],
      md_family: ["والدین اور خاندان کی عزت اور دیکھ بھال کریں", "والدین سے صبر کے ساتھ بات کریں اور ان کی مدد کریں۔"],
      md_giving: ["ضرورت مندوں کو دیں اور مدد کریں", "دکھاوے کے بغیر خاموشی سے رقم، کھانا یا ہنر بانٹیں۔"],
      md_kind_speech: ["نرم اور باوقار لہجہ اختیار کریں", "پیغامات اور میٹنگز میں شائستگی برقرار رکھیں۔"],
      md_clean_wealth: ["حلال کمائیں اور اسراف سے بچیں", "اعتدال سے خرچ کریں اور کھانا ضائع نہ کریں۔"],
      md_humility: ["عاجزی رکھیں اور معاف کریں", "بغیر بہانے کے غلطی مان لیں اور تنازعے میں پُرسکون رہیں۔"],
      md_verify: ["علم حاصل کریں اور حقائق کی تصدیق کریں", "کچھ مفید سیکھیں اور خبر شیئر کرنے سے پہلے تحقیق کریں۔"]
    },
    mustAvoids: {
      ma_ego: ["انا، شہرت یا تکبر کی پیروی", "مثال: لائکس کے لیے اصول چھوڑنا یا دکھاوے کے لیے خرچ کرنا۔", "24 گھنٹے وینٹی میٹرکس بند رکھیں اور کوئی مخفی نیکی کریں۔"],
      ma_deception: ["جھوٹ، دھوکہ یا گمراہ کن بات", "مثال: غلط رپورٹس بنانا یا نقائص چھپانا۔", "آج ایک غلط بات کو سیدھا درست کر لیں۔"],
      ma_backbiting: ["غیبت، چغلی یا مذاق اڑانا", "مثال: گروپ چیٹس میں افواہیں یا کسی کا تمسخر۔", "غیبت والا گروپ میوٹ کر دیں۔"],
      ma_usury: ["سود لینا یا استحصالی منافع", "مثال: مجبور لوگوں سے ناجائز سود یا استحصال کرنا۔", "اپنے قرض یا قیمت کے اصول منصفانہ رکھیں۔"],
      ma_cheating: ["بددیانتی، چوری یا حق مارنا", "مثال: پائریٹڈ سافٹ ویئر یا مزدور کی اجرت روکنا۔", "واجب الادا رقم فوراً ادا کریں۔"],
      ma_parents_neglect: ["والدین سے بدتمیزی یا قطع تعلقی", "مثال: تناؤ میں جھنجھلانا یا رابطہ منقطع کرنا۔", "آج سچی معذرت یا 5 منٹ کی محبت بھری کال کریں۔"],
      ma_indecency: ["حیا اور ڈیجیٹل پاکیزگی کی حد توڑنا", "مثال: دیر رات نامناسب براؤزنگ یا چیٹس۔", "رات کو فون بیڈروم سے باہر چارج کریں۔"],
      ma_intoxicants: ["نشہ آور اشیا یا مدہوشی", "مثال: شراب یا منشیات جو عقل اور ذمہ داری متاثر کریں۔", "ذہنی دباؤ میں چہل قدمی، پانی اور نماز کا سہارا لیں۔"],
      ma_aggression: ["غصہ، دھمکی یا اذیت دینا", "مثال: غصے بھرے میسجز یا روڈ ریج۔", "جواب بھیجنے سے پہلے 15 منٹ انتظار کریں۔"],
      ma_waste_envy: ["فضول خرچی، لالچ یا حسد", "مثال: کھانا پھینکنا یا دوسروں سے موازنہ کرنا۔", "3 موازنہ والے اکاؤنٹس ان فالو کریں۔"],
      ma_rumors: ["بے تصدیق افواہیں یا جھوٹا الزام", "مثال: تحقیق کے بغیر وائرل ویڈیو فارورڈ کرنا۔", "دو ذرائع سے تصدیق کریں ورنہ خاموش رہیں۔"],
      ma_corruption: ["رشوت، اقربا پروری یا خیانت", "مثال: ناجائز کمیشن یا خفیہ معلومات لیک کرنا۔", "ذاتی گفتگو کو محفوظ رکھیں۔"]
    },
    ui: { reset_step: "اصلاحی قدم:", locked: "بند", unlocks_at: "کھلنے کا ہدف:", done_left: "مکمل • باقی", reset_sub: "آج احتساب کا اثر لگا ہے۔ نیچے کی وجوہات روکنے پر توجہ دیں۔", preparing: "روزانہ قرآنی فہرست تیار ہو رہی ہے...", syncing_note: "اکاؤنٹ ہم آہنگ ہو رہا ہے — ابھی ٹِک کر سکتے ہیں۔" }
  },
  fa: {
    pillars: { MIND: "ذهن و تأمل", INTEGRITY: "صداقت و اتقان", FINANCE: "اخلاق مالی", SPEECH: "سخن و روابط", BALANCE: "تعادل و سلامت" },
    energy: { LOW: "کم‌انرژی", STEADY: "متعادل", ENERGIZED: "پرانرژی" },
    prayers: {
      fajr: ["صبح", "سحر", "پیش از باز کردن ایمیل و شبکه‌های اجتماعی، روز را با آرامش آغاز کنید."],
      dhuhr: ["ظهر", "میانه روز", "۱۰ دقیقه آرامش برای بازیابی تمرکز در میانه کار."],
      asr: ["عصر", "بعدازظهر", "در اوج خستگی عصر از این لنگر آرام محافظت کنید."],
      maghrib: ["مغرب", "غروب", "از فضای کار به خانواده، استراحت و سپاس‌گزاری برگردید."],
      isha: ["عشا", "شب", "پیش از پیمایش شبانه، روز را با صداقت و آرامش ببندید."]
    },
    tasks: {
      t1: ["پیش از باز کردن گوشی ۳ نفس آرام بکشید", "سکون آگاهانه ذهن را پیش از هیاهوی دیجیتال آماده می‌کند."],
      t2: ["یک وعده کوچک به خودتان را عملی کنید", "وفای به تعهدهای کوچک اعتمادبه‌نفس می‌سازد."],
      t3: ["با بستن برنامه یک اسکرول بی‌هدف را حذف کنید", "کاهش حواس‌پرتی مؤثرتر از تکیه صرف بر اراده است."],
      t4: ["پیش از پاسخ به پیام تنش‌زا ۲ ثانیه مکث کنید", "مکث کوتاه واکنش را به پاسخ سنجیده تبدیل می‌کند."],
      t5: ["برای خاموش کردن صفحه‌نمایش کاری زمان تعیین کنید", "استراحت از شفافیت و صبر فردا محافظت می‌کند."]
    },
    mustDos: {
      md_truth: ["تمرین صداقت و راست‌گویی", "آمار دقیق ارائه دهید و از بزرگ‌نمایی بپرهیزید."],
      md_promises: ["وفای به پیمان، قرارداد و زمان‌بندی", "تعهدات را به‌موقع انجام دهید و تأخیر را زودتر اطلاع دهید."],
      md_fairness: ["رعایت عدالت و انصاف", "زحمت دیگران را به‌درستی به نام خودشان ثبت کنید."],
      md_gratitude: ["توقف برای یاد خدا و سپاس‌گزاری", "دو لحظه بدون صفحه‌نمایش برای یاد خدا و قدردانی بگذارید."],
      md_family: ["احترام و مراقبت از والدین و خانواده", "با صبر با والدین صحبت کنید و گوش شنوا داشته باشید."],
      md_giving: ["بخشش و حمایت از نیازمندان", "بی‌سروصدا به دیگران کمک مالی یا تخصصی برسانید."],
      md_kind_speech: ["سخن آرام و محترمانه", "در پیام‌ها و جلسات ادب و احترام را حفظ کنید."],
      md_clean_wealth: ["کسب حلال و پرهیز از اسراف", "متعادل خرج کنید و غذا را هدر ندهید."],
      md_humility: ["فروتنی و گذشت", "اشتباه را بی بهانه بپذیرید و در تنش آرام بمانید."],
      md_verify: ["دانش‌آموزی و راستی‌آزمایی خبرها", "پیش از بازنشر اخبار از صحت آن‌ها مطمئن شوید."]
    },
    mustAvoids: {
      ma_ego: ["غرور، خودنمایی و جاه‌طلبی", "مثال: زیر پا گذاشتن ارزش‌ها برای لایک یا فخرفروشی.", "۲۴ ساعت آمارها را خاموش کنید و یک کار خیر پنهانی انجام دهید."],
      ma_deception: ["دروغ، تقلب یا فریبکاری", "مثال: دستکاری گزارش یا پنهان کردن عیب.", "امروز یک گفته نادرست را صادقانه اصلاح کنید."],
      ma_backbiting: ["غیبت، شایعه‌پراکنی و تمسخر", "مثال: بدگویی در گروه‌ها یا مسخره کردن آنلاین.", "گروه غیبت را بی‌صدا یا ترک کنید."],
      ma_usury: ["ربا یا سود استثمارگرانه", "مثال: بهره‌های ناعادلانه از افراد نیازمند.", "شرایط مالی خود را منصفانه بازبینی کنید."],
      ma_cheating: ["تقلب، کم‌فروشی یا خوردن حق دیگران", "مثال: استفاده غیرمجاز از نرم‌افزار یا تأخیر دستمزد.", "حقوق دیگران را به‌موقع پرداخت کنید."],
      ma_parents_neglect: ["تندی با والدین یا قطع ارتباط", "مثال: بی‌حوصلگی یا قهر طولانی.", "یک عذرخواهی صادقانه یا تماس ۵ دقیقه‌ای بگیرید."],
      ma_indecency: ["عبور از حیا و پاکی دیجیتال", "مثال: مرور محتوای نامناسب در شب.", "گوشی را بیرون اتاق خواب شارژ کنید."],
      ma_intoxicants: ["مواد مسکر و مخدر", "مثال: الکل یا موادی که قضاوت را مختل می‌کنند.", "استرس را با پیاده‌روی، آب و نماز مدیریت کنید."],
      ma_aggression: ["خشم، آزار یا تهدید دیگران", "مثال: پیام‌های خشمگینانه یا خشم جاده‌ای.", "پیش از ارسال پاسخ تند ۱۵ دقیقه صبر کنید."],
      ma_waste_envy: ["اسراف، حرص و حسادت", "مثال: دور ریختن غذا یا مقایسه مدام با دیگران.", "۳ حساب مقایسه‌ساز را لغو دنبال کنید."],
      ma_rumors: ["پخش شایعه یا تهمت بی‌اساس", "مثال: بازنشر کلیپ‌های تأییدنشده.", "از دو منبع معتبر بررسی کنید یا سکوت نمایید."],
      ma_corruption: ["رشوه، پارتی‌بازی و خیانت در امانت", "مثال: افشای اسکرین‌شات یا اطلاعات کاری.", "حریم خصوصی دیگران را حفظ کنید."]
    },
    ui: { reset_step: "گام اصلاحی:", locked: "قفل", unlocks_at: "بازگشایی در:", done_left: "انجام شده • باقی", reset_sub: "بازنگری فعال شد. روی کنترل محرک‌های زیر تمرکز کنید.", preparing: "در حال آماده‌سازی فهرست روزانه...", syncing_note: "در حال همگام‌سازی حساب..." }
  },
  id: {
    pillars: { MIND: "Pikiran & Refleksi", INTEGRITY: "Integritas", FINANCE: "Etika Keuangan", SPEECH: "Tutur & Relasi", BALANCE: "Keseimbangan" },
    energy: { LOW: "Rendah", STEADY: "Stabil", ENERGIZED: "Berenergi" },
    prayers: {
      fajr: ["Subuh", "Fajar", "Mulai pagi dengan tenang sebelum membuka email atau media sosial."],
      dhuhr: ["Dzuhur", "Tengah hari", "Luangkan 10 menit tenang untuk menyegarkan fokus kerja."],
      asr: ["Ashar", "Sore", "Jaga jangkar sore saat lelah dan distraksi meningkat."],
      maghrib: ["Maghrib", "Senja", "Beralih dari mode kerja ke keluarga, istirahat, dan syukur."],
      isha: ["Isya", "Malam", "Tutup hari dengan jujur dan tenang sebelum layar larut malam."]
    },
    tasks: {
      t1: ["Ambil 3 napas tenang sebelum membuka ponsel", "Hening sejenak menata ulang fokus sebelum bising digital."],
      t2: ["Tepati satu janji kecil pada diri sendiri", "Komitmen kecil yang ditepati membangun kepercayaan diri."],
      t3: ["Lewati satu scroll impulsif dengan menutup aplikasi", "Mengurangi distraksi lebih kuat daripada mengandalkan tekad."],
      t4: ["Tunda 2 detik sebelum membalas pesan sulit", "Jeda singkat mengubah reaksi menjadi respons bijak."],
      t5: ["Tetapkan batas waktu berhenti layar kerja malam ini", "Istirahat menjaga kejernihan dan kesabaran besok."]
    },
    mustDos: {
      md_truth: ["Praktikkan kejujuran & kebenaran", "Sampaikan data akurat di tempat kerja dan hindari melebih-lebihkan."],
      md_promises: ["Tepati janji, kontrak & tenggat", "Selesaikan tepat waktu atau kabari lebih awal jika terlambat."],
      md_fairness: ["Bertindak adil & objektif", "Beri kredit pada rekan tim dan putuskan berdasarkan fakta."],
      md_gratitude: ["Berhenti sejenak untuk dzikir & syukur", "Ambil dua momen bebas layar untuk bersyukur dan berterima kasih."],
      md_family: ["Hormati & rawat orang tua serta keluarga", "Sapa orang tua dengan sabar dan dengarkan tanpa memotong."],
      md_giving: ["Bersedekah & bantu yang membutuhkan", "Sisihkan uang, makanan, atau keahlian secara diam-diam."],
      md_kind_speech: ["Gunakan ucapan tenang & santun", "Jaga kesopanan di pesan maupun rapat; kritik ide tanpa merendahkan."],
      md_clean_wealth: ["Cari rezeki halal & hindari mubazir", "Belanja seimbang dan habiskan makanan tanpa membuangnya."],
      md_humility: ["Rendah hati & mudah memaafkan", "Akui kesalahan tanpa alasan defensif dan tetap tenang."],
      md_verify: ["Tuntut ilmu & verifikasi fakta", "Pelajari hal berguna dan cek berita sebelum meneruskannya."]
    },
    mustAvoids: {
      ma_ego: ["Pemujaan ego, gengsi & status", "Contoh: mengorbankan nilai demi likes atau pamer.", "Matikan metrik validasi 24 jam dan lakukan satu kebaikan rahasia."],
      ma_deception: ["Bohong, penipuan atau manipulasi", "Contoh: memalsukan laporan atau menyembunyikan cacat produk.", "Perbaiki satu pernyataan yang kurang akurat hari ini."],
      ma_backbiting: ["Ghibah, gosip atau mengejek", "Contoh: membicarakan rekan kerja di DM atau grup chat.", "Tinggalkan atau bisukan obrolan gosip."],
      ma_usury: ["Riba atau keuntungan eksploitatif", "Contoh: bunga mencekik bagi peminjam yang terdesak.", "Pastikan syarat harga atau pinjaman yang Anda atur tetap adil."],
      ma_cheating: ["Curang, pembajakan atau menahan upah", "Contoh: membajak software atau menunda bayaran pekerja.", "Bayar kewajiban tepat waktu dan audit kejujuran."],
      ma_parents_neglect: ["Kasar pada orang tua atau memutus silaturahmi", "Contoh: membentak saat stres atau mengabaikan kabar.", "Kirim permintaan maaf tulus atau sapa 5 menit hari ini."],
      ma_indecency: ["Melanggar batas kesopanan & kemurnian digital", "Contoh: browsing tidak pantas larut malam.", "Aktifkan batas aplikasi dan cas ponsel di luar kamar."],
      ma_intoxicants: ["Zat memabukkan & penyalahgunaan", "Contoh: alkohol atau pelarian yang mengaburkan pikiran.", "Alihkan stres dengan jalan kaki, air, dan salat."],
      ma_aggression: ["Marah, perundungan atau menyakiti", "Contoh: pesan bernada marah atau emosi di jalan.", "Tunggu 15 menit sebelum mengirim balasan panas."],
      ma_waste_envy: ["Pemborosan, serakah atau iri hati", "Contoh: membuang makanan layak atau belanja karena gengsi.", "Unfollow 3 akun pemicu perbandingan."],
      ma_rumors: ["Menyebar rumor tanpa bukti", "Contoh: meneruskan klip viral tanpa cek kebenaran.", "Cek dari dua sumber primer atau diamlah."],
      ma_corruption: ["Suap, nepotisme atau mengkhianati amanah", "Contoh: membocorkan data kerja atau tangkapan layar pribadi.", "Jaga kerahasiaan percakapan pribadi."]
    },
    ui: { reset_step: "Langkah reset:", locked: "Terkunci", unlocks_at: "Terbuka di:", done_left: "selesai • tersisa", reset_sub: "Setback diterapkan. Fokus menghentikan pemicu di bawah.", preparing: "Menyiapkan daftar harian Anda...", syncing_note: "Menyinkronkan akun — Anda bisa langsung mencentang." }
  },
  ms: {
    pillars: { MIND: "Minda & Refleksi", INTEGRITY: "Integriti", FINANCE: "Etika Kewangan", SPEECH: "Pertuturan", BALANCE: "Keseimbangan" },
    energy: { LOW: "Rendah", STEADY: "Stabil", ENERGIZED: "Bertenaga" },
    prayers: {
      fajr: ["Subuh", "Fajar", "Mulakan pagi dengan tenang sebelum membuka e-mel atau media sosial."],
      dhuhr: ["Zohor", "Tengah hari", "Luangkan 10 minit tenang untuk menyegarkan fokus kerja."],
      asr: ["Asar", "Petang", "Pelihara solat petang ketika letih dan gangguan memuncak."],
      maghrib: ["Maghrib", "Senja", "Beralih dari mod kerja kepada keluarga, rehat dan syukur."],
      isha: ["Isyak", "Malam", "Tutup hari dengan jujur dan damai sebelum skrin lewat malam."]
    },
    tasks: {
      t1: ["Tarik 3 nafas tenang sebelum buka telefon", "Ketenangan awal menapis bising digital."],
      t2: ["Tunai satu janji kecil kepada diri sendiri", "Komitmen kecil membina kepercayaan diri."],
      t3: ["Elak satu tatalan impulsif dengan tutup aplikasi", "Mengurangkan gangguan lebih baik daripada paksaan."],
      t4: ["Berhenti 2 saat sebelum balas mesej sukar", "Jeda singkat mengubah reaksi kepada jawapan matang."],
      t5: ["Tetapkan masa tamat skrin kerja malam ini", "Rehat menjaga kejelasan dan kesabaran esok."]
    },
    mustDos: {
      md_truth: ["Amalkan kejujuran & kebenaran", "Kongsi fakta tepat di tempat kerja tanpa tokok tambah."],
      md_promises: ["Tepati janji, kontrak & tarikh akhir", "Sampaikan komitmen tepat masa atau maklumkan lebih awal."],
      md_fairness: ["Bertindak adil & saksama", "Hargai sumbangan rakan dan buat keputusan berdasarkan fakta."],
      md_gratitude: ["Berhenti seketika untuk zikir & syukur", "Ambil dua detik bebas skrin untuk mengingati Tuhan dan berterima kasih."],
      md_family: ["Hormati & santuni ibu bapa serta keluarga", "Hubungi ibu bapa dengan sabar dan dengar dengan baik."],
      md_giving: ["Bersedekah & bantu yang memerlukan", "Berikan bantuan wang, makanan atau kemahiran secara senyap."],
      md_kind_speech: ["Gunakan kata-kata tenang & sopan", "Jaga adab dalam mesej dan mesyuarat."],
      md_clean_wealth: ["Rezeki bersih & elak pembaziran", "Berbelanja sederhana dan jangan membazir makanan."],
      md_humility: ["Rendah diri & memaafkan", "Akui kesilapan tanpa alasan defensif."],
      md_verify: ["Tuntut ilmu & semak fakta", "Semak kesahihan berita sebelum berkongsi."]
    },
    mustAvoids: {
      ma_ego: ["Pemujaan ego, status atau menunjuk-nunjuk", "Contoh: gadaikan nilai demi perhatian.", "Matikan metrik validasi 24 jam."],
      ma_deception: ["Menipu, penipuan atau putar belit", "Contoh: laporan palsu atau sembunyikan kecacatan.", "Betulkan satu kenyataan tidak tepat hari ini."],
      ma_backbiting: ["Mengumpat, gosip atau mengejek", "Contoh: menyebarkan khabar angin di kumpulan sembang.", "Senyapkan kumpulan gosip."],
      ma_usury: ["Riba atau keuntungan menindas", "Contoh: faedah melampau ke atas peminjam terdesak.", "Pastikan syarat harga dan pinjaman adil."],
      ma_cheating: ["Menipu, cetak rompak atau tahan upah", "Contoh: menahan bayaran pekerja.", "Jelaskan bayaran tertunggak dengan segera."],
      ma_parents_neglect: ["Kasar kepada ibu bapa atau putus silaturahim", "Contoh: meninggikan suara ketika tertekan.", "Hantar mesej maaf atau panggilan 5 minit hari ini."],
      ma_indecency: ["Melanggar batas kesopanan digital", "Contoh: pelayaran tidak sopan lewat malam.", "Cas telefon di luar bilik tidur."],
      ma_intoxicants: ["Bahan memabukkan & penyalahgunaan", "Contoh: alkohol atau ketagihan melalaikan.", "Gantikan tekanan dengan berjalan, air dan solat."],
      ma_aggression: ["Marah, buli atau menyakiti orang lain", "Contoh: menghantar mesej dalam kemarahan.", "Tunggu 15 minit sebelum membalas."],
      ma_waste_envy: ["Membazir, tamak atau dengki", "Contoh: buang makanan atau beli kerana iri hati.", "Berhenti mengikuti 3 akaun perbandingan."],
      ma_rumors: ["Menyebar khabar angin tanpa bukti", "Contoh: berkongsi klip tular tanpa semakan.", "Semak dua sumber atau diam."],
      ma_corruption: ["Rasuah, kronisme atau pecah amanah", "Contoh: membocorkan maklumat sulit kerja.", "Lindungi rahsia dan elak konflik kepentingan."]
    },
    ui: { reset_step: "Langkah reset:", locked: "Terkunci", unlocks_at: "Dibuka pada:", done_left: "selesai • baki", reset_sub: "Fokus menghentikan pencetus di bawah.", preparing: "Menyediakan senarai harian...", syncing_note: "Menyelaraskan akaun anda..." }
  },
  tr: {
    pillars: { MIND: "Zihin & Tefekkür", INTEGRITY: "Dürüstlük", FINANCE: "Finansal Ahlak", SPEECH: "Söz & İlişkiler", BALANCE: "Denge & Sağlık" },
    energy: { LOW: "Düşük", STEADY: "Dengeli", ENERGIZED: "Enerjik" },
    prayers: {
      fajr: ["Sabah", "Fecir", "E-posta ve sosyal medyadan önce güne sükunetle başlayın."],
      dhuhr: ["Öğle", "Gün ortası", "İş arasında odaklanmayı yenilemek için 10 dakika ayırın."],
      asr: ["İkindi", "Öğleden sonra", "Yorgunluk ve dikkatin dağıldığı anlarda bu durağı koruyun."],
      maghrib: ["Akşam", "Gün batımı", "İş modundan aile, dinlenme ve şükür moduna geçin."],
      isha: ["Yatsı", "Gece", "Gece ekranlara dalmadan önce günü dürüstlük ve huzurla kapatın."]
    },
    tasks: {
      t1: ["Telefonu açmadan önce 3 sakin nefes al", "Dijital gürültü öncesi sessizlik zihni toplar."],
      t2: ["Kendine verdiğin küçük bir sözü tut", "Küçük sözler özgüveni sessizce güçlendirir."],
      t3: ["Uygulamayı kapatıp bir amaçsız kaydırmayı atla", "Ortamı düzenlemek iradeyi zorlamaktan iyidir."],
      t4: ["Zor bir mesaja yanıt vermeden önce 2 saniye dur", "Kısa bir ara tepkiyi olgun yanıta çevirir."],
      t5: ["Bu gece iş ekranlarını kapatma saati belirle", "Dinlenme yarının berraklığını ve sabrını korur."]
    },
    mustDos: {
      md_truth: ["Dürüstlük ve doğruluk uygula", "İş yerinde doğru veriler paylaş, abartıdan kaçın."],
      md_promises: ["Söz, anlaşma ve teslim tarihlerine uy", "Zamanında teslim et; gecikme varsa önceden bildir."],
      md_fairness: ["Adalet ve hakkaniyetle davran", "Ekip arkadaşlarının hakkını ver, önyargısız karar ver."],
      md_gratitude: ["Zikir ve şükür için durakla", "Ekransız iki sakin anda şükret ve birine teşekkür et."],
      md_family: ["Anne baba ve aileye saygı göster", "Sabırla ara, sözlerini kesmeden dinle."],
      md_giving: ["İhtiyaç sahiplerine destek ol", "Gösterişsiz biçimde maddi veya manevi yardımda bulun."],
      md_kind_speech: ["Sakin ve saygılı bir dil kullan", "Mesaj ve toplantılarda kişiyi değil fikri nazikçe eleştir."],
      md_clean_wealth: ["Helal kazan ve israftan kaçın", "Dengeli harca ve yiyecekleri ziyan etme."],
      md_humility: ["Tevazu göster ve affet", "Bahane üretmeden hatayı kabul et, trafikte sakin kal."],
      md_verify: ["İlim öğren ve bilgiyi doğrula", "Paylaşmadan önce haberin doğruluğunu teyit et."]
    },
    mustAvoids: {
      ma_ego: ["Kibir, gösteriş ve statü tutkusu", "Örnek: beğeni için ilkelerden taviz vermek.", "24 saat beğeni metriklerini kapat."],
      ma_deception: ["Yalan, hile veya yanıltma", "Örnek: sahte rapor veya kusur gizleme.", "Bugün hatalı bir ifadeyi dürüstçe düzelt."],
      ma_backbiting: ["Gıybet, dedikodu veya alay", "Örnek: grup sohbetlerinde iş arkadaşını çekiştirmek.", "Dedikodu grubunu sessize al."],
      ma_usury: ["Faiz veya sömürücü kazanç", "Örnek: darda olanlara fahiş borç şartları.", "Fiyat ve borç koşullarını adil tut."],
      ma_cheating: ["Hile, korsan kullanım veya ücret geciktirme", "Örnek: emeğin karşılığını geciktirmek.", "Borcunu ve ödemeni zamanında yap."],
      ma_parents_neglect: ["Anne babaya sertlik veya aile bağını koparma", "Örnek: stres anında çıkışmak.", "Bugün içten bir özür veya 5 dakikalık arama yap."],
      ma_indecency: ["Edep ve dijital sınırları aşmak", "Örnek: gece geç saatte uygunsuz içerik.", "Telefonu yatak odasının dışında şarj et."],
      ma_intoxicants: ["Sarhoş edici maddeler ve bağımlılık", "Örnek: aklı bulandıran kaçışlar.", "Stresi yürüyüş, su ve namazla yönet."],
      ma_aggression: ["Öfke, zorbalık veya incitme", "Örnek: öfkeli mesaj veya trafikte saldırganlık.", "Yanıtı göndermeden 15 dakika bekle."],
      ma_waste_envy: ["İsraf, açgözlülük veya kıskançlık", "Örnek: yiyecek çöpe atmak veya sürekli kıyas.", "Kıyaslama tetikleyen 3 hesabı takipten çık."],
      ma_rumors: ["Doğrulanmamış söylenti yayma", "Örnek: viral klibi teyit etmeden iletmek.", "İki kaynaktan doğrula ya da sus."],
      ma_corruption: ["Rüşvet, kayırma veya güveni bozma", "Örnek: gizli iş bilgisini sızdırmak.", "Mahremiyeti koru."]
    },
    ui: { reset_step: "Sıfırlama adımı:", locked: "Kilitli", unlocks_at: "Açılış seviyesi:", done_left: "tamam • kalan", reset_sub: "Aşağıdaki tetikleyicileri durdurmaya odaklan.", preparing: "Günlük listen hazırlanıyor...", syncing_note: "Hesabın eşitleniyor..." }
  },
  ps: {
    pillars: { MIND: "فکر او سکون", INTEGRITY: "رښتینولي", FINANCE: "مالي اخلاق", SPEECH: "وینا او اړیکې", BALANCE: "توازن او روغتیا" },
    energy: { LOW: "ټیټه", STEADY: "منځنۍ", ENERGIZED: "ځواکمنه" },
    prayers: {
      fajr: ["سهار", "سپېده داغ", "له برېښنالیک او ټولنیزو رسنیو مخکې ورځ په آرام پیل کړئ."],
      dhuhr: ["ماسپښین", "غرمه", "د کار په منځ کې ۱۰ دقیقې آرام وکړئ."],
      asr: ["مازیګر", "مازیګر", "د ستړیا پر مهال خپل مازیګر لمونځ وساتئ."],
      maghrib: ["ماښام", "لمر لوېدل", "له کار څخه کورنۍ او شکر ته راوګرځئ."],
      isha: ["ماسخوتن", "شپه", "ورځ په رښتینولۍ او آرام پای ته ورسوئ."]
    },
    tasks: {
      t1: ["د موبایل خلاصولو مخکې ۳ آرامه ساه واخلئ", "چوپتیا ذهن د ګډوډۍ مخکې چمتو کوي."],
      t2: ["یوه وړه ژمنه پوره کړئ", "وړې ژمنې باور قوي کوي."],
      t3: ["اپ وتړئ او بې موخې سکرول پرېږدئ", "د چاپېریال سمول تر زور ډېر اغېز لري."],
      t4: ["د سخت پیغام ځواب مخکې ۲ ثانیې تم شئ", "لنډه وقفه غوسه په نرم ځواب بدلوي."],
      t5: ["د شپې د سکرین بندولو وخت وټاکئ", "آرام د سبا صبر ساتي."]
    },
    mustDos: {
      md_truth: ["رښتینولي او صداقت تمرین کړئ", "سم معلومات ورکړئ او مبالغه مه کوئ."],
      md_promises: ["ژمنې او وختونه پوره کړئ", "په وخت کار وسپارئ یا مخکې خبر ورکړئ."],
      md_fairness: ["عدل او انصاف وکړئ", "د همکارانو حق ومنئ."],
      md_gratitude: ["ذکر او شکر وکړئ", "بې له سکرینه دوه آرامې شېبې ولرئ."],
      md_family: ["مور، پلار او کورنۍ ته درناوی وکړئ", "په صبر ورسره خبرې وکړئ."],
      md_giving: ["اړو کسانو ته مرسته وکړئ", "په پټه صدقه او مرسته ورکړئ."],
      md_kind_speech: ["نرمه او درنه ژبه وکاروئ", "په پیغامونو کې ادب وساتئ."],
      md_clean_wealth: ["حلال وګټئ او اسراف مه کوئ", "خواړه مه ضایع کوئ."],
      md_humility: ["عاجزي او بښنه وکړئ", "تېروتنه بې بهانې ومنئ."],
      md_verify: ["علم زده کړئ او خبر تصدیق کړئ", "د خپرولو مخکې حقیقت وګورئ."]
    },
    mustAvoids: {
      ma_ego: ["کبر او ځان ښودنه", "بېلګه: د لایکونو لپاره اصول پرېښودل.", "۲۴ ساعته شمېرې بندې کړئ."],
      ma_deception: ["دروغ یا دوکه", "بېلګه: ناسم راپور جوړول.", "نن یوه تېروتنه سمه کړئ."],
      ma_backbiting: ["غیبت یا مسخره کول", "بېلګه: په ګروپ کې بدګویي.", "د غیبت ګروپ خاموش کړئ."],
      ma_usury: ["سود یا ظالمانه ګټه", "بېلګه: درانه قرضونه.", "شرایط مو منصفانه وساتئ."],
      ma_cheating: ["تقلب یا حق خوړل", "بېلګه: د مزدور حق ځنډول.", "پور پر وخت ورکړئ."],
      ma_parents_neglect: ["مور او پلار ته سختي", "بېلګه: په غوسه خبرې کول.", "بښنه وغواړئ یا اړیکه ونیسئ."],
      ma_indecency: ["د حیا حد ماتول", "بېلګه: نامناسبه شپني کتنه.", "موبایل بهر چارج کړئ."],
      ma_intoxicants: ["نشې او مسکرات", "بېلګه: هغه څه چې عقل خرابوي.", "په لمونځ او قدم وهلو آرام شئ."],
      ma_aggression: ["غوسه او ځورول", "بېلګه: په قهر پیغام لېږل.", "۱۵ دقیقې صبر وکړئ."],
      ma_waste_envy: ["اسراف یا حسد", "بېلګه: خواړه غورځول.", "د پرتلې ۳ حسابونه لرې کړئ."],
      ma_rumors: ["بې بنسټه اوازې", "بېلګه: ناتصدیق شوې ویډیو.", "له دوو سرچینو یې تصدیق کړئ."],
      ma_corruption: ["رشوت یا خیانت", "بېلګه: پټ معلومات افشا کول.", "امانت وساتئ."]
    },
    ui: { reset_step: "د اصلاح ګام:", locked: "تړلی", unlocks_at: "خلاصېږي په:", done_left: "بشپړ • پاتې", reset_sub: "لاندې لاملونو ته پام وکړئ.", preparing: "لېست چمتو کېږي...", syncing_note: "همغږي روانه ده..." }
  },
  uz: {
    pillars: { MIND: "Fikr & Tafakkur", INTEGRITY: "Halollik", FINANCE: "Moliya axloqi", SPEECH: "Soʻz & Aloqalar", BALANCE: "Muvozanat" },
    energy: { LOW: "Past", STEADY: "Barqaror", ENERGIZED: "Faol" },
    prayers: {
      fajr: ["Bomdod", "Tong", "Elektron pochta va ijtimoiy tarmoqlardan oldin kunni sokin boshlang."],
      dhuhr: ["Peshin", "Tush", "Ish oʻrtasida diqqatni yangilash uchun 10 daqiqa ajrating."],
      asr: ["Asr", "Tushdan keyin", "Charchoq ortgan paytda asr namozini asrang."],
      maghrib: ["Shom", "Quyosh botishi", "Ishdan oila, dam va shukrga qayting."],
      isha: ["Xufton", "Tun", "Tungi ekrandan oldin kunni halollik va tinchlik bilan yoping."]
    },
    tasks: {
      t1: ["Telefonni ochishdan oldin 3 sokin nafas oling", "Sokinlik diqqatni tartibga soladi."],
      t2: ["Oʻzingizga bergan kichik vaʼdani bajaring", "Kichik vaʼdalar ishonchni mustahkamlaydi."],
      t3: ["Ilovani yopib ortiqcha skrollni oʻtkazib yuboring", "Muhitni sozlash irodadan kuchliroq."],
      t4: ["Qiyin xabarga javobdan oldin 2 soniya kuting", "Qisqa pauza javobni vazmin qiladi."],
      t5: ["Kechqurun ekran yopish vaqtini belgilang", "Dam olish ertangi sabrni asraydi."]
    },
    mustDos: {
      md_truth: ["Halollik va rostgoʻylik", "Ishda aniq raqamlar ayting, boʻrttirmang."],
      md_promises: ["Vaʼda va muddatlarga amal qiling", "Vaqtida bajaring yoki oldindan xabar bering."],
      md_fairness: ["Adolat bilan ish tuting", "Hamkasblar mehnatini munosib eʼtirof eting."],
      md_gratitude: ["Zikr va shukr uchun toʻxtang", "Ekransiz ikki sokin lahzada minnatdor boʻling."],
      md_family: ["Ota-ona va oilaga gʻamxoʻrlik", "Sabr bilan qoʻngʻiroq qiling va tinglang."],
      md_giving: ["Muhtojlarga yordam bering", "Shov-shuvsiz xayriya qiling."],
      md_kind_speech: ["Muloyim va hurmatli nutq", "Xabar va yigʻilishlarda odob saqlang."],
      md_clean_wealth: ["Halol rizq va isrofsizlik", "Meʼyorida sarflang, ovqatni isrof qilmang."],
      md_humility: ["Kamtarlik va kechirim", "Xatoni bahonasiz tan oling."],
      md_verify: ["Ilm oling va faktlarni tekshiring", "Ulashishdan oldin xabarni tasdiqlang."]
    },
    mustAvoids: {
      ma_ego: ["Kibr va maqtanchoqlik", "Misol: layklar uchun qadriyatlarni buzish.", "24 soat metrikalarni oʻchiring."],
      ma_deception: ["Yolgʻon va firibgarlik", "Misol: soxta hisobot.", "Bugun bitta noaniqlikni tuzating."],
      ma_backbiting: ["Gʻiybat va masxara", "Misol: guruh chatda yomonlash.", "Gʻiybat guruhini ovozsiz qiling."],
      ma_usury: ["Sudxoʻrlik va zulmli foyda", "Misol: qiynalganlardan ortiqcha foiz.", "Shartlaringiz adolatli boʻlsin."],
      ma_cheating: ["Aldov va haqni kechiktirish", "Misol: ish haqini bermaslik.", "Qarzingizni oʻz vaqtida toʻlang."],
      ma_parents_neglect: ["Ota-onaga qoʻpollik", "Misol: stressda baqirish.", "Samimiy uzr yoki 5 daqiqalik qoʻngʻiroq qiling."],
      ma_indecency: ["Hayo chegarasini buzish", "Misol: tungi nomaqbul kontent.", "Telefonni yotoqxonadan tashqarida quvvatlang."],
      ma_intoxicants: ["Mast qiluvchi moddalar", "Misol: ongni xiralashtiradigan odatlar.", "Sayr, suv va namozga oʻting."],
      ma_aggression: ["Gʻazab va ozor berish", "Misol: jahldan xabar yuborish.", "Yuborishdan oldin 15 daqiqa kuting."],
      ma_waste_envy: ["Isrof va hasad", "Misol: taom tashlash.", "Taqqoslaydigan 3 akkauntni oʻchiring."],
      ma_rumors: ["Tekshirilmagan mish-mish", "Misol: viral videoni tekshirmay tarqatish.", "Ikki manbadan tekshiring."],
      ma_corruption: ["Pora va omonatga xiyonat", "Misol: maxfiy maʼlumot tarqatish.", "Sirni saqlang."]
    },
    ui: { reset_step: "Tuzatish qadami:", locked: "Qulflangan", unlocks_at: "Ochiladi:", done_left: "bajarildi • qoldi", reset_sub: "Quyidagi omillarni toʻxtatishga eʼtibor bering.", preparing: "Kundalik roʻyxat tayyorlanmoqda...", syncing_note: "Hisob sinxronlanmoqda..." }
  }
};
