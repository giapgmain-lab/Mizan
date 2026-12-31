package com.example.i18n

// Full localized checklist packs for 9 Muslim-world languages: bn, ar, ur, fa, id, ms, tr, ps, uz
internal val MUSLIM_CHECKLIST_I18N: Map<AppLanguage, ChecklistLocaleBundle> = mapOf(
    AppLanguage.BN to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "মনন", "INTEGRITY" to "সততা", "FINANCE" to "অর্থনীতি", "SPEECH" to "বাক্যালাপ", "BALANCE" to "ভারসাম্য"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("ফজর", "ভোর", "ইমেইল বা সোশ্যাল মিডিয়া খোলার আগে শান্তভাবে সকাল শুরু করুন।"),
            "dhuhr" to LocalizedPrayer("জোহর", "দুপুর", "কাজের মাঝে ১০ মিনিট নীরব বিরতি নিয়ে মন স্থির করুন।"),
            "asr" to LocalizedPrayer("আসর", "বিকেল", "ক্লান্তি বাড়ার সময় বিকেলের নামাজকে রক্ষা করুন।"),
            "maghrib" to LocalizedPrayer("মাগরিব", "সন্ধ্যা", "কাজ থেকে পরিবার, বিশ্রাম ও কৃতজ্ঞতায় ফিরে আসুন।"),
            "isha" to LocalizedPrayer("এশা", "রাত", "রাতের স্ক্রলিংয়ের আগে শান্তি নিয়ে দিনটি শেষ করুন।")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("ফোন আনলক করার আগে ৩টি শান্ত শ্বাস নিন", "ডিজিটাল কোলাহলের আগে নীরবতা আপনার মনোযোগ স্থির করে।"),
            "t2" to LocalizedTask("নিজেকে দেওয়া একটি ছোট প্রতিশ্রুতি পূরণ করুন", "ছোট অঙ্গীকার রক্ষা করা আত্মবিশ্বাসকে নীরবে গড়ে তোলে।"),
            "t3" to LocalizedTask("অ্যাপ সরিয়ে রেখে অপ্রয়োজনীয় স্ক্রল এড়িয়ে যান", "ইচ্ছাশক্তির চেয়ে শান্তির পরিবেশ তৈরি করা বেশি কার্যকর।"),
            "t4" to LocalizedTask("জটিল মেসেজের জবাব দেওয়ার আগে ২ সেকেন্ড থামুন", "সামান্য বিরতি প্রতিক্রিয়াকে চিন্তাশীল জবাবে বদলে দেয়।"),
            "t5" to LocalizedTask("আজ রাতে কাজের স্ক্রিন বন্ধের সময় ঠিক করুন", "পর্যাপ্ত বিশ্রাম আগামীকালের স্বচ্ছতা ও ধৈর্য রক্ষা করে।")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("সততা ও সত্যবাদিতার চর্চা করুন", "কাজে সঠিক তথ্য দিন এবং বাড়িয়ে বলা এড়িয়ে চলুন।"),
            "md_promises" to LocalizedMustDo("প্রতিশ্রুতি, চুক্তি ও সময়সীমা রক্ষা করুন", "কাজ সময়মতো জমা দিন; দেরি হলে আগে স্পষ্টভাবে জানান।"),
            "md_fairness" to LocalizedMustDo("ন্যায়বিচার ও ন্যায্যতার সাথে কাজ করুন", "সঠিক স্বীকৃতি দিন, স্বচ্ছ মূল্য রাখুন ও পক্ষপাতমুক্ত থাকুন।"),
            "md_gratitude" to LocalizedMustDo("আল্লাহর স্মরণ ও কৃতজ্ঞতার বিরতি নিন", "স্ক্রিনমুক্ত দুটি শান্ত মুহূর্ত নিয়ে কৃতজ্ঞতা প্রকাশ করুন।"),
            "md_family" to LocalizedMustDo("পিতা-মাতা ও পরিবারের যত্ন ও সম্মান করুন", "পিতা-মাতা বা আত্মীয়দের সাথে ধৈর্য ধরে কথা বলুন ও সহায়তা করুন।"),
            "md_giving" to LocalizedMustDo("প্রয়োজনীয় মানুষদের দান ও সহায়তা করুন", "প্রচার নয়—নীরবে অর্থ, খাবার বা দক্ষতা দিয়ে সহায়তা করুন।"),
            "md_kind_speech" to LocalizedMustDo("শান্ত ও সম্মানজনক ভাষা ব্যবহার করুন", "মেসেজ ও মিটিংয়ে ভদ্র থাকুন; ব্যক্তিকে ছোট করবেন না।"),
            "md_clean_wealth" to LocalizedMustDo("হালাল উপার্জন করুন ও অপচয় এড়িয়ে চলুন", "খরচে ভারসাম্য রাখুন এবং খাবার অপচয় করবেন না।"),
            "md_humility" to LocalizedMustDo("বিনয়ের সাথে চলুন ও ক্ষমা করুন", "অজুহাত ছাড়া ভুল স্বীকার করুন এবং শান্ত থাকুন।"),
            "md_verify" to LocalizedMustDo("জ্ঞান অর্জন করুন ও তথ্য যাচাই করুন", "নতুন কিছু শিখুন এবং শেয়ারের আগে সত্যতা যাচাই করুন।")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("অহংকার, খ্যাতি বা অবস্থানের দাসত্ব", "উদাহরণ: লাইক বা প্রশংসার জন্য নীতি ছাড়া কিংবা লোকদেখানো খরচ।", "২৪ ঘণ্টা ভ্যানিটি মেট্রিক্স বন্ধ রাখুন ও গোপনে ভালো কাজ করুন।"),
            "ma_deception" to LocalizedMustAvoid("মিথ্যা, প্রতারণা বা বিভ্রান্তিকর প্রচার", "উদাহরণ: ভুয়া রিপোর্ট, ত্রুটি লুকানো বা যাচাইহীন তথ্য চালানো।", "অস্বস্তিকর হলেও আজ একটি ভুল বক্তব্য সরাসরি সংশোধন করুন।"),
            "ma_backbiting" to LocalizedMustAvoid("গিবত, গুজব বা উপহাস করা", "উদাহরণ: গ্রুপ চ্যাটে সহকর্মীর সমালোচনা বা অনলাইনে উপহাস।", "গুজবের গ্রুপ মিউট করুন; কেবল সামনে বলা যায় এমন কথাই বলুন।"),
            "ma_usury" to LocalizedMustAvoid("সুদ নেওয়া বা শোষণমূলক মুনাফা", "উদাহরণ: অসহায় ঋণগ্রহীতার ওপর অতিরিক্ত সুদ বা অন্যায় শর্ত।", "আপনার নিয়ন্ত্রিত ঋণ বা মূল্য ন্যায্য ও শোষণমুক্ত রাখুন।"),
            "ma_cheating" to LocalizedMustAvoid("প্রতারণা, ঠকানো বা পারিশ্রমিক আটকে রাখা", "উদাহরণ: বাড়তি খরচ দেখানো, পাইরেসি বা পাওনা না দেওয়া।", "পাওনা দ্রুত পরিশোধ করুন এবং হিসাব সৎভাবে যাচাই করুন।"),
            "ma_parents_neglect" to LocalizedMustAvoid("পিতা-মাতার প্রতি রূঢ়তা বা সম্পর্ক ছিন্ন", "উদাহরণ: চাপে রাগ ঝাড়া বা বারবার খোঁজখবর এড়িয়ে যাওয়া।", "আজই একটি আন্তরিক ক্ষমা বা ৫ মিনিটের শান্ত খোঁজখবর পাঠান।"),
            "ma_indecency" to LocalizedMustAvoid("শালীনতা ও ডিজিটাল পবিত্রতার সীমা লঙ্ঘন", "উদাহরণ: রাতে অশালীন ব্রাউজিং বা অনুপযুক্ত মেসেজ।", "আজ রাতে অ্যাপ লিমিট চালু করুন ও ফোন বাইরে চার্জে রাখুন।"),
            "ma_intoxicants" to LocalizedMustAvoid("মাদকদ্রব্য বা চেতনানাশক আসক্তি", "উদাহরণ: মদ, মাদক বা বিচারবুদ্ধি নষ্টকারী অভ্যাস।", "ট্রিগার সরান; চাপের সময় হাঁটা, পানি ও নামাজের আশ্রয় নিন।"),
            "ma_aggression" to LocalizedMustAvoid("ক্রোধ, বুলিং বা অন্যের ক্ষতি করা", "উদাহরণ: রাগের মেসেজ, দুর্বলকে ধমক বা রোড রেজ।", "জবাব নোটে লিখুন এবং পাঠানোর আগে ১৫ মিনিট অপেক্ষা করুন।"),
            "ma_waste_envy" to LocalizedMustAvoid("অপচয়, লোভ বা হিংসা", "উদাহরণ: খাবার ফেলা, দেখানোর কেনাকাটা বা অন্যের সাথে তুলনা।", "তুলনা বাড়ানো ৩টি অ্যাকাউন্ট আনফলো করুন ও দান করুন।"),
            "ma_rumors" to LocalizedMustAvoid("যাচাইহীন গুজব ছড়ানো বা মিথ্যা দোষারোপ", "উদাহরণ: ভাইরাল ভিডিও না যাচাই করে ফরওয়ার্ড করা।", "দুটি সূত্র থেকে যাচাই করুন, নয়তো নীরব থাকুন।"),
            "ma_corruption" to LocalizedMustAvoid("ঘুষ, স্বজনপ্রীতি বা আমানত ভঙ্গ", "উদাহরণ: অবৈধ কমিশন, অন্যায় নিয়োগ বা গোপনীয়তা ফাঁস।", "ব্যক্তিগত কথা গোপন রাখুন ও স্বার্থের সংঘাত এড়ান।")
        ),
        ui = ChecklistUiStrings(
            resetStep = "সংশোধন পদক্ষেপ:", prayed = "আদায়", done = "সম্পন্ন", slip = "ভুল", clear = "সুরক্ষিত", each = "প্রতিটি",
            secPrayers = "ফরজ নামাজ", secAvoid = "কোনো বর্জনীয় সীমা কি ভেঙেছে?", secMustDo = "দৈনিক করণীয় তালিকা",
            secFocus = "আজকের প্রধান কাজ", secRecovery = "পুনরুদ্ধার কাজসমূহ", tapBoundary = "কোনো সীমা ভেঙে থাকলে কেবল তখনই ট্যাপ করুন",
            resetPlanActive = "রিসেট প্ল্যান চালু", resetSub = "হিসাবরক্ষার ধাক্কা প্রযোজ্য। নিচের ট্রিগারগুলো বন্ধ করতে মনোযোগ দিন।",
            priorityGuardrails = "অগ্রাধিকার সুরক্ষা", buildReset = "রিসেট প্ল্যান তৈরি করুন", refreshReset = "প্ল্যান হালনাগাদ করুন",
            exitReset = "রিসেট থেকে বের হন", buildingReset = "আপনার কুরআনিক রিসেট প্ল্যান তৈরি হচ্ছে...",
            boundariesClear = "সুরক্ষিত সীমা:", adaptFocus = "আজকের কাজ সামঞ্জস্য করুন",
            adaptTitle = "আজ আপনার শক্তি কেমন?", adaptSub = "ফরজ নামাজ ও বর্জনীয় সীমা স্থির থাকবে। কেবল অতিরিক্ত কাজ সামঞ্জস্য হবে।",
            keepActions = "বর্তমান কাজগুলোই রাখুন", lowDesc = "কম শক্তির দিনের জরুরি সহজ পদক্ষেপ।",
            steadyDesc = "ভারসাম্যপূর্ণ দৈনিক অঙ্গীকার।", energizedDesc = "বাড়তি উদ্যমের জন্য মনোযোগী কাজ।",
            preparing = "আপনার দৈনিক কুরআনিক চেকলিস্ট তৈরি হচ্ছে...", adjusting = "বাকি কাজগুলো সামঞ্জস্য হচ্ছে...",
            resetsLabel = "রিসেট", resetAtLabel = "রিসেট সীমা", triggersReset = "রিসেট প্ল্যান চালু করে", penAbbr = "জরিমানা",
            dykBadge = "আপনি কি জানেন?", dykNext = "পরের আয়াত"
        )
    ),
    AppLanguage.AR to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "الذهن", "INTEGRITY" to "الأمانة", "FINANCE" to "المال", "SPEECH" to "القول", "BALANCE" to "التوازن"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("الفجر", "قبل الشروق", "ابدأ صباحك بهدوء قبل فتح البريد أو مواقع التواصل."),
            "dhuhr" to LocalizedPrayer("الظهر", "منتصف النهار", "خصص 10 دقائق هادئة لإعادة ضبط تركيزك."),
            "asr" to LocalizedPrayer("العصر", "بعد الظهر", "احمِ وقفتك حين يزداد التعب والتشتت."),
            "maghrib" to LocalizedPrayer("المغرب", "الغروب", "انتقل من وضع العمل إلى العائلة والامتنان."),
            "isha" to LocalizedPrayer("العشاء", "الليل", "اختم يومك بصدق وطمأنينة قبل التصفح الليلي.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("خذ 3 أنفاس هادئة قبل فتح هاتفك", "السكون يعيد تركيزك قبل الضجيج الرقمي."),
            "t2" to LocalizedTask("أنجز وعداً صغيراً قطعته على نفسك", "الوفاء بالوعود الصغيرة يبني الثقة بالنفس."),
            "t3" to LocalizedTask("تجنب التصفح العشوائي بإغلاق التطبيق", "تقليل المشتتات أجدى من الإرادة فقط."),
            "t4" to LocalizedTask("تمهّل ثانيتين قبل الرد على رسالة متوترة", "مساحة قصيرة تحوّل رد الفعل إلى حكمة."),
            "t5" to LocalizedTask("حدد وقتاً لإغلاق شاشات العمل الليلة", "الراحة تحمي وضوح الغد وصبرك.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("ممارسة الصدق والأمانة", "شارك أرقاماً دقيقة وتجنب المبالغة."),
            "md_promises" to LocalizedMustDo("الوفاء بالوعود والمواعيد", "سلّم التزاماتك في وقتها وأبلغ مبكراً عند التأخير."),
            "md_fairness" to LocalizedMustDo("العمل بالعدل والإنصاف", "انسب الفضل لأهله واحكم بالحقائق لا بالتحيز."),
            "md_gratitude" to LocalizedMustDo("وقفة للذكر والامتنان", "خذ لحظتين بلا شاشة لذكر الله والشكر."),
            "md_family" to LocalizedMustDo("برّ الوالدين ورعاية العائلة", "تواصل بصبر مع والديك واستمع باهتمام."),
            "md_giving" to LocalizedMustDo("العطاء ودعم المحتاجين", "ساعد محتاجاً بهدوء ودون استعراض."),
            "md_kind_speech" to LocalizedMustDo("القول الطيب والهادئ", "حافظ على اللطف وناقش الأفكار باحترام."),
            "md_clean_wealth" to LocalizedMustDo("الكسب الطيب وتجنب الإسراف", "أنفق باعتدال وتجنب هدر الطعام."),
            "md_humility" to LocalizedMustDo("التواضع والتسامح", "اعترف بالخطأ دون أعذار وتماسك بهدوء."),
            "md_verify" to LocalizedMustDo("طلب العلم والتحقق من الأخبار", "تحقق من العناوين والمقاطع قبل نشرها.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("الكبر وحب الظهور", "مثال: التفاخر أو التنازل عن القيم لأجل الإعجابات.", "أغلق مؤشرات الإعجاب 24 ساعة واعمل خيراً خفياً."),
            "ma_deception" to LocalizedMustAvoid("الكذب والغش والتضليل", "مثال: تزوير التقارير أو إخفاء العيوب.", "صحح اليوم عبارة غير دقيقة مباشرة."),
            "ma_backbiting" to LocalizedMustAvoid("الغيبة والنميمة والسخرية", "مثال: انتقاد زميل أو تداول الشائعات.", "اكتم مجموعة الغيبة وتحدث بما تقوله أمام الشخص."),
            "ma_usury" to LocalizedMustAvoid("الربا والاستغلال المالي", "مثال: فرض فوائد مجحفة على المحتاجين.", "اجعل التسعير والإقراض عادلاً وغير استغلالي."),
            "ma_cheating" to LocalizedMustAvoid("الغش ومنع الحقوق", "مثال: تضخيم المصاريف أو تأخير أجر العامل.", "أدِّ الحقوق فوراً وراجع سجلاتك بصدق."),
            "ma_parents_neglect" to LocalizedMustAvoid("القسوة على الوالدين أو القطيعة", "مثال: الغضب أو تجاهل التواصل المستمر.", "أرسل اعتذاراً صادقاً أو مكالمة قصيرة هادئة."),
            "ma_indecency" to LocalizedMustAvoid("تجاوز حدود الحياء الرقمي", "مثال: التصفح غير اللائق أو الرسائل الخاطئة.", "فعّل حدود التطبيقات وضع الهاتف خارج الغرفة."),
            "ma_intoxicants" to LocalizedMustAvoid("المسكرات والمخدرات", "مثال: كل ما يُذهب العقل ويعطل المسؤوليات.", "أزل المحفزات واستبدل التوتر بالمشي والصلاة."),
            "ma_aggression" to LocalizedMustAvoid("الغضب والأذى والتنمر", "مثال: الرسائل الغاضبة أو ترهيب الآخرين.", "اكتب ردك في الملاحظات وانتظر 15 دقيقة."),
            "ma_waste_envy" to LocalizedMustAvoid("الإسراف والجشع والحسد", "مثال: رمي الطعام أو المقارنة الدائمة.", "ألغِ متابعة حسابات المقارنة وتصدق مما لديك."),
            "ma_rumors" to LocalizedMustAvoid("نشر الشائعات والاتهام الباطل", "مثال: إعادة إرسال المقاطع دون تحقق.", "تحقق من مصدرين موثوقين أو اصمت."),
            "ma_corruption" to LocalizedMustAvoid("الرشوة والمحاباة وخيانة الأمانة", "مثال: قبول العمولات غير المشروعة أو تسريب الأسرار.", "احفظ الخصوصية وتنحَّ عند تضارب المصالح.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "خطوة التصحيح:", prayed = "صُلِّيت", done = "مكتمل", slip = "زلة", clear = "سليم", each = "لكل منها",
            secPrayers = "الصلوات المفروضة", secAvoid = "هل تجاوزت أي محظور؟", secMustDo = "قائمة الواجبات اليومية",
            secFocus = "مهام التركيز اليوم", secRecovery = "خطوات التعافي", tapBoundary = "اضغط فقط إذا تجاوزت حداً اليوم",
            resetPlanActive = "خطة التصحيح مفعّلة", resetSub = "تم تطبيق خصم المحاسبة. ركّز على إيقاف الأسباب أدناه.",
            priorityGuardrails = "ضوابط الأولوية", buildReset = "إنشاء خطة تصحيح", refreshReset = "تحديث الخطة",
            exitReset = "إنهاء وضع التصحيح", buildingReset = "جارٍ إعداد خطة التصحيح القرآنية...",
            boundariesClear = "حدود محفوظة:", adaptFocus = "تكييف مهام التركيز",
            adaptTitle = "كيف هي طاقتك اليوم؟", adaptSub = "الصلوات والمحظورات ثابتة. يعدّل الوزن المهام الإضافية فقط.",
            keepActions = "الإبقاء على المهام الحالية", lowDesc = "خطوات أساسية عند انخفاض الطاقة.",
            steadyDesc = "التزامات يومية متوازنة.", energizedDesc = "خطوات مركّزة لدفع إضافي.",
            preparing = "جارٍ إعداد قائمتك القرآنية اليومية...", adjusting = "جارٍ تعديل المهام المتبقية...",
            resetsLabel = "تصحيحات", resetAtLabel = "التصحيح عند", triggersReset = "يفعّل خطة التصحيح", penAbbr = "خصم",
            dykBadge = "هل تعلم؟", dykNext = "الآية التالية"
        )
    ),
    AppLanguage.UR to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "ذہن", "INTEGRITY" to "دیانت", "FINANCE" to "معیشت", "SPEECH" to "گفتگو", "BALANCE" to "توازن"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("فجر", "صبح صادق", "ای میل یا سوشل میڈیا سے پہلے سکون سے دن شروع کریں۔"),
            "dhuhr" to LocalizedPrayer("ظہر", "دوپہر", "کام کے درمیان 10 منٹ خاموش وقفہ لیں۔"),
            "asr" to LocalizedPrayer("عصر", "سہ پہر", "تھکان بڑھنے پر نماز کے وقفے کو محفوظ رکھیں۔"),
            "maghrib" to LocalizedPrayer("مغرب", "غروب", "کام سے خاندان، آرام اور شکر گزاری کی طرف لوٹیں۔"),
            "isha" to LocalizedPrayer("عشاء", "رات", "رات کی اسکرولنگ سے پہلے سچائی اور سکون کے ساتھ دن ختم کریں۔")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("فون کھولنے سے پہلے 3 پرسکون سانسیں لیں", "خاموشی ڈیجیٹل شور سے پہلے توجہ قائم کرتی ہے۔"),
            "t2" to LocalizedTask("اپنے آپ سے کیا ہوا ایک چھوٹا وعدہ پورا کریں", "چھوٹے عہد نبھانے سے خود اعتمادی بڑھتی ہے۔"),
            "t3" to LocalizedTask("ایپ بند کر کے غیر ضروری اسکرولنگ سے بچیں", "ماحول بہتر بنانا صرف ارادے سے زیادہ مؤثر ہے۔"),
            "t4" to LocalizedTask("مشکل پیغام کا جواب دینے سے پہلے 2 سیکنڈ رکیں", "مختصر وقفہ ردِ عمل کو سنجیدہ جواب میں بدلتا ہے۔"),
            "t5" to LocalizedTask("آج رات کام کی اسکرین بند کرنے کا وقت طے کریں", "اچھا آرام کل کی وضاحت اور صبر کی حفاظت کرتا ہے۔")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("سچائی اور دیانت داری اختیار کریں", "درست اعداد و شمار دیں اور مبالغہ آرائی سے بچیں۔"),
            "md_promises" to LocalizedMustDo("وعدوں اور معاہدوں کی پابندی کریں", "کام وقت پر پورا کریں؛ تاخیر ہو تو فوراً مطلع کریں۔"),
            "md_fairness" to LocalizedMustDo("عدل اور انصاف سے کام کریں", "حق دار کو کریڈٹ دیں اور غیر جانبدار رہیں۔"),
            "md_gratitude" to LocalizedMustDo("ذکر اور شکر گزاری کے لیے وقفہ لیں", "اسکرین سے ہٹ کر دو لمحے اللہ کے ذکر میں گزاریں۔"),
            "md_family" to LocalizedMustDo("والدین اور خاندان کا احترام و خیال رکھیں", "والدین سے صبر سے بات کریں اور ان کی مدد کریں۔"),
            "md_giving" to LocalizedMustDo("ضرورت مندوں کی مدد کریں", "دکھاوے کے بغیر خاموشی سے صدقہ اور تعاون کریں۔"),
            "md_kind_speech" to LocalizedMustDo("نرم اور باوقار گفتگو کریں", "پیغامات اور ملاقاتوں میں احترام برقرار رکھیں۔"),
            "md_clean_wealth" to LocalizedMustDo("حلال کمائی اور فضول خرچی سے بچاؤ", "خرچ میں اعتدال رکھیں اور کھانا ضائع نہ کریں۔"),
            "md_humility" to LocalizedMustDo("عاجزی اختیار کریں اور درگزر کریں", "بغیر بہانوں کے غلطی تسلیم کریں اور پرسکون رہیں۔"),
            "md_verify" to LocalizedMustDo("علم حاصل کریں اور خبر کی تصدیق کریں", "شیئر کرنے سے پہلے خبر یا ویڈیو کی سچائی جانچیں۔")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("تکبر اور دکھاوے کی پیروی", "مثال: لائکس کے لیے اصول چھوڑنا یا نمود و نمائش۔", "24 گھنٹے دکھاوے کی پیمائش بند رکھیں اور خفیہ نیکی کریں۔"),
            "ma_deception" to LocalizedMustAvoid("جھوٹ، دھوکہ اور غلط بیانی", "مثال: جعلی رپورٹس یا خامیاں چھپانا۔", "آج ایک غلط بات کو سیدھے طریقے سے درست کریں۔"),
            "ma_backbiting" to LocalizedMustAvoid("غیبت، چغلی اور مذاق", "مثال: گروپ چیٹس میں برائی یا تضحیک کرنا۔", "غیبت والے گروپ کو میوٹ کریں۔"),
            "ma_usury" to LocalizedMustAvoid("سود یا استحصالی منافع", "مثال: مجبور شخص پر بھاری سود یا ناجائز شرائط۔", "قرض یا قیمت کو منصفانہ اور صاف رکھیں۔"),
            "ma_cheating" to LocalizedMustAvoid("بددیانتی یا حق مارنا", "مثال: جعلی بل یا مزدوری روکنا۔", "واجب الادا رقم فوراً ادا کریں۔"),
            "ma_parents_neglect" to LocalizedMustAvoid("والدین سے سختی یا قطع تعلقی", "مثال: تناؤ میں جھنجھلانا یا رابطہ ترک کرنا۔", "آج معذرت یا 5 منٹ کی محبت بھری کال کریں۔"),
            "ma_indecency" to LocalizedMustAvoid("حیا اور ڈیجیٹل پاکیزگی کی خلاف ورزی", "مثال: رات کی نامناسب براؤزنگ یا پیغامات۔", "ایپ لمٹ لگائیں اور فون کمرے سے باہر رکھیں۔"),
            "ma_intoxicants" to LocalizedMustAvoid("نشہ آور اشیاء کا استعمال", "مثال: شراب یا عقل کو ماؤف کرنے والی عادات۔", "ذہنی دباؤ میں چہل قدمی اور نماز کی طرف آئیں۔"),
            "ma_aggression" to LocalizedMustAvoid("غصہ اور دوسروں کو تکلیف دینا", "مثال: غصے بھرے میسجز یا دھمکیاں۔", "جواب نوٹس میں لکھ کر 15 منٹ رکیں۔"),
            "ma_waste_envy" to LocalizedMustAvoid("اسراف، لالچ اور حسد", "مثال: کھانا پھینکنا یا دوسروں سے مقابلہ۔", "مقابلے والے 3 اکاؤنٹس ان فالو کریں اور صدقہ دیں۔"),
            "ma_rumors" to LocalizedMustAvoid("بے تحقیق افواہیں پھیلانا", "مثال: بغیر تصدیق وائرل کلپ فارورڈ کرنا۔", "دو ذرائع سے تصدیق کریں یا خاموش رہیں۔"),
            "ma_corruption" to LocalizedMustAvoid("رشوت، اقربا پروری اور خیانت", "مثال: ناجائز کمیشن یا راز افشا کرنا۔", "راز محفوظ رکھیں اور مفاد کے ٹکراؤ سے دور رہیں۔")
        ),
        ui = ChecklistUiStrings(
            resetStep = "اصلاحی قدم:", prayed = "ادا", done = "مکمل", slip = "لغزش", clear = "محفوظ", each = "ہر ایک",
            secPrayers = "فرض نمازیں", secAvoid = "کیا کوئی ممنوع حد ٹوٹی؟", secMustDo = "روزمرہ فرائض کی فہرست",
            secFocus = "آج کے اہم کام", secRecovery = "بحالی کے کام", tapBoundary = "حد ٹوٹنے پر ہی نشان لگائیں",
            resetPlanActive = "ری سیٹ پلان فعال", resetSub = "محاسبہ کٹوتی لاگو ہوئی۔ نیچے دیے گئے اسباب روکنے پر توجہ دیں۔",
            priorityGuardrails = "ترجیحی حفاظتی حدود", buildReset = "ری سیٹ پلان بنائیں", refreshReset = "پلان تازہ کریں",
            exitReset = "ری سیٹ ختم کریں", buildingReset = "آپ کا قرآنی ری سیٹ پلان تیار ہو رہا ہے...",
            boundariesClear = "محفوظ حدود:", adaptFocus = "کاموں کو ہم آہنگ کریں",
            adaptTitle = "آج آپ کی توانائی کیسی ہے؟", adaptSub = "فرض نمازیں اور ممنوع حدود برقرار رہیں گی۔ صرف اضافی کام بدلیں گے۔",
            keepActions = "موجودہ کام برقرار رکھیں", lowDesc = "کم توانائی کے لیے ضروری قدم۔",
            steadyDesc = "متوازن روزانہ ذمہ داریاں۔", energizedDesc = "اضافی جذبے کے لیے بھرپور کام۔",
            preparing = "آپ کی قرآنی چیک لسٹ تیار ہو رہی ہے...", adjusting = "باقی کام ترتیب دیے جا رہے ہیں...",
            resetsLabel = "ری سیٹس", resetAtLabel = "ری سیٹ حد", triggersReset = "ری سیٹ پلان شروع کرتا ہے", penAbbr = "کٹوتی",
            dykBadge = "کیا آپ جانتے ہیں؟", dykNext = "اگلی آیت"
        )
    ),
    AppLanguage.FA to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "ذهن", "INTEGRITY" to "درستی", "FINANCE" to "مال", "SPEECH" to "گفتار", "BALANCE" to "تعادل"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("فجر", "سپیده‌دم", "پیش از باز کردن ایمیل و شبکه‌های اجتماعی، روز را با آرامش آغاز کنید."),
            "dhuhr" to LocalizedPrayer("ظهر", "نیمروز", "۱۰ دقیقه آرام برای بازیابی تمرکز در میانه کار بگذارید."),
            "asr" to LocalizedPrayer("عصر", "بعدازظهر", "وقتی خستگی بیشتر می‌شود، این وقفه را حفظ کنید."),
            "maghrib" to LocalizedPrayer("مغرب", "غروب", "از کار به خانواده، استراحت و شکرگزاری برگردید."),
            "isha" to LocalizedPrayer("عشاء", "شب", "پیش از مرور شبانه گوشی، روز را با آرامش ببندید.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("پیش از باز کردن گوشی ۳ نفس آرام بکشید", "سکوت آگاهانه پیش از شلوغی دیجیتال تمرکز می‌آورد."),
            "t2" to LocalizedTask("یک قول کوچک به خودتان را عملی کنید", "وفای به عهدهای کوچک اعتمادبه‌نفس می‌سازد."),
            "t3" to LocalizedTask("با بستن برنامه از اسکرول بی‌هدف دوری کنید", "کاهش حواس‌پرتی از تکیه بر اراده مؤثرتر است."),
            "t4" to LocalizedTask("پیش از پاسخ به پیام تنش‌زا ۲ ثانیه صبر کنید", "مکث کوتاه واکنش تند را به پاسخ سنجیده تبدیل می‌کند."),
            "t5" to LocalizedTask("زمان خاموش کردن صفحه‌نمایش کاری را امشب مشخص کنید", "استراحت کافی شفافیت و صبر فردا را حفظ می‌کند.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("صداقت و راستگویی", "آمار دقیق ارائه دهید و از اغراق بپرهیزید."),
            "md_promises" to LocalizedMustDo("وفای به عهد و قرارداد", "تعهدات را به‌موقع انجام دهید یا زودتر اطلاع دهید."),
            "md_fairness" to LocalizedMustDo("عدالت و انصاف", "زحمات دیگران را به نام خود نزنید و منصف باشید."),
            "md_gratitude" to LocalizedMustDo("مکث برای یاد خدا و شکرگزاری", "دو لحظه بدون نمایشگر برای یاد و شکر بگذارید."),
            "md_family" to LocalizedMustDo("احترام و رسیدگی به والدین و خانواده", "با صبر با والدین گفتگو کنید و گوش دهید."),
            "md_giving" to LocalizedMustDo("بخشش و حمایت از نیازمندان", "بدون تظاهر، به نیازمندی کمک کنید."),
            "md_kind_speech" to LocalizedMustDo("گفتار آرام و محترمانه", "در پیام‌ها و جلسات ادب و احترام را حفظ کنید."),
            "md_clean_wealth" to LocalizedMustDo("کسب حلال و پرهیز از اسراف", "میانه خرج کنید و غذا هدر ندهید."),
            "md_humility" to LocalizedMustDo("تواضع و گذشت", "اشتباه را بدون بهانه بپذیرید و آرام بمانید."),
            "md_verify" to LocalizedMustDo("دانش‌جویی و راستی‌آزمایی", "پیش از بازنشر خبر، درستی آن را بررسی کنید.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("تکبر و خودنمایی", "مثال: فدا کردن ارزش‌ها برای پسند یا فخرفروشی.", "۲۴ ساعت معیارهای ظاهری را ببندید و کار خیر پنهان کنید."),
            "ma_deception" to LocalizedMustAvoid("دروغ، تقلب و فریب", "مثال: گزارش‌سازی یا پنهان کردن عیب.", "امروز یک گفته نادرست را صریح اصلاح کنید."),
            "ma_backbiting" to LocalizedMustAvoid("غیبت، شایعه و تمسخر", "مثال: انتقاد پشت سر همکار در گروه‌ها.", "گروه غیبت را بی‌صدا کنید."),
            "ma_usury" to LocalizedMustAvoid("ربا و سودجویی استثمارگرانه", "مثال: تحمیل بهره ظالمانه به فرد نیازمند.", "شرایط قیمت‌گذاری یا وام خود را منصفانه نگه دارید."),
            "ma_cheating" to LocalizedMustAvoid("کم‌فروشی یا ضایع کردن حق", "مثال: فاکتورسازی یا نپرداختن حق‌الزحمه.", "بدهی‌ها را زود بپردازید و حساب‌ها را بررسی کنید."),
            "ma_parents_neglect" to LocalizedMustAvoid("تندی با والدین یا قطع رابطه", "مثال: پرخاشگری یا بی‌اعتنایی مداوم.", "امروز یک عذرخواهی یا تماس کوتاه آرام بگیرید."),
            "ma_indecency" to LocalizedMustAvoid("عبور از مرزهای عفاف دیجیتال", "مثال: مرور نامناسب شبانه یا پیام‌های نادرست.", "محدودیت برنامه بگذارید و گوشی را بیرون اتاق بگذارید."),
            "ma_intoxicants" to LocalizedMustAvoid("مواد مخدر و مسکرات", "مثال: هر چیزی که هوشیاری و مسئولیت‌پذیری را می‌گیرد.", "به‌جای آن پیاده‌روی، آب و نماز را انتخاب کنید."),
            "ma_aggression" to LocalizedMustAvoid("خشم، قلدری و آسیب", "مثال: پیام‌های عصبی یا تحقیر دیگران.", "پاسخ را در یادداشت بنویسید و ۱۵ دقیقه صبر کنید."),
            "ma_waste_envy" to LocalizedMustAvoid("اسراف، طمع و حسادت", "مثال: دور ریختن غذا یا مقایسه مدام زندگی.", "۳ حساب مقایسه‌ساز را لغو دنبال کنید و ببخشید."),
            "ma_rumors" to LocalizedMustAvoid("پخش شایعه بی‌اساس", "مثال: فوروارد کلیپ‌های تأییدنشده.", "از دو منبع معتبر بررسی کنید یا سکوت کنید."),
            "ma_corruption" to LocalizedMustAvoid("رشوه، پارتی‌بازی و خیانت در امانت", "مثال: کمیسیون نامشروع یا افشای راز.", "اسرار را حفظ کنید و از تعارض منافع دوری کنید.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "گام اصلاح:", prayed = "خوانده شد", done = "انجام شد", slip = "لغزش", clear = "پاک", each = "هر کدام",
            secPrayers = "نمازهای واجب", secAvoid = "آیا مرزی شکسته شد؟", secMustDo = "کارهای واجب روزانه",
            secFocus = "اقدامات تمرکز امروز", secRecovery = "اقدامات بازیابی", tapBoundary = "فقط در صورت عبور از مرز لمس کنید",
            resetPlanActive = "برنامه بازنشانی فعال", resetSub = "کاهش امتیاز محاسبه شد. روی توقف عوامل زیر تمرکز کنید.",
            priorityGuardrails = "مرزهای اولویت‌دار", buildReset = "ساخت برنامه بازنشانی", refreshReset = "به‌روزرسانی برنامه",
            exitReset = "خروج از بازنشانی", buildingReset = "در حال ساخت برنامه بازنشانی قرآنی...",
            boundariesClear = "مرزهای محفوظ:", adaptFocus = "تنظیم اقدامات تمرکز",
            adaptTitle = "امروز چه مقدار انرژی دارید؟", adaptSub = "نمازها و مرزها ثابت می‌مانند؛ فقط اقدامات اضافی تنظیم می‌شوند.",
            keepActions = "حفظ اقدامات فعلی", lowDesc = "گام‌های ضروری برای روزهای کم‌انرژی.",
            steadyDesc = "تعهدات روزانه متعادل.", energizedDesc = "گام‌های متمرکز برای پیشرفت بیشتر.",
            preparing = "در حال آماده‌سازی فهرست قرآنی امروز...", adjusting = "در حال تنظیم اقدامات باقی‌مانده...",
            resetsLabel = "بازنشانی‌ها", resetAtLabel = "بازنشانی در", triggersReset = "برنامه را فعال می‌کند", penAbbr = "کسر",
            dykBadge = "آیا می‌دانید؟", dykNext = "آیه بعدی"
        )
    ),
    AppLanguage.ID to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "Pikiran", "INTEGRITY" to "Integritas", "FINANCE" to "Keuangan", "SPEECH" to "Tutur", "BALANCE" to "Seimbang"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("Subuh", "Fajar", "Mulai pagi dengan tenang sebelum membuka email atau media sosial."),
            "dhuhr" to LocalizedPrayer("Dzuhur", "Tengah Hari", "Ambil 10 menit tenang untuk menyegarkan fokus kerja."),
            "asr" to LocalizedPrayer("Ashar", "Sore", "Jaga jeda sore saat lelah mulai muncul."),
            "maghrib" to LocalizedPrayer("Maghrib", "Senja", "Beralih dari mode kerja ke keluarga dan rasa syukur."),
            "isha" to LocalizedPrayer("Isya", "Malam", "Tutup hari dengan jujur dan tenang sebelum tidur.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("Tarik 3 napas tenang sebelum membuka ponsel", "Keheningan menjaga fokus sebelum bising digital."),
            "t2" to LocalizedTask("Tepati satu janji kecil pada diri sendiri", "Komitmen kecil membangun rasa percaya diri."),
            "t3" to LocalizedTask("Hindari scroll berlebih dengan menutup aplikasi", "Mengurangi pemicu lebih efektif daripada memaksa diri."),
            "t4" to LocalizedTask("Jeda 2 detik sebelum membalas pesan sulit", "Ruang singkat mengubah reaksi menjadi respons bijak."),
            "t5" to LocalizedTask("Tetapkan jam mematikan layar kerja malam ini", "Istirahat menjaga kejernihan dan kesabaran besok.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("Terapkan kejujuran & kebenaran", "Sampaikan data akurat tanpa melebih-lebihkan."),
            "md_promises" to LocalizedMustDo("Tepati janji, kontrak & tenggat", "Selesaikan tepat waktu atau beri tahu lebih awal."),
            "md_fairness" to LocalizedMustDo("Bertindak adil & jujur", "Beri kredit yang adil dan nilai berdasarkan fakta."),
            "md_gratitude" to LocalizedMustDo("Sejenak berdzikir & bersyukur", "Ambil dua momen bebas layar untuk mengingat Tuhan."),
            "md_family" to LocalizedMustDo("Hormati & rawat orang tua dan keluarga", "Dengarkan dengan sabar dan bantu secara nyata."),
            "md_giving" to LocalizedMustDo("Berbagi & bantu yang membutuhkan", "Bantu diam-diam tanpa mencari pujian."),
            "md_kind_speech" to LocalizedMustDo("Gunakan bahasa tenang & sopan", "Jaga kesantunan dalam chat dan rapat."),
            "md_clean_wealth" to LocalizedMustDo("Cari rezeki halal & hindari mubazir", "Belanja seimbang dan jangan buang makanan."),
            "md_humility" to LocalizedMustDo("Rendah hati & mudah memaafkan", "Akui kesalahan tanpa alasan defensif."),
            "md_verify" to LocalizedMustDo("Cari ilmu & verifikasi fakta", "Cek kebenaran berita sebelum meneruskannya.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("Mengutamakan ego, gengsi atau pamer", "Contoh: pamer demi validasi atau mengorbankan prinsip.", "Matikan metrik validasi 24 jam dan berbuat baik diam-diam."),
            "ma_deception" to LocalizedMustAvoid("Bohong, penipuan atau manipulasi", "Contoh: memalsukan laporan atau menyembunyikan cacat.", "Koreksi satu pernyataan kurang tepat hari ini."),
            "ma_backbiting" to LocalizedMustAvoid("Ghibah, gosip atau ejekan", "Contoh: membicarakan rekan kerja di grup.", "Bisukan grup gosip dan jaga ucapan."),
            "ma_usury" to LocalizedMustAvoid("Riba atau keuntungan eksploitatif", "Contoh: membebani peminjam terdesak dengan bunga tinggi.", "Pastikan harga dan pinjaman tetap adil."),
            "ma_cheating" to LocalizedMustAvoid("Curang atau menahan hak orang", "Contoh: melebihkan nota atau menunda upah.", "Bayar hak tepat waktu dan audit catatan Anda."),
            "ma_parents_neglect" to LocalizedMustAvoid("Kasar pada orang tua atau memutus silaturahmi", "Contoh: membentak saat stres atau mengabaikan kabar.", "Kirim permintaan maaf atau telepon singkat."),
            "ma_indecency" to LocalizedMustAvoid("Melanggar batas kesopanan digital", "Contoh: tontonan atau pesan tak pantas malam hari.", "Pasang batas aplikasi dan cas ponsel di luar kamar."),
            "ma_intoxicants" to LocalizedMustAvoid("Memabukkan atau kecanduan berbahaya", "Contoh: alkohol, narkoba, atau kebiasaan pelarian merusak.", "Ganti pelarian stres dengan jalan kaki, air, dan doa."),
            "ma_aggression" to LocalizedMustAvoid("Amarah, perundungan atau menyakiti", "Contoh: pesan penuh emosi atau mengintimidasi.", "Tulis draf dulu dan tunggu 15 menit."),
            "ma_waste_envy" to LocalizedMustAvoid("Mubazir, serakah atau iri", "Contoh: membuang makanan atau membandingkan hidup.", "Unfollow 3 akun pemicu iri dan bersedekah."),
            "ma_rumors" to LocalizedMustAvoid("Menyebar rumor tanpa bukti", "Contoh: meneruskan video viral tanpa cek.", "Verifikasi dari dua sumber atau diam."),
            "ma_corruption" to LocalizedMustAvoid("Suap, nepotisme atau khianat amanah", "Contoh: menerima komisi ilegal atau membocorkan rahasia.", "Jaga kerahasiaan dan hindari konflik kepentingan.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "Langkah reset:", prayed = "Selesai", done = "Selesai", slip = "Slip", clear = "Aman", each = "tiap item",
            secPrayers = "Salat Wajib", secAvoid = "Ada larangan yang terlanggar?", secMustDo = "Daftar Kewajiban Harian",
            secFocus = "Aksi Fokus Hari Ini", secRecovery = "Aksi Pemulihan", tapBoundary = "Ketuk hanya jika Anda melanggar batas hari ini",
            resetPlanActive = "Rencana Reset Aktif", resetSub = "Pengurangan poin diterapkan. Fokus hentikan pemicu di bawah.",
            priorityGuardrails = "Batas Prioritas", buildReset = "Buat Rencana Reset", refreshReset = "Perbarui Rencana",
            exitReset = "Keluar Reset", buildingReset = "Menyusun Rencana Reset Qurani Anda...",
            boundariesClear = "Batas terjaga:", adaptFocus = "Sesuaikan Aksi Fokus",
            adaptTitle = "Bagaimana energi Anda hari ini?", adaptSub = "Salat wajib dan batas larangan tetap. Hanya aksi fokus tambahan yang berubah.",
            keepActions = "Pertahankan aksi saat ini", lowDesc = "Langkah inti saat energi rendah.",
            steadyDesc = "Komitmen harian yang seimbang.", energizedDesc = "Langkah fokus untuk dorongan ekstra.",
            preparing = "Menyiapkan checklist Qurani harian Anda...", adjusting = "Menyesuaikan aksi fokus tersisa...",
            resetsLabel = "Reset", resetAtLabel = "reset di", triggersReset = "memicu Rencana Reset", penAbbr = "pen.",
            dykBadge = "Tahukah Anda?", dykNext = "Ayat Berikutnya"
        )
    ),
    AppLanguage.MS to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "Minda", "INTEGRITY" to "Integriti", "FINANCE" to "Kewangan", "SPEECH" to "Pertuturan", "BALANCE" to "Seimbang"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("Subuh", "Fajar", "Mulakan pagi dengan tenang sebelum membuka e-mel atau media sosial."),
            "dhuhr" to LocalizedPrayer("Zohor", "Tengah Hari", "Ambil 10 minit tenang untuk menyegarkan fokus."),
            "asr" to LocalizedPrayer("Asar", "Petang", "Jaga waktu petang ketika letih dan gangguan meningkat."),
            "maghrib" to LocalizedPrayer("Maghrib", "Senja", "Beralih dari kerja kepada keluarga dan kesyukuran."),
            "isha" to LocalizedPrayer("Isyak", "Malam", "Tutup hari dengan jujur dan tenang sebelum tidur.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("Tarik 3 nafas tenang sebelum buka telefon", "Ketenangan menstabilkan fokus sebelum bunyi digital."),
            "t2" to LocalizedTask("Tunaikan satu janji kecil pada diri sendiri", "Komitmen kecil membina keyakinan diri."),
            "t3" to LocalizedTask("Elak tatalan sia-sia dengan menutup aplikasi", "Kurangkan gangguan berbanding memaksa kehendak."),
            "t4" to LocalizedTask("Berhenti 2 saat sebelum balas mesej tegang", "Jeda singkat menukar reaksi kepada jawapan matang."),
            "t5" to LocalizedTask("Tetapkan masa tutup skrin kerja malam ini", "Rehat menjaga ketenangan dan sabar esok.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("Amalkan kejujuran & kebenaran", "Kongsi maklumat tepat tanpa menokok tambah."),
            "md_promises" to LocalizedMustDo("Tepati janji, kontrak & tarikh akhir", "Sempurnakan tepat masa atau maklumkan awal."),
            "md_fairness" to LocalizedMustDo("Bertindak adil & saksama", "Beri penghargaan sepatutnya dan nilai ikut fakta."),
            "md_gratitude" to LocalizedMustDo("Berhenti sejenak untuk zikir & syukur", "Luang dua detik tanpa skrin mengingati Tuhan."),
            "md_family" to LocalizedMustDo("Hormati & jaga ibu bapa dan keluarga", "Dengar dengan sabar dan hulurkan bantuan."),
            "md_giving" to LocalizedMustDo("Memberi & membantu yang memerlukan", "Bantu secara senyap tanpa mengejar pujian."),
            "md_kind_speech" to LocalizedMustDo("Gunakan tutur kata tenang & sopan", "Kekalkan adab dalam mesej dan mesyuarat."),
            "md_clean_wealth" to LocalizedMustDo("Cari rezeki halal & elak pembaziran", "Berbelanja sederhana dan jangan membazir makanan."),
            "md_humility" to LocalizedMustDo("Merendah diri & memaafkan", "Akui kesilapan tanpa alasan defensif."),
            "md_verify" to LocalizedMustDo("Tuntut ilmu & semak kesahihan fakta", "Sahkan berita sebelum menyebarkannya.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("Mengikut ego, riak atau status", "Contoh: menunjuk-nunjuk demi pujian.", "Tutup metrik suka 24 jam dan buat kebaikan secara rahsia."),
            "ma_deception" to LocalizedMustAvoid("Menipu, pemalsuan atau mengelirukan", "Contoh: memalsukan laporan atau menyembunyikan cacat.", "Betulkan satu kenyataan tidak tepat hari ini."),
            "ma_backbiting" to LocalizedMustAvoid("Mengumpat, fitnah atau mengejek", "Contoh: mengutuk rakan dalam kumpulan sembang.", "Senyapkan kumpulan gosip dan jaga lidah."),
            "ma_usury" to LocalizedMustAvoid("Riba atau keuntungan menindas", "Contoh: faedah melampau kepada peminjam terdesak.", "Pastikan urusan harga dan pinjaman sentiasa adil."),
            "ma_cheating" to LocalizedMustAvoid("Menipu atau menahan hak orang", "Contoh: menokok tuntutan atau melengah gaji.", "Lunaskan bayaran tepat masa dengan jujur."),
            "ma_parents_neglect" to LocalizedMustAvoid("Kasar terhadap ibu bapa atau putus hubungan", "Contoh: meninggi suara ketika tertekan.", "Hantar permohonan maaf atau panggilan ringkas."),
            "ma_indecency" to LocalizedMustAvoid("Melanggar batas kesopanan digital", "Contoh: layaran atau mesej tidak wajar waktu malam.", "Hadkan aplikasi dan letak telefon di luar bilik."),
            "ma_intoxicants" to LocalizedMustAvoid("Memabukkan atau ketagihan memudaratkan", "Contoh: arak atau bahan merosakkan pertimbangan.", "Gantikan tekanan dengan berjalan, air dan solat."),
            "ma_aggression" to LocalizedMustAvoid("Marah, buli atau menyakiti orang", "Contoh: mesej beremosi atau menggertak.", "Tulis draf dahulu dan tunggu 15 minit."),
            "ma_waste_envy" to LocalizedMustAvoid("Membazir, tamak atau dengki", "Contoh: membuang makanan atau membandingkan hidup.", "Nyahikut 3 akaun pemicu iri dan bersedekah."),
            "ma_rumors" to LocalizedMustAvoid("Menyebar khabar angin tanpa bukti", "Contoh: kongsi video tular tanpa semakan.", "Sahkan daripada dua sumber atau berdiam diri."),
            "ma_corruption" to LocalizedMustAvoid("Rasuah, pilih kasih atau pecah amanah", "Contoh: komisen haram atau membocorkan rahsia.", "Jaga kerahsiaan dan elak konflik kepentingan.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "Langkah reset:", prayed = "Selesai", done = "Selesai", slip = "Khilaf", clear = "Selamat", each = "setiap satu",
            secPrayers = "Solat Fardu", secAvoid = "Ada larangan yang terlanggar?", secMustDo = "Senarai Wajib Harian",
            secFocus = "Tindakan Fokus Hari Ini", secRecovery = "Tindakan Pemulihan", tapBoundary = "Ketik hanya jika melanggar batas hari ini",
            resetPlanActive = "Pelan Reset Aktif", resetSub = "Tolakan akauntabiliti dikenakan. Fokus hentikan punca di bawah.",
            priorityGuardrails = "Panduan Keutamaan", buildReset = "Bina Pelan Reset", refreshReset = "Kemas Kini Pelan",
            exitReset = "Keluar Reset", buildingReset = "Membina Pelan Reset Qurani anda...",
            boundariesClear = "Batas terjaga:", adaptFocus = "Sesuaikan Tindakan Fokus",
            adaptTitle = "Bagaimana tenaga anda hari ini?", adaptSub = "Solat fardu dan larangan kekal. Hanya tindakan fokus tambahan berubah.",
            keepActions = "Kekalkan tindakan semasa", lowDesc = "Langkah penting ketika tenaga rendah.",
            steadyDesc = "Komitmen harian yang seimbang.", energizedDesc = "Langkah fokus untuk momentum tambahan.",
            preparing = "Menyediakan senarai semak Qurani harian...", adjusting = "Melaraskan baki tindakan fokus...",
            resetsLabel = "Reset", resetAtLabel = "reset pada", triggersReset = "mengaktifkan Pelan Reset", penAbbr = "tolak",
            dykBadge = "Tahukah Anda?", dykNext = "Ayat Seterusnya"
        )
    ),
    AppLanguage.TR to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "Zihin", "INTEGRITY" to "Dürüstlük", "FINANCE" to "Finans", "SPEECH" to "Söz", "BALANCE" to "Denge"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("Sabah", "Şafak", "E-posta ve sosyal medyadan önce güne sükûnetle başlayın."),
            "dhuhr" to LocalizedPrayer("Öğle", "Öğle", "Gün ortasında odaklanmak için 10 dakika sessiz mola verin."),
            "asr" to LocalizedPrayer("İkindi", "İkindi", "Yorgunluk artarken bu duruşu koruyun."),
            "maghrib" to LocalizedPrayer("Akşam", "Gün Batımı", "İşten aileye, dinlenmeye ve şükre geçin."),
            "isha" to LocalizedPrayer("Yatsı", "Gece", "Gece kaydırmadan önce günü huzurla kapatın.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("Telefonu açmadan önce 3 sakin nefes alın", "Sessizlik, dijital gürültüden önce dikkati toplar."),
            "t2" to LocalizedTask("Kendinize verdiğiniz küçük bir sözü tutun", "Küçük sözler öz güveni sessizce inşa eder."),
            "t3" to LocalizedTask("Uygulamayı kapatıp gereksiz kaydırmadan kaçının", "Ortamı sadeleştirmek iradeden daha etkilidir."),
            "t4" to LocalizedTask("Gergin bir mesaja yanıt vermeden 2 saniye durun", "Kısa duraklama tepkiyi bilgece yanıta çevirir."),
            "t5" to LocalizedTask("Bu gece iş ekranlarını kapatma saati belirleyin", "Dinlenme yarının berraklığını ve sabrını korur.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("Dürüstlük ve doğruluğu uygula", "Doğru bilgi paylaş, abartıdan kaçın."),
            "md_promises" to LocalizedMustDo("Sözlere, anlaşmalara ve sürelere uy", "Zamanında teslim et; gecikirse önceden bildir."),
            "md_fairness" to LocalizedMustDo("Adalet ve hakkaniyetle davran", "Emeği teslim et ve tarafsız karar ver."),
            "md_gratitude" to LocalizedMustDo("Zikir ve şükür için durakla", "Ekransız iki sakin anda Allah'ı an ve teşekkür et."),
            "md_family" to LocalizedMustDo("Anne baba ve aileye saygı göster", "Sabırla dinle ve somut destek sun."),
            "md_giving" to LocalizedMustDo("İhtiyaç sahiplerine destek ol", "Gösterişsiz ve sessizce paylaş."),
            "md_kind_speech" to LocalizedMustDo("Sakin ve saygılı bir dil kullan", "Mesaj ve toplantılarda nezaketi koru."),
            "md_clean_wealth" to LocalizedMustDo("Helal kazan ve israftan kaçın", "Dengeli harca ve yiyecek israf etme."),
            "md_humility" to LocalizedMustDo("Tevazu göster ve küçük kusurları affet", "Bahanesiz özür dile ve sakin kal."),
            "md_verify" to LocalizedMustDo("Bilgi edin ve haberleri doğrula", "Paylaşmadan önce bilginin doğruluğunu teyit et.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("Kibir, şöhret ve gösteriş tutkusu", "Örnek: beğeni uğruna ilkeden ödün vermek.", "24 saat beğeni metriklerini kapat ve gizlice iyilik yap."),
            "ma_deception" to LocalizedMustAvoid("Yalan, hile ve yanıltma", "Örnek: rapor çarpıtmak veya hatayı gizlemek.", "Bugün yanlış bir ifadeyi doğrudan düzelt."),
            "ma_backbiting" to LocalizedMustAvoid("Gıybet, dedikodu ve alay", "Örnek: gruplarda arkadaş çekiştirmek.", "Dedikodu grubunu sessize al."),
            "ma_usury" to LocalizedMustAvoid("Tefecilik ve sömürücü kazanç", "Örnek: dardakine ağır faiz yüklemek.", "Fiyat ve borç koşullarını adil tut."),
            "ma_cheating" to LocalizedMustAvoid("Haksız kazanç veya ücret gaspı", "Örnek: şişirilmiş masraf veya geciken ödeme.", "Borçlarını hemen öde ve kayıtlarını kontrol et."),
            "ma_parents_neglect" to LocalizedMustAvoid("Anne babaya sertlik veya kopukluk", "Örnek: stresle çıkışmak veya aramayı ertelemek.", "Bugün içten bir özür veya kısa bir arama yap."),
            "ma_indecency" to LocalizedMustAvoid("Dijital haya sınırlarını aşmak", "Örnek: gece uygunsuz içerik veya mesajlar.", "Uygulama sınırı koy ve telefonu yatak odasından çıkar."),
            "ma_intoxicants" to LocalizedMustAvoid("Sarhoş edici ve uyuşturucu maddeler", "Örnek: aklı örten alışkanlıklar.", "Stres anında yürüyüş, su ve namaza yönel."),
            "ma_aggression" to LocalizedMustAvoid("Öfke, zorbalık ve zarar verme", "Örnek: öfkeli mesajlar veya gözdağı.", "Cevabı notlara yaz ve 15 dakika bekle."),
            "ma_waste_envy" to LocalizedMustAvoid("İsraf, açgözlülük ve kıskançlık", "Örnek: yiyecek atmak veya sürekli kıyaslamak.", "Kıyas tetikleyen 3 hesabı takipten çıkar."),
            "ma_rumors" to LocalizedMustAvoid("Doğrulanmamış söylenti yaymak", "Örnek: kontrolsüz viral video paylaşmak.", "İki kaynaktan doğrula ya da sus."),
            "ma_corruption" to LocalizedMustAvoid("Rüşvet, kayırma ve güveni kırmak", "Örnek: haksız komisyon veya sır sızdırmak.", "Mahremiyeti koru ve çıkar çatışmasından çekil.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "Toparlanma adımı:", prayed = "Kılındı", done = "Tamam", slip = "İhlal", clear = "Temiz", each = "her biri",
            secPrayers = "Farz Namazlar", secAvoid = "Herhangi bir yasak aşıldı mı?", secMustDo = "Günlük Görevler",
            secFocus = "Bugünün Odak Adımları", secRecovery = "Toparlanma Adımları", tapBoundary = "Yalnızca bugün bir sınır aşıldıysa dokunun",
            resetPlanActive = "Yenilenme Planı Aktif", resetSub = "Sorumluluk kesintisi uygulandı. Aşağıdaki tetikleyicileri durdurmaya odaklanın.",
            priorityGuardrails = "Öncelikli Sınırlar", buildReset = "Yenilenme Planı Oluştur", refreshReset = "Planı Yenile",
            exitReset = "Plandan Çık", buildingReset = "Kurani Yenilenme Planınız hazırlanıyor...",
            boundariesClear = "Korunan sınırlar:", adaptFocus = "Odak Adımlarını Uyarla",
            adaptTitle = "Bugün enerjiniz nasıl?", adaptSub = "Namazlar ve sınırlar sabittir. Yalnızca ek odak adımları uyarlanır.",
            keepActions = "Mevcut adımları koru", lowDesc = "Düşük enerjide temel adımlar.",
            steadyDesc = "Dengeli günlük taahhütler.", energizedDesc = "Ekstra ivme için odak adımları.",
            preparing = "Günlük Kurani listeniz hazırlanıyor...", adjusting = "Kalan odak adımları ayarlanıyor...",
            resetsLabel = "Yenilenme", resetAtLabel = "yenilenme sınırı", triggersReset = "planı başlatır", penAbbr = "kesinti",
            dykBadge = "Biliyor muydunuz?", dykNext = "Sonraki Ayet"
        )
    ),
    AppLanguage.PS to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "ذهن", "INTEGRITY" to "امانت", "FINANCE" to "مال", "SPEECH" to "خبرې", "BALANCE" to "توازن"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("سهار", "سباوون", "د ایمیل او ټولنیزو رسنیو نه مخکې ورځ په ارام پیل کړئ."),
            "dhuhr" to LocalizedPrayer("ماسپښین", "غرمه", "د تمرکز د سمون لپاره ۱۰ دقیقې ارام وقف واخلئ."),
            "asr" to LocalizedPrayer("مازیګر", "مازیګر", "د ستړیا پر مهال دا وقفه وساتئ."),
            "maghrib" to LocalizedPrayer("ماښام", "لمر لوېدل", "له کاره کورنۍ او شکر ته راوګرځئ."),
            "isha" to LocalizedPrayer("ماسخوتن", "شپه", "د شپې له سکرول مخکې ورځ په ارام پای ته ورسوئ.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("له موبایل خلاصولو مخکې ۳ ارام ساه واخلئ", "چوپتیا د ډیجیټل شور نه مخکې ذهن اراموي."),
            "t2" to LocalizedTask("له ځان سره کړې یوه وړه ژمنه پوره کړئ", "وړې ژمنې پر ځان باور جوړوي."),
            "t3" to LocalizedTask("اپ بند کړئ او له بې‌هدفه سکرول ډډه وکړئ", "چاپېریال سمول له یوازې ارادې غوره دی."),
            "t4" to LocalizedTask("سخت پیغام ته له ځواب مخکې ۲ ثانیې تم شئ", "لنډه وقفه غبرګون پر هوښیار ځواب بدلوي."),
            "t5" to LocalizedTask("نن شپه د کار د سکرین بندولو وخت وټاکئ", "آرام د سبا صبر او روښانتیا ساتي.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("رښتینولي او امانتداري", "سم معلومات ورکړئ او مبالغه مه کوئ."),
            "md_promises" to LocalizedMustDo("د ژمنو او وختونو ساتنه", "کار په خپل وخت پوره کړئ یا مخکې خبر ورکړئ."),
            "md_fairness" to LocalizedMustDo("عدل او انصاف", "د حق خاوند ته حق ورکړئ او بې‌طرفه اوسئ."),
            "md_gratitude" to LocalizedMustDo("د ذکر او شکر وقفه", "دوه دقیقې بې سکرینه د خدای ذکر او شکر وکړئ."),
            "md_family" to LocalizedMustDo("د مور او پلار او کورنۍ درناوی", "په حوصله غوږ ونیسئ او مرسته وکړئ."),
            "md_giving" to LocalizedMustDo("مرسته او خیرات", "په پټه او بې ریا له اړو سره مرسته وکړئ."),
            "md_kind_speech" to LocalizedMustDo("نرمې او درنې خبرې", "په پیغامونو او غونډو کې ادب وساتئ."),
            "md_clean_wealth" to LocalizedMustDo("حلال رزق او له اسراف ډډه", "منځلاری لګښت وکړئ او خواړه مه ضایع کوئ."),
            "md_humility" to LocalizedMustDo("عاجزي او بښنه", "تېروتنه بې بهانې ومنئ او ارام پاتې شئ."),
            "md_verify" to LocalizedMustDo("علم او د خبر تصدیق", "د خپرولو نه مخکې معلومات وګورئ.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("تکبر او ځان ښودنه", "بېلګه: د خوښۍ لپاره اصول پرېښودل.", "۲۴ ساعته د ښودنې شمېرې بندې کړئ."),
            "ma_deception" to LocalizedMustAvoid("دروغ، دوکه او غولونه", "بېلګه: غلط راپور یا عیب پټول.", "نن یوه غلطه خبره مستقیمه سمه کړئ."),
            "ma_backbiting" to LocalizedMustAvoid("غیبت او مسخرې", "بېلګه: په ګروپونو کې د بل بد ویل.", "د غیبت ګروپ غلی کړئ."),
            "ma_usury" to LocalizedMustAvoid("سود یا ظالمانه ګټه", "بېلګه: پر اړ کس زیات سود.", "خپل شرایط عادلانه وساتئ."),
            "ma_cheating" to LocalizedMustAvoid("خیانت یا د حق خوړل", "بېلګه: د مزد ځنډول یا غلط حساب.", "حقونه ژر ورکړئ."),
            "ma_parents_neglect" to LocalizedMustAvoid("له والدینو سره سختي", "بېلګه: په فشار کې غوسه یا بې‌پروايي.", "نن بښنه وغواړئ یا اړیکه ونیسئ."),
            "ma_indecency" to LocalizedMustAvoid("د ډیجیټل حیا ماتول", "بېلګه: د شپې نامناسب لیدل یا پیغامونه.", "موبایل له خونې بهر چارج ته کېږدئ."),
            "ma_intoxicants" to LocalizedMustAvoid("نشه یي توکي", "بېلګه: هغه څه چې عقل خرابوي.", "د فشار پر مهال پلی تګ او لمونځ وکړئ."),
            "ma_aggression" to LocalizedMustAvoid("غوسه او زیان رسول", "بېلګه: غوسه ناک پیغامونه.", "ځواب په نوټ کې ولیکئ او ۱۵ دقیقې صبر وکړئ."),
            "ma_waste_envy" to LocalizedMustAvoid("اسراف، حرص او حسد", "بېلګه: خواړه غورځول یا پرتله کول.", "۳ د حسد اکاونټونه بند کړئ او صدقه ورکړئ."),
            "ma_rumors" to LocalizedMustAvoid("بې‌اساسه اوازې خپرول", "بېلګه: بې تصدیقه ویډیو استول.", "له دوو سرچینو تصدیق کړئ یا چوپ اوسئ."),
            "ma_corruption" to LocalizedMustAvoid("رشوت او بې‌امانتي", "بېلګه: راز افشا کول یا حرام کمیشن.", "رازونه وساتئ او له ګټو ټکره لرې شئ.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "د سمون ګام:", prayed = "وشو", done = "بشپړ", slip = "تېروتنه", clear = "روغ", each = "هر یو",
            secPrayers = "فرض لمونځونه", secAvoid = "آیا کوم منع حد مات شوی؟", secMustDo = "ورځني واجبات",
            secFocus = "د نن تمرکز کارونه", secRecovery = "د رغونې کارونه", tapBoundary = "یوازې هغه وخت کلیک وکړئ چې حد مات شي",
            resetPlanActive = "د سمون پلان فعال دی", resetSub = "د محاسبې کموالی پلی شو. پر لاندې لاملونو تمرکز وکړئ.",
            priorityGuardrails = "لومړیتوب لرونکي حدونه", buildReset = "د سمون پلان جوړ کړئ", refreshReset = "پلان تازه کړئ",
            exitReset = "له سمون ووځئ", buildingReset = "ستاسو قرآني سمون پلان جوړېږي...",
            boundariesClear = "ساتل شوي حدونه:", adaptFocus = "تمرکز کارونه برابر کړئ",
            adaptTitle = "نن ستاسو ځواک څنګه دی؟", adaptSub = "لمونځونه او حدونه ثابت پاتې کېږي.",
            keepActions = "اوسني کارونه وساتئ", lowDesc = "د کم ځواک لپاره اړین ګامونه.",
            steadyDesc = "متوازن ورځني کارونه.", energizedDesc = "د زیاتې هڅې لپاره کارونه.",
            preparing = "ستاسو قرآني لېست چمتو کېږي...", adjusting = "پاتې کارونه سمېږي...",
            resetsLabel = "سمونونه", resetAtLabel = "سمون پر", triggersReset = "پلان فعالوي", penAbbr = "کمښت",
            dykBadge = "آیا پوهېږئ؟", dykNext = "بل آیت"
        )
    ),
    AppLanguage.UZ to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "Ong", "INTEGRITY" to "Halollik", "FINANCE" to "Moliya", "SPEECH" to "Nutq", "BALANCE" to "Muvozanat"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("Bomdod", "Tong", "Email yoki ijtimoiy tarmoqlardan oldin kunni xotirjam boshlang."),
            "dhuhr" to LocalizedPrayer("Peshin", "Tushlik", "Ish oʻrtasida diqqatni tiklash uchun 10 daqiqa sokin tanaffus oling."),
            "asr" to LocalizedPrayer("Asr", "Tushdan keyin", "Charchoq ortganda bu tanaffusni asrang."),
            "maghrib" to LocalizedPrayer("Shom", "Quyosh botishi", "Ishdan oila, dam olish va shukronalikka qayting."),
            "isha" to LocalizedPrayer("Xufton", "Tun", "Tungi skrollingdan oldin kunni tinch yakunlang.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("Telefonni ochishdan oldin 3 xotirjam nafas oling", "Sukunat raqamli shovqindan oldin diqqatni jamlaydi."),
            "t2" to LocalizedTask("Oʻzingizga bergan bitta kichik vaʼdani bajaring", "Kichik vaʼdalar ishonchni mustahkamlaydi."),
            "t3" to LocalizedTask("Ilovani yopib keraksiz skrollingdan saqlaning", "Chalgʻituvchini kamaytirish irodadan samaraliroq."),
            "t4" to LocalizedTask("Keskin xabarga javob berishdan oldin 2 soniya kuting", "Qisqa pauza reaktsiyani dono javobga aylantiradi."),
            "t5" to LocalizedTask("Bugun tunda ish ekranlarini yopish vaqtini belgilang", "Dam olish ertangi sabr va ravshanlikni asraydi.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("Rostgoʻylik va halollik", "Toʻgʻri maʼlumot bering va mubolagʻa qilmang."),
            "md_promises" to LocalizedMustDo("Vaʼda va muddatlarga amal qilish", "Ishni vaqtida topshiring yoki oldindan xabar bering."),
            "md_fairness" to LocalizedMustDo("Adolat va insof", "Hamkasblar mehnatini tan oling va xolis boʻling."),
            "md_gratitude" to LocalizedMustDo("Zikr va shukrona tanaffusi", "Ekransiz ikki daqiqa Allohni eslang va minnatdor boʻling."),
            "md_family" to LocalizedMustDo("Ota-ona va oilaga gʻamxoʻrlik", "Sabr bilan tinglang va amaliy yordam bering."),
            "md_giving" to LocalizedMustDo("Muhtojlarga yordam berish", "Koʻz-koʻz qilmasdan jimgina yordam qiling."),
            "md_kind_speech" to LocalizedMustDo("Xotirjam va hurmatli nutq", "Xabar va uchrashuvlarda odobni saqlang."),
            "md_clean_wealth" to LocalizedMustDo("Halol daromad va isrofdan tiyilish", "Meʼyorida sarflang va ovqatni isrof qilmang."),
            "md_humility" to LocalizedMustDo("Kamtarlik va kechirimlilik", "Xatoni bahonasiz tan oling va xotirjam qoling."),
            "md_verify" to LocalizedMustDo("Ilm olish va dalillarni tekshirish", "Ulashishdan oldin yangilikning toʻgʻriligini tekshiring.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("Kibr, shuhratparastlik va koʻz-koʻz qilish", "Misol: layklar uchun qadriyatlardan voz kechish.", "24 soat maqtov koʻrsatkichlarini yoping."),
            "ma_deception" to LocalizedMustAvoid("Yolgʻon, firibgarlik va chalgʻitish", "Misol: hisobotni soxtalashtirish yoki aybni yashirish.", "Bugun bitta notoʻgʻri gapni toʻgʻrilang."),
            "ma_backbiting" to LocalizedMustAvoid("Gʻiybat, mish-mish va mazax", "Misol: guruhda hamkasbni yomonlash.", "Gʻiybat guruhini ovozsiz qiling."),
            "ma_usury" to LocalizedMustAvoid("Sudxoʻrlik va adolatsiz foyda", "Misol: muhtoj qarz oluvchiga ogʻir foiz qoʻyish.", "Narx va shartlarni adolatli saqlang."),
            "ma_cheating" to LocalizedMustAvoid("Aldov yoki haqni ushlab qolish", "Misol: xarajatni oshirish yoki maoshni kechiktirish.", "Qarzlarni oʻz vaqtida toʻlang."),
            "ma_parents_neglect" to LocalizedMustAvoid("Ota-onaga qoʻpollik yoki uzilish", "Misol: stressda baqirish yoki eʼtiborsizlik.", "Bugun uzr soʻrang yoki qisqa qoʻngʻiroq qiling."),
            "ma_indecency" to LocalizedMustAvoid("Raqamli hayo chegarasini buzish", "Misol: kechasi nomaqbul koʻrish yoki xabarlar.", "Ilova limitini yoqing va telefonni xonadan tashqarida qoldiring."),
            "ma_intoxicants" to LocalizedMustAvoid("Mast qiluvchi moddalar", "Misol: aqlni xiralashtiradigan odatlar.", "Stressni sayr, suv va namoz bilan almashtiring."),
            "ma_aggression" to LocalizedMustAvoid("Gʻazab, bezorilik va zarar", "Misol: jahldor xabarlar yoki qoʻrqitish.", "Javobni qoralamaga yozib 15 daqiqa kuting."),
            "ma_waste_envy" to LocalizedMustAvoid("Isrof, ochkoʻzlik va hasad", "Misol: ovqat tashlash yoki doimiy taqqoslash.", "3 ta taqqoslash akkauntini kuzatishdan chiqing."),
            "ma_rumors" to LocalizedMustAvoid("Tekshirilmagan mish-mish tarqatish", "Misol: tekshirmasdan viral video ulashish.", "Ikki manbadan tekshiring yoki jim turing."),
            "ma_corruption" to LocalizedMustAvoid("Poraxoʻrlik va omonatga xiyonat", "Misol: noqonuniy komissiya yoki sirni oshkor qilish.", "Maxfiylikni asrang va manfaatlar toʻqnashuvidan chetlaning.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "Tiklash qadami:", prayed = "Oʻqildi", done = "Bajarildi", slip = "Xato", clear = "Toza", each = "har biri",
            secPrayers = "Farz namozlar", secAvoid = "Biror taqiq buzildimi?", secMustDo = "Kundalik majburiyatlar",
            secFocus = "Bugungi asosiy vazifalar", secRecovery = "Tiklash vazifalari", tapBoundary = "Faqat bugun chegara buzilganda bosing",
            resetPlanActive = "Tiklash rejasi faol", resetSub = "Chegirma qoʻllandi. Quyidagi sabablarni toʻxtatishga eʼtibor bering.",
            priorityGuardrails = "Ustuvor chegaralar", buildReset = "Tiklash rejasini tuzish", refreshReset = "Rejani yangilash",
            exitReset = "Tiklashdan chiqish", buildingReset = "Qurʼoniy tiklash rejangiz tayyorlanmoqda...",
            boundariesClear = "Saqlangan chegaralar:", adaptFocus = "Vazifalarni moslash",
            adaptTitle = "Bugun quvvatingiz qanday?", adaptSub = "Namoz va chegaralar oʻzgarmaydi.",
            keepActions = "Joriy vazifalarni saqlash", lowDesc = "Kam quvvatli kun uchun asosiy qadamlar.",
            steadyDesc = "Muvozanatli kundalik vazifalar.", energizedDesc = "Qoʻshimcha surʼat uchun qadamlar.",
            preparing = "Kundalik Qurʼoniy roʻyxat tayyorlanmoqda...", adjusting = "Qolgan vazifalar moslanmoqda...",
            resetsLabel = "Tiklash", resetAtLabel = "tiklash chegarasi", triggersReset = "rejani yoqadi", penAbbr = "jar.",
            dykBadge = "Bilasizmi?", dykNext = "Keyingi oyat"
        )
    )
)
