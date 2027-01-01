package com.example.data

internal val LEARN_MORE_RAMADAN: List<ItemGuide> = listOf(
    ItemGuide(
        id = "rm_suhoor",
        category = GuideCategory.RAMADAN_SIYAM,
        arabicTitle = "السُّحُور",
        title = "Pre-Dawn Meal (Suhoor) & Intention",
        subtitle = "Beginning the fast nourished, calm, and clearly aligned with dawn.",
        overview = "The Quran sets the clear dawn boundary for fasting: eat and drink until the white thread of dawn becomes distinct from the black thread of night. Waking peacefully for Suhoor supports physical steadiness throughout work or study and anchors the day's fast in conscious intention rather than groggy rushing.",
        verses = listOf(
            GuideVerse(
                arabic = "وَكُلُوا وَاشْرَبُوا حَتَّىٰ يَتَبَيَّنَ لَكُمُ الْخَيْطُ الْأَبْيَضُ مِنَ الْخَيْطِ الْأَسْوَدِ مِنَ الْفَجْرِ",
                translation = "And eat and drink until the white thread of dawn becomes distinct to you from the black thread of night.",
                ref = "Surah Al-Baqarah 2:187",
                lesson = "The Quran provides a simple, clear, mercy-filled dawn boundary for every region."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Nutrition & Workday Energy",
                title = "Skipping water or eating only sugary food",
                detail = "Heavy fried or sugary meals spike blood sugar and cause severe afternoon fatigue.",
                response = "Favor slow energy (oats, eggs, yogurt, dates, fruit) and steady hydration across the evening."
            ),
            GuideScenario(
                context = "Sleep Schedule",
                title = "Staying awake all night instead of resting",
                detail = "All-night scrolling before Suhoor leaves you irritable and unproductive at work.",
                response = "Sleep early enough for real rest, wake calmly 20–30 minutes before Fajr, eat lightly, and pray dawn on time."
            )
        ),
        practicalSteps = listOf(
            "Prep Suhoor staples the night before so mornings stay quiet and unhurried.",
            "Hydrate gradually between sunset and dawn instead of chugging all at once.",
            "State a calm, sincere intention for today's fast right before Fajr."
        )
    ),
    ItemGuide(
        id = "rm_fast",
        category = GuideCategory.RAMADAN_SIYAM,
        arabicTitle = "الصِّيَام",
        title = "Observe Today's Fast (Siyam) With Patience",
        subtitle = "Training mindful restraint and God-consciousness from dawn to sunset.",
        overview = "Surah Al-Baqarah states the core purpose of fasting plainly: so that you may grow in mindfulness and self-restraint (taqwa). Abstaining from food, drink, and intimacy from dawn until nightfall reminds us that impulses do not own us — strengthening patience, empathy for the hungry, and gratitude for everyday blessings.",
        verses = listOf(
            GuideVerse(
                arabic = "كُتِبَ عَلَيْكُمُ الصِّيَامُ كَمَا كُتِبَ عَلَى الَّذِينَ مِن قَبْلِكُمْ لَعَلَّكُمْ تَتَّقُونَ",
                translation = "Fasting is prescribed for you as it was prescribed for those before you, so that you may attain mindfulness (taqwa).",
                ref = "Surah Al-Baqarah 2:183",
                lesson = "The true measure of fasting is mindful self-mastery — not merely hunger."
            ),
            GuideVerse(
                arabic = "وَأَن تَصُومُوا خَيْرٌ لَّكُمْ إِن كُنتُمْ تَعْلَمُونَ",
                translation = "And to fast is best for you, if only you knew.",
                ref = "Surah Al-Baqarah 2:184",
                lesson = "Fasting brings deep physical, mental, and spiritual renewal."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Workplace & Commute",
                title = "Coworkers eating or scheduling lunch meetings",
                detail = "Hunger makes minor annoyances feel sharper than usual.",
                response = "Stay warm and low-key about fasting; use lunch breaks for quiet rest, light reading, or Dhuhr."
            ),
            GuideScenario(
                context = "Heavy Schedules",
                title = "Feeling energy drop mid-afternoon",
                detail = "Trying to run at 100% caffeine speed creates frustration.",
                response = "Front-load deep analytical work to morning hours and shift lighter admin tasks to late afternoon."
            )
        ),
        practicalSteps = listOf(
            "Plan your toughest tasks earlier in the day when clarity is highest.",
            "Take a brief quiet break at Dhuhr and Asr to keep mood steady.",
            "Let hunger remind you quietly of those who face scarcity year-round."
        )
    ),
    ItemGuide(
        id = "rm_iftar",
        category = GuideCategory.RAMADAN_SIYAM,
        arabicTitle = "الْإِفْطَار",
        title = "Break Fast at Sunset With Gratitude & Moderation",
        subtitle = "Completing the fast at nightfall without excess or food waste.",
        overview = "The Quran completes the fasting window at nightfall (al-layl) and reminds believers everywhere to eat and drink gratefully without excess. Breaking the fast calmly restores energy for evening prayer and family warmth instead of leaving you heavy and sluggish.",
        verses = listOf(
            GuideVerse(
                arabic = "ثُمَّ أَتِمُّوا الصِّيَامَ إِلَى اللَّيْلِ",
                translation = "Then complete the fast until nightfall.",
                ref = "Surah Al-Baqarah 2:187",
                lesson = "Break the fast simply and gratefully when the day's light closes."
            ),
            GuideVerse(
                arabic = "وَكُلُوا وَاشْرَبُوا وَلَا تُسْرِفُوا ۚ إِنَّهُ لَا يُحِبُّ الْمُسْرِفِينَ",
                translation = "Eat and drink, but do not be excessive. Indeed, He does not love those who commit excess.",
                ref = "Surah Al-A'raf 7:31",
                lesson = "Moderation honors both your health and the blessings on the table."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Family Feasts & Buffets",
                title = "Cooking double what anyone can eat",
                detail = "Lavish spreads often result in overeating and discarded food.",
                response = "Serve modest, nourishing plates; save extra portions cleanly for Suhoor or share with neighbors."
            ),
            GuideScenario(
                context = "Rushing Through Sunset",
                title = "Eating straight off delivery bags while scrolling",
                detail = "Mindless eating misses the peaceful spiritual pause of sunset.",
                response = "Pause 30 seconds with water and a simple meal in quiet thanks before evening chatter begins."
            )
        ),
        practicalSteps = listOf(
            "Open iftar gently with water and a light bite before a balanced dinner.",
            "Pause screens for the first 15 minutes of sunset mealtime.",
            "Portion thoughtfully so zero edible food goes to waste."
        )
    ),
    ItemGuide(
        id = "rm_exemption",
        category = GuideCategory.RAMADAN_SIYAM,
        arabicTitle = "الرُّخْصَةُ وَالرَّحْمَة",
        title = "Honor Quranic Mercy Exemptions Honestly",
        subtitle = "God intends ease for you, not hardship — take valid exemptions without guilt.",
        overview = "Ramadan in the Quran is grounded in deep mercy. Whoever is ill, traveling, or facing genuine health strain is explicitly granted permission to defer fasting and make up an equal number of days later — and those facing lasting inability are offered the merciful alternative of feeding someone in need. Honoring your body's real limits is obedience, not weakness.",
        verses = listOf(
            GuideVerse(
                arabic = "فَمَن كَانَ مِنكُم مَّرِيضًا أَوْ عَلَىٰ سَفَرٍ فَعِدَّةٌ مِّنْ أَيَّامٍ أُخَرَ",
                translation = "So whoever among you is ill or on a journey — then an equal number of other days.",
                ref = "Surah Al-Baqarah 2:184",
                lesson = "Illness and travel carry an explicit Quranic concession meant to be honored calmly."
            ),
            GuideVerse(
                arabic = "يُرِيدُ اللَّهُ بِكُمُ الْيُسْرَ وَلَا يُرِيدُ بِكُمُ الْعُسْرَ",
                translation = "God intends for you ease and does not intend for you hardship.",
                ref = "Surah Al-Baqarah 2:185",
                lesson = "Harming your health to prove endurance misunderstands the mercy of fasting."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Chronic Illness & Medication",
                title = "Feeling guilty for taking prescribed doses",
                detail = "Social pressure sometimes pushes unwell people to endanger themselves.",
                response = "Follow your doctor's sound medical guidance calmly and honor the feeding option (fidyah) when fasting is unsafe."
            ),
            GuideScenario(
                context = "Long-Distance Travel",
                title = "Exhausting flights across time zones",
                detail = "Severe dehydration during travel adds unnecessary danger and strain.",
                response = "Use the concession peacefully and quietly track missed days in a note so you can restore them easily later."
            )
        ),
        practicalSteps = listOf(
            "Check with a trusted physician if managing diabetes, pregnancy, or vital medications.",
            "Keep a simple note of any deferred days — zero shame, just clear follow-through.",
            "Stay spiritually connected through Quran reading, prayer, kindness, and feeding others."
        )
    ),
    ItemGuide(
        id = "rm_quran",
        category = GuideCategory.RAMADAN_QURAN,
        arabicTitle = "تَدَبُّرُ الْقُرْآنِ",
        title = "Read & Reflect on the Quran (Tadabbur)",
        subtitle = "Ramadan is the month the Quran was revealed — read slowly to understand and live it.",
        overview = "The Quran introduces Ramadan specifically as the month of revelation — a clear guidance for all humanity. Rather than racing blindly through pages for speed alone, reading even one page slowly with meaning in a language you deeply understand transforms how you speak, work, spend, and forgive.",
        verses = listOf(
            GuideVerse(
                arabic = "شَهْرُ رَمَضَانَ الَّذِي أُنزِلَ فِيهِ الْقُرْآنُ هُدًى لِّلنَّاسِ",
                translation = "The month of Ramadan in which was revealed the Quran, a guidance for mankind.",
                ref = "Surah Al-Baqarah 2:185",
                lesson = "Ramadan centers directly around reconnecting with the Quran's message."
            ),
            GuideVerse(
                arabic = "كِتَابٌ أَنزَلْنَاهُ إِلَيْكَ مُبَارَكٌ لِّيَدَّبَّرُوا آيَاتِهِ وَلِيَتَذَكَّرَ أُولُو الْأَلْبَابِ",
                translation = "A blessed Book We have revealed to you, that they may reflect deeply upon its verses.",
                ref = "Surah Sad 38:29",
                lesson = "Thoughtful reflection (tadabbur) is the very reason the Quran was revealed."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Busy Routine",
                title = "Thinking you need a full hour to read",
                detail = "Waiting for big free blocks often ends with zero reading all day.",
                response = "Read 10 calm verses with translation right after Fajr or Dhuhr and write one practical takeaway."
            ),
            GuideScenario(
                context = "Speed Reading vs Understanding",
                title = "Finishing chapters without recalling a single lesson",
                detail = "Rushing through words alone misses the guidance meant for your actual life.",
                response = "Pair any Arabic recitation with a clear translation in your native language every single day."
            )
        ),
        practicalSteps = listOf(
            "Set a modest, consistent daily reading slot (even 10 minutes).",
            "Write one short sentence: 'What is this passage asking me to practice or drop today?'",
            "Re-read confusing verses gently in context instead of relying on isolated quotes."
        )
    ),
    ItemGuide(
        id = "rm_night_prayer",
        category = GuideCategory.RAMADAN_QURAN,
        arabicTitle = "قِيَامُ اللَّيْلِ",
        title = "Stand in Quiet Night Prayer & Remembrance",
        subtitle = "Trading late-night scrolling for calm recitation and honest conversation with God.",
        overview = "The stillness of night offers rare freedom from notifications, noise, and performance. Surah Al-Muzzammil invites standing briefly at night with measured Quran recitation — building inner resilience that carries calmly into daytime challenges.",
        verses = listOf(
            GuideVerse(
                arabic = "قُمِ اللَّيْلَ إِلَّا قَلِيلًا ۝ ... وَرَتِّلِ الْقُرْآنَ تَرْتِيلًا",
                translation = "Arise to pray in the night except a little — and recite the Quran with measured recitation.",
                ref = "Surah Al-Muzzammil 73:2-4",
                lesson = "Unrushed, modest night prayer feeds the heart more than exhausted marathons."
            ),
            GuideVerse(
                arabic = "وَمِنَ اللَّيْلِ فَتَهَجَّدْ بِهِ نَافِلَةً لَّكَ",
                translation = "And from part of the night, rise in additional prayer with it.",
                ref = "Surah Al-Isra 17:79",
                lesson = "Quiet night moments invite sincere reflection and renewed strength."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Late Evening Habits",
                title = "Replacing quiet nights with streaming binges",
                detail = "Ramadan nights easily turn into late-night entertainment until exhaustion hits.",
                response = "Trade even 15 minutes of screen time for calm standing prayer and personal supplication."
            ),
            GuideScenario(
                context = "Solo or Quiet Homes",
                title = "Preferring peaceful private prayer over crowds",
                detail = "Night prayer does not require long crowds or loud display.",
                response = "Pray calmly at home at a length that stays sincere, focused, and sustainable."
            )
        ),
        practicalSteps = listOf(
            "Choose a sustainable 10–20 minute quiet window after Isha or right before Suhoor.",
            "Recite slowly — fewer verses felt deeply outweigh rushed repetition.",
            "Speak honestly to God in your own language about worries, gratitude, and goals."
        )
    ),
    ItemGuide(
        id = "rm_guard_speech",
        category = GuideCategory.RAMADAN_SIYAM,
        arabicTitle = "حِفْظُ اللِّسَان",
        title = "Guard Tongue, Temper & Feeds While Fasting",
        subtitle = "Letting physical hunger soften your patience everywhere you speak and scroll.",
        overview = "A fast that restrains only the stomach while letting gossip, sarcasm, anger, and toxic feeds run wild misses Ramadan's heart. Guarding speech, eyes, and digital habits lets the physical discipline of fasting refine your entire character.",
        verses = listOf(
            GuideVerse(
                arabic = "وَقُل لِّعِبَادِي يَقُولُوا الَّتِي هِيَ أَحْسَنُ",
                translation = "And tell My servants to say that which is best.",
                ref = "Surah Al-Isra 17:53",
                lesson = "Kind, measured speech keeps peace even when nerves feel thin."
            ),
            GuideVerse(
                arabic = "وَلَا يَغْتَب بَّعْضُكُم بَعْضًا",
                translation = "And do not backbite one another.",
                ref = "Surah Al-Hujurat 49:12",
                lesson = "Fasting includes protecting absent people's dignity."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Hunger Irritability",
                title = "Snapping at coworkers or family before sunset",
                detail = "Low blood sugar lowers patience right before iftar.",
                response = "Acknowledge fatigue early, step back quietly, and use shorter gentler sentences."
            ),
            GuideScenario(
                context = "Digital Fasting",
                title = "Scrolling outrage threads while waiting for sunset",
                detail = "Passing fasting hours in arguments drains calm faster than thirst.",
                response = "Mute noisy social feeds during the final hour before iftar and switch to stillness or Quran."
            )
        ),
        practicalSteps = listOf(
            "Fast from complaining, gossip, and pointless debates alongside food.",
            "Before sending any tense message, ask: 'Would I send this at peace?'",
            "Give yourself grace and apologize gently if impatience slips out."
        )
    ),
    ItemGuide(
        id = "rm_qadr",
        category = GuideCategory.RAMADAN_QURAN,
        arabicTitle = "لَيْلَةُ الْقَدْر",
        title = "Seek Laylatul Qadr With Focused Sincerity",
        subtitle = "Honoring the night of revelation better than a thousand months.",
        overview = "Surah Al-Qadr celebrates the blessed night in which the Quran descended — a night of unmatched peace until dawn, worth more than a thousand months. Rather than guessing obsessively or performing for display, simplify life during the final nights of Ramadan and meet God with sincere reflection, prayer, and mercy.",
        verses = listOf(
            GuideVerse(
                arabic = "لَيْلَةُ الْقَدْرِ خَيْرٌ مِّنْ أَلْفِ شَهْرٍ",
                translation = "The Night of Decree is better than a thousand months.",
                ref = "Surah Al-Qadr 97:3",
                lesson = "One sincere night of clarity and renewal outweighs decades of drift."
            ),
            GuideVerse(
                arabic = "سَلَامٌ هِيَ حَتَّىٰ مَطْلَعِ الْفَجْرِ",
                translation = "Peace it is until the emergence of dawn.",
                ref = "Surah Al-Qadr 97:5",
                lesson = "Seek stillness, forgiveness, and heartfelt peace rather than anxious noise."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Final-Days Rush",
                title = "Letting shopping and errands swallow the last nights",
                detail = "Late mall trips and holiday prep often overshadow the calmest spiritual stretch of the year.",
                response = "Finish practical errands early whenever possible so your final evenings stay uncluttered."
            ),
            GuideScenario(
                context = "Caregivers & Workers",
                title = "Feeling sad you can't stay up all night",
                detail = "Parents, nurses, and busy workers still hold deep sincerity.",
                response = "Dedicate even 15 deeply focused, phone-free minutes of prayer, forgiveness, and gratitude."
            )
        ),
        practicalSteps = listOf(
            "Clear optional evening plans and turn off noisy notifications.",
            "Settle unresolved grudges by forgiving sincerely from the heart.",
            "Ask humbly for guidance, forgiveness, and steadiness for the year ahead."
        )
    ),
    ItemGuide(
        id = "rm_zakat_review",
        category = GuideCategory.RAMADAN_ZAKAT,
        arabicTitle = "حِسَابُ الزَّكَاة",
        title = "Review Wealth & Calculate Zakat Honestly",
        subtitle = "Auditing surplus savings transparently so purifying charity is accurate.",
        overview = "Throughout the Quran, establishing prayer is paired directly with giving Zakat — purifying wealth so it circulates with justice instead of stagnating in private hoarding. Taking a calm hour in Ramadan to audit savings, cash, investments, and debts keeps your giving accurate, intentional, and stress-free.",
        verses = listOf(
            GuideVerse(
                arabic = "وَأَقِيمُوا الصَّلَاةَ وَآتُوا الزَّكَاةَ",
                translation = "And establish prayer and give purifying charity (Zakat).",
                ref = "Surah Al-Baqarah 2:110",
                lesson = "Prayer deepens connection with God; Zakat fulfills justice toward humanity."
            ),
            GuideVerse(
                arabic = "خُذْ مِنْ أَمْوَالِهِمْ صَدَقَةً تُطَهِّرُهُمْ وَتُزَكِّيهِم بِهَا",
                translation = "Take from their wealth a charity by which you purify and grow them.",
                ref = "Surah At-Tawbah 9:103",
                lesson = "Zakat purifies both money and the heart from greed."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Modern Assets",
                title = "Savings spread across accounts, stocks, or crypto",
                detail = "Fragmented modern accounts make rough guessing inaccurate.",
                response = "Put every balance, gold holding, and short-term debt into one simple annual spreadsheet."
            ),
            GuideScenario(
                context = "Avoid Last-Minute Panic",
                title = "Delaying calculation until the final evening",
                detail = "Rushing calculations often causes missed recipients or guesswork.",
                response = "Review your numbers early in Ramadan so you can distribute calmly to verified needs."
            )
        ),
        practicalSteps = listOf(
            "List cash, bank balances, investments, gold, and active immediate obligations.",
            "Set aside your purifying charity in a dedicated bucket so it stays untouched.",
            "Save the simple annual sheet to make next year effortless."
        )
    ),
    ItemGuide(
        id = "rm_zakat_give",
        category = GuideCategory.RAMADAN_ZAKAT,
        arabicTitle = "أَدَاءُ الزَّكَاة",
        title = "Pay Zakat or Give Charity Quietly",
        subtitle = "Directing purifying support to those named in the Quran with full dignity.",
        overview = "Surah At-Tawbah lays out the rightful categories of purifying charity clearly — the poor, the needy, those burdened by debt, travelers in distress, and those working transparently to distribute it. Giving quietly and respectfully honors both God and the dignity of the person helped.",
        verses = listOf(
            GuideVerse(
                arabic = "إِنَّمَا الصَّدَقَاتُ لِلْفُقَرَاءِ وَالْمَسَاكِينِ ... وَالْغَارِمِينَ وَفِي سَبِيلِ اللَّهِ وَابْنِ السَّبِيلِ",
                translation = "Charities are for the poor, the needy, those employed to administer them, freeing captives, those in debt, in the cause of God, and the stranded traveler.",
                ref = "Surah At-Tawbah 9:60",
                lesson = "Prioritize real human need and transparent distribution."
            ),
            GuideVerse(
                arabic = "الَّذِينَ يُنفِقُونَ أَمْوَالَهُم بِاللَّيْلِ وَالنَّهَارِ سِرًّا وَعَلَانِيَةً فَلَهُمْ أَجْرُهُمْ عِندَ رَبِّهِمْ",
                translation = "Those who spend their wealth by night and day, secretly and publicly, have their reward with their Lord.",
                ref = "Surah Al-Baqarah 2:274",
                lesson = "Consistent, sincere giving replaces fear with lasting peace."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Choosing Charities",
                title = "Checking transparency before donating online",
                detail = "Emotional ads don't always show where funds actually arrive.",
                response = "Verify audited reports, direct local impact, or trusted families you personally know are struggling."
            ),
            GuideScenario(
                context = "Protecting Dignity",
                title = "Refusing photos or public thanks",
                detail = "Needing help should never cost someone their privacy.",
                response = "Send support discreetly as a direct transfer, grocery voucher, or anonymous gift."
            )
        ),
        practicalSteps = listOf(
            "Verify that recipients match real hardship and organizations stay transparent.",
            "Give without attaching reminders, expectations, or publicity.",
            "Remember that even modest discreet giving carries deep weight."
        )
    ),
    ItemGuide(
        id = "rm_feed_needy",
        category = GuideCategory.RAMADAN_ZAKAT,
        arabicTitle = "إِطْعَامُ الطَّعَام",
        title = "Feed Someone in Need or Share Iftar",
        subtitle = "Sharing nourishment purely for the sake of God, expecting nothing back.",
        overview = "The Quran repeatedly celebrates feeding the poor, the orphan, and the captive with a pure motive: 'We feed you only for the face of God — we seek no reward or thanks from you.' During Ramadan, sharing a simple meal turns empathy into immediate, tangible warmth.",
        verses = listOf(
            GuideVerse(
                arabic = "وَيُطْعِمُونَ الطَّعَامَ عَلَىٰ حُبِّهِ مِسْكِينًا وَيَتِيمًا وَأَسِيرًا ۝ إِنَّمَا نُطْعِمُكُمْ لِوَجْهِ اللَّهِ",
                translation = "And they give food in spite of love for it to the needy, the orphan, and the captive — saying: We feed you only for the sake of God.",
                ref = "Surah Al-Insan 76:8-9",
                lesson = "Pure generosity asks for neither publicity nor applause."
            ),
            GuideVerse(
                arabic = "وَعَلَى الَّذِينَ يُطِيقُونَهُ فِدْيَةٌ طَعَامُ مِسْكِينٍ",
                translation = "And upon those who can do so with hardship is a ransom of feeding a needy person.",
                ref = "Surah Al-Baqarah 2:184",
                lesson = "Feeding the hungry sits right at the heart of Ramadan's compassion."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Neighborhood & Work",
                title = "Inviting someone living alone or working shifts",
                detail = "Students, newcomers, and night-shift workers often break fast quietly alone.",
                response = "Drop off a warm home-cooked meal or share a simple, relaxed iftar together."
            ),
            GuideScenario(
                context = "Community Impact",
                title = "Turning excess banquet budget into real groceries",
                detail = "One oversized restaurant dinner can feed an entire struggling family for days.",
                response = "Sponsor fresh grocery boxes or meal vouchers through trusted local kitchens."
            )
        ),
        practicalSteps = listOf(
            "Share good-quality, nourishing food you would gladly eat yourself.",
            "Expect zero social media credit or elaborate thanks.",
            "Combine meal sharing with warm, unhurried hospitality."
        )
    ),
    ItemGuide(
        id = "rm_kinship",
        category = GuideCategory.RAMADAN_ZAKAT,
        arabicTitle = "صِلَةُ الرَّحِمِ وَالْجِيرَانِ",
        title = "Support Relatives, Orphans & Neighbors",
        subtitle = "Caring first for the quiet struggles closest to your own home.",
        overview = "When asked what good we should spend and where, Surah Al-Baqarah points straight toward parents, close relatives, orphans, the needy, and the traveler. Quiet families right on your street often carry heavy stress silently during Ramadan — noticing and helping them with dignity brings true community blessing.",
        verses = listOf(
            GuideVerse(
                arabic = "قُلْ مَا أَنفَقْتُم مِّنْ خَيْرٍ فَلِلْوَالِدَيْنِ وَالْأَقْرَبِينَ وَالْيَتَامَىٰ وَالْمَسَاكِينِ وَابْنِ السَّبِيلِ",
                translation = "Say: Whatever good you spend is for parents, relatives, orphans, the needy, and the traveler.",
                ref = "Surah Al-Baqarah 2:215",
                lesson = "Real generosity starts right next to home."
            ),
            GuideVerse(
                arabic = "وَبِالْوَالِدَيْنِ إِحْسَانًا وَبِذِي الْقُرْبَىٰ وَالْيَتَامَىٰ وَالْمَسَاكِينِ وَالْجَارِ ذِي الْقُرْبَىٰ وَالْجَارِ الْجُنُبِ",
                translation = "Show kindness to parents, relatives, orphans, the needy, the neighbor near of kin, and the neighbor who is a stranger.",
                ref = "Surah An-Nisa 4:36",
                lesson = "Neighbors — regardless of background — hold a clear place in Quranic care."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Quiet Hardship",
                title = "Relatives who never ask openly for help",
                detail = "Dignified families rarely announce unpaid bills or medical strain.",
                response = "Offer practical help gently — groceries, kids' school supplies, or discreet bill support — framed as a warm gift."
            ),
            GuideScenario(
                context = "Non-Muslim & Diverse Neighbors",
                title = "Building warm, inclusive community spirit",
                detail = "Ramadan generosity is meant for everyone around us.",
                response = "Share baked goods, fruit, or a friendly check-in card with neighbors regardless of faith."
            )
        ),
        practicalSteps = listOf(
            "Check on one elder, orphan family, or quiet neighbor this week.",
            "Offer time or rides, not only money, when practical help eases stress.",
            "Deliver support with warmth so everyone feels honored and equal."
        )
    )
)
