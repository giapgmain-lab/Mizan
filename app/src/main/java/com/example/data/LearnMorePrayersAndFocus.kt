package com.example.data

internal val LEARN_MORE_PRAYERS_AND_FOCUS: List<ItemGuide> = listOf(
    ItemGuide(
        id = "fajr",
        category = GuideCategory.PRAYER,
        arabicTitle = "صَلَاةُ الْفَجْرِ",
        title = "Fajr — The Dawn Prayer",
        subtitle = "Anchoring the mind and soul before the noise of the world begins.",
        overview = "Fajr opens the day at first light, when the mind is still uncrowded and the heart is most receptive. The Quran calls the dawn recitation uniquely witnessed — setting your moral compass before emails, headlines, and social algorithms define your mood. Honoring Fajr trains quiet discipline and reminds you that your day belongs first to God, not urgency.",
        verses = listOf(
            GuideVerse(
                arabic = "وَقُرْآنَ الْفَجْرِ ۖ إِنَّ قُرْآنَ الْفَجْرِ كَانَ مَشْهُودًا",
                translation = "And the recitation at dawn; indeed, the recitation at dawn is ever witnessed.",
                ref = "Surah Al-Isra 17:78",
                lesson = "Dawn carries a calm spiritual clarity unmatched by any other hour of the day."
            ),
            GuideVerse(
                arabic = "وَأَقِمِ الصَّلَاةَ طَرَفَيِ النَّهَارِ وَزُلَفًا مِّنَ اللَّيْلِ",
                translation = "And establish prayer at the two ends of the day and at the approach of the night.",
                ref = "Surah Hud 11:114",
                lesson = "Daily prayer frames both morning and evening so good habits continually wash away slips."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Morning Phone Habit",
                title = "Reaching straight for notifications",
                detail = "Opening messages or news seconds after waking instantly spikes stress and steals calm focus.",
                response = "Charge your phone across the room, silence non-urgent alerts until after Fajr, and let prayer be your first conversation of the day."
            ),
            GuideScenario(
                context = "Remote & Shift Work",
                title = "Late nights causing missed dawns",
                detail = "Streaming, doom-scrolling, or late chats quietly make dawn waking feel impossible.",
                response = "Set a gentle bedtime wind-down 30 minutes earlier, wake calmly with water, and avoid shaming yourself if adjusting takes a week."
            ),
            GuideScenario(
                context = "Travel & Busy Days",
                title = "Early flights or exams",
                detail = "Tight mornings tempt us to postpone prayer until arrival or after the rush.",
                response = "Plan 5 quiet minutes right after waking or in a peaceful corner before boarding so your morning stays grounded."
            )
        ),
        practicalSteps = listOf(
            "Place your alarm across the room so waking involves standing up immediately.",
            "Keep a simple glass of water ready and avoid social feeds until after Fajr.",
            "If you accidentally wake late, pray calmly with honesty as soon as you remember and review last night's bedtime."
        )
    ),
    ItemGuide(
        id = "dhuhr",
        category = GuideCategory.PRAYER,
        arabicTitle = "صَلَاةُ الظُّهْرِ",
        title = "Dhuhr — The Midday Anchor",
        subtitle = "Stepping out of peak work momentum to restore clarity and ethics.",
        overview = "By midday, meetings, deadlines, and small frustrations accumulate fast. Dhuhr interrupts tunnel vision right at the peak of the day, reminding you that productivity is a tool — not your master. Ten unhurried minutes of stillness recalibrates your tone, posture, and honesty before the afternoon begins.",
        verses = listOf(
            GuideVerse(
                arabic = "أَقِمِ الصَّلَاةَ لِدُلُوكِ الشَّمْسِ إِلَىٰ غَسَقِ اللَّيْلِ",
                translation = "Establish prayer from the decline of the sun until the darkness of the night.",
                ref = "Surah Al-Isra 17:78",
                lesson = "The midday turning of the sun is a deliberate pause built into human rhythm."
            ),
            GuideVerse(
                arabic = "وَلَهُ الْحَمْدُ فِي السَّمَاوَاتِ وَالْأَرْضِ وَعَشِيًّا وَحِينَ تُظْهِرُونَ",
                translation = "And to Him is all praise in the heavens and earth, at evening and when you reach midday.",
                ref = "Surah Ar-Rum 30:18",
                lesson = "Gratitude at midday keeps ambition humble and prevents burnout."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Corporate & Hybrid Work",
                title = "Back-to-back video meetings",
                detail = "A packed calendar easily swallows the entire midday window without a single break.",
                response = "Block a recurring 15-minute 'Focus Break' on your calendar and step away from your desk before eating lunch."
            ),
            GuideScenario(
                context = "University & School",
                title = "Tight class transitions",
                detail = "Jumping straight between lectures or group chats drains focus and composure.",
                response = "Scout a quiet library room or courtyard early in the semester so Dhuhr becomes effortless and consistent."
            ),
            GuideScenario(
                context = "Workplace Friction",
                title = "Midday stress or sharp emails",
                detail = "Responding instantly to a tense message often turns small issues into lasting conflict.",
                response = "Pause to pray Dhuhr first — you will return to the draft calmer, briefer, and fairer."
            )
        ),
        practicalSteps = listOf(
            "Protect a recurring midday calendar hold alongside your lunch pause.",
            "Wash up calmly, step off your chair, and leave your phone on silent during prayer.",
            "Use one quiet moment afterward to check whether your morning tone matched your values."
        )
    ),
    ItemGuide(
        id = "asr",
        category = GuideCategory.PRAYER,
        arabicTitle = "صَلَاةُ الْعَصْرِ",
        title = "Asr — The Afternoon Guard",
        subtitle = "Protecting focus when fatigue makes impatience and distraction loudest.",
        overview = "Asr arrives when willpower naturally dips and the day's unfinished tasks feel heavy. The Quran specifically draws attention to guarding the middle prayer — a symbol of steadfastness when it is easiest to zone out or rush toward evening escapes. Standing quietly at Asr resets your emotional energy for the final stretch of work and home life.",
        verses = listOf(
            GuideVerse(
                arabic = "حَافِظُوا عَلَى الصَّلَوَاتِ وَالصَّلَاةِ الْوُسْطَىٰ وَقُومُوا لِلَّهِ قَانِتِينَ",
                translation = "Guard strictly the prayers and especially the middle prayer, and stand before God devoutly.",
                ref = "Surah Al-Baqarah 2:238",
                lesson = "Consistency matters most precisely during the busy middle of life."
            ),
            GuideVerse(
                arabic = "وَالْعَصْرِ ۝ إِنَّ الْإِنسَانَ لَفِي خُسْرٍ",
                translation = "By time, indeed humanity is in loss — except those who believe, do good, and advise truth and patience.",
                ref = "Surah Al-Asr 103:1-3",
                lesson = "Every afternoon is a reminder to trade distraction for truth, patience, and meaningful work."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Afternoon Slump",
                title = "Reaching for mindless feeds",
                detail = "Between 3 PM and 5 PM, tired brains often replace rest with endless short-video scrolling.",
                response = "Trade a 10-minute scroll break for fresh water, Asr prayer, and a quick stretch outside."
            ),
            GuideScenario(
                context = "Commute & Traffic",
                title = "Heavy rush-hour impatience",
                detail = "Fatigue from work easily spills over into horns, frustration, or sharp words at home.",
                response = "Pray Asr before leaving work whenever possible so the transition home starts peacefully."
            ),
            GuideScenario(
                context = "Deep Work Sprints",
                title = "Pushing 'just 10 more minutes'",
                detail = "Delaying Asr repeatedly turns into racing sunset while stressed and hurried.",
                response = "Set a gentle alert 20 minutes before sunset as your calm wrap-up marker."
            )
        ),
        practicalSteps = listOf(
            "Keep a gentle afternoon reminder linked to local Asr time.",
            "Reset your posture and hydrate right before standing for prayer.",
            "Let Asr mark the moment you prioritize the top 1–2 essential tasks left today."
        )
    ),
    ItemGuide(
        id = "maghrib",
        category = GuideCategory.PRAYER,
        arabicTitle = "صَلَاةُ الْمَغْرِبِ",
        title = "Maghrib — The Sunset Transition",
        subtitle = "Closing work mode and stepping gratefully into evening presence.",
        overview = "As daylight fades, Maghrib serves as the natural bridge between outward effort and inward rest. Without an intentional sunset pause, work stress bleeds straight into dinner, family, and late evenings. Maghrib teaches gratitude for what you completed today and gentle release of what can wait until tomorrow.",
        verses = listOf(
            GuideVerse(
                arabic = "فَسُبْحَانَ اللَّهِ حِينَ تُمْسُونَ وَحِينَ تُصْبِحُونَ",
                translation = "So exalt God when you reach the evening and when you reach the morning.",
                ref = "Surah Ar-Rum 30:17",
                lesson = "Evening gratitude brings peace to the home and softens anxious ambition."
            ),
            GuideVerse(
                arabic = "وَجَعَلْنَا اللَّيْلَ لِبَاسًا ۝ وَجَعَلْنَا النَّهَارَ مَعَاشًا",
                translation = "And We made the night a garment of rest, and We made the day for livelihood.",
                ref = "Surah An-Naba 78:10-11",
                lesson = "Healthy boundaries between daytime work and nighttime rest are part of Quranic balance."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Family & Home",
                title = "Being physically home but mentally at work",
                detail = "Checking work chat while sitting with loved ones signals they come second to notifications.",
                response = "Close laptop tabs at Maghrib and put work notifications on pause for dinner."
            ),
            GuideScenario(
                context = "Solo Evenings",
                title = "Evening loneliness or restlessness",
                detail = "Quiet sunsets can prompt boredom spending or binge-watching.",
                response = "Create a calm sunset ritual: Maghrib, a warm drink or simple meal, and calling one family member or friend."
            ),
            GuideScenario(
                context = "Short Winter Days",
                title = "Sunset falling right at quitting time",
                detail = "Early Maghrib can easily be missed between shutting down and traveling home.",
                response = "Pause for 5 calm minutes before walking out the door so sunset never slips by unnoticed."
            )
        ),
        practicalSteps = listOf(
            "Let sunset signal the end of reactive work messages whenever feasible.",
            "Pause for one sentence of gratitude for three specific blessings from today.",
            "Transition directly from prayer to unhurried dinner, family, or calm rest."
        )
    ),
    ItemGuide(
        id = "isha",
        category = GuideCategory.PRAYER,
        arabicTitle = "صَلَاةُ الْعِشَاءِ",
        title = "Isha — The Nightly Closure",
        subtitle = "Setting down the day honestly so rest is truly peaceful.",
        overview = "Isha is the quiet seal on a day of effort, mistakes, and mercy. It invites honest self-review without self-hatred: acknowledge what went well, ask forgiveness for where you slipped, and hand tomorrow's worries back to God. Ending the night in stillness protects sleep, purity, and dawn readiness.",
        verses = listOf(
            GuideVerse(
                arabic = "وَمِن بَعْدِ صَلَاةِ الْعِشَاءِ ۚ ثَلَاثُ عَوْرَاتٍ لَّكُمْ",
                translation = "And after the night prayer — three times of privacy for you.",
                ref = "Surah An-Nur 24:58",
                lesson = "The Quran recognizes the night as a protected sanctuary of privacy and rest."
            ),
            GuideVerse(
                arabic = "أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ",
                translation = "Unquestionably, in the remembrance of God do hearts find rest.",
                ref = "Surah Ar-Ra'd 13:28",
                lesson = "Calm remembrance quiets racing late-night thoughts far better than scrolling."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Digital Purity & Sleep",
                title = "Late-night doom-scrolling in bed",
                detail = "Fatigue plus glowing screens weakens restraint and delays Fajr the next morning.",
                response = "Pray Isha before getting into bed and charge your phone outside arm's reach."
            ),
            GuideScenario(
                context = "Emotional Closure",
                title = "Replaying awkward moments or regrets",
                detail = "Carrying unresolved resentment or shame into sleep drains tomorrow's patience.",
                response = "Write one quick reflection in your End-of-Day audit, forgive one minor slight, and close the loop peacefully."
            )
        ),
        practicalSteps = listOf(
            "Pray Isha before relaxing into heavy evening entertainment so tiredness doesn't win.",
            "Take 30 seconds afterward to seek forgiveness for any slip today and name one win.",
            "Dim screens afterward and prepare briefly for an easier dawn."
        )
    ),
    ItemGuide(
        id = "t1",
        category = GuideCategory.FOCUS,
        arabicTitle = "السَّكِينَة",
        title = "Take 3 Quiet Breaths Before Your Phone",
        subtitle = "Reclaiming your first attention from automated digital habits.",
        overview = "Modern apps are engineered to hijack attention within seconds of unlocking your screen. Taking three unhurried breaths creates a tiny gap between impulse and action — turning reactive scrolling into calm, deliberate choice.",
        verses = listOf(
            GuideVerse(
                arabic = "أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ",
                translation = "Unquestionably, in the remembrance of God do hearts find rest.",
                ref = "Surah Ar-Ra'd 13:28",
                lesson = "Inner stillness starts with pausing deliberately before consuming noise."
            ),
            GuideVerse(
                arabic = "فَاصْبِرْ صَبْرًا جَمِيلًا",
                translation = "So be patient with a gracious patience.",
                ref = "Surah Al-Ma'arij 70:5",
                lesson = "A brief breath softens agitation before you read or reply."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Waking Up",
                title = "Checking messages before sitting up",
                detail = "Letting other people's urgency fill your head at 0% wakefulness sets an anxious tone.",
                response = "Sit up, breathe deeply three times, say Bismillah, and only unlock your phone after a clear intention."
            ),
            GuideScenario(
                context = "Work Breaks",
                title = "Reflexively tapping apps while waiting",
                detail = "Micro-boredom in elevators or lines pushes hands straight into pockets.",
                response = "Keep those 30 seconds phone-free and simply notice your breathing and gratitude."
            )
        ),
        practicalSteps = listOf(
            "Move high-distraction apps off your home screen's bottom dock.",
            "Say 'Bismillah' quietly on the third breath before unlocking.",
            "Ask quickly: 'What did I pick up my phone to actually do?'"
        )
    ),
    ItemGuide(
        id = "t2",
        category = GuideCategory.FOCUS,
        arabicTitle = "الْعَهْد",
        title = "Complete One Small Promise to Yourself",
        subtitle = "Rebuilding quiet self-trust through kept micro-commitments.",
        overview = "Every promise you keep — even a tiny one no one else sees — teaches your mind that your word has weight. The Quran honors reliability as a core trait of trustworthy believers.",
        verses = listOf(
            GuideVerse(
                arabic = "وَأَوْفُوا بِالْعَهْدِ ۖ إِنَّ الْعَهْدَ كَانَ مَسْئُولًا",
                translation = "And fulfill every commitment; indeed, every commitment will be questioned.",
                ref = "Surah Al-Isra 17:34",
                lesson = "Reliability begins with small personal promises you keep privately."
            ),
            GuideVerse(
                arabic = "وَالَّذِينَ هُمْ لِأَمَانَاتِهِمْ وَعَهْدِهِمْ رَاعُونَ",
                translation = "And those who are faithful to their trusts and their promises.",
                ref = "Surah Al-Mu'minun 23:8",
                lesson = "Consistent follow-through is one of the defining marks of steady faith."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Personal Growth",
                title = "Postponing the same 5-minute task all week",
                detail = "Unfinished errands quietly drain mental bandwidth and self-confidence.",
                response = "Pick just one small deferred item and finish it completely right now."
            ),
            GuideScenario(
                context = "Health & Habits",
                title = "All-or-nothing routines",
                detail = "Skipping a 45-minute workout often leads to doing zero movement at all.",
                response = "Honor the promise in a smaller honest form — a brisk 10-minute walk still keeps your integrity intact."
            )
        ),
        practicalSteps = listOf(
            "Choose one realistic task under 15 minutes you truly intend to finish today.",
            "Write down the exact clock window when you will complete it.",
            "Check it off calmly afterward without needing dramatic reward."
        )
    ),
    ItemGuide(
        id = "t3",
        category = GuideCategory.FOCUS,
        arabicTitle = "الْإِعْرَاضُ عَنِ اللَّغْوِ",
        title = "Skip One Impulse Scroll",
        subtitle = "Stepping away from empty digital loops with purposeful calm.",
        overview = "The Quran praises believers who turn away from idle talk and empty distractions. Protecting your attention is not outdated — it is essential in an economy built to harvest curiosity and outrage.",
        verses = listOf(
            GuideVerse(
                arabic = "وَالَّذِينَ هُمْ عَنِ اللَّغْوِ مُعْرِضُونَ",
                translation = "And those who turn away from vain and idle pursuits.",
                ref = "Surah Al-Mu'minun 23:3",
                lesson = "Turning away gracefully from low-value noise preserves clarity for what truly matters."
            ),
            GuideVerse(
                arabic = "وَإِذَا مَرُّوا بِاللَّغْوِ مَرُّوا كِرَامًا",
                translation = "And when they pass by idle talk, they pass by with dignity.",
                ref = "Surah Al-Furqan 25:72",
                lesson = "Walking past pointless feeds or drama is quiet self-respect."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Social Media",
                title = "One quick video turning into 40 minutes",
                detail = "Auto-play queues dissolve time awareness effortlessly.",
                response = "The second you notice you're scrolling on autopilot, lock the screen and switch to a book, walk, or glass of water."
            ),
            GuideScenario(
                context = "Outrage News",
                title = "Reading endless angry comment sections",
                detail = "Comment threads rarely inform — they mostly erode mercy and focus.",
                response = "Close the tab immediately once you have the verified facts you actually need."
            )
        ),
        practicalSteps = listOf(
            "Turn off autoplay across video apps you use regularly.",
            "Place a simple timer limit on the single app that pulls you most.",
            "Replace one skipped scroll with 5 minutes of Quran reflection or rest."
        )
    ),
    ItemGuide(
        id = "t4",
        category = GuideCategory.FOCUS,
        arabicTitle = "الرِّفْقُ فِي الْقَوْلِ",
        title = "Pause 2 Seconds Before Replying",
        subtitle = "Turning sharp reflex reactions into dignified, fair responses.",
        overview = "Digital messaging removes tone of voice and rewards speed over wisdom. A two-second pause lets empathy catch up to ego, preventing regretful messages you later wish you could unsend.",
        verses = listOf(
            GuideVerse(
                arabic = "ادْفَعْ بِالَّتِي هِيَ أَحْسَنُ",
                translation = "Repel evil with that which is better.",
                ref = "Surah Fussilat 41:34",
                lesson = "Measured kindness disarms hostility far faster than matching someone's heat."
            ),
            GuideVerse(
                arabic = "وَقُل لِّعِبَادِي يَقُولُوا الَّتِي هِيَ أَحْسَنُ",
                translation = "And tell My servants to say that which is best.",
                ref = "Surah Al-Isra 17:53",
                lesson = "Words shape peace — choose the clearest and kindest honest phrasing."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Workplace Chat",
                title = "Receiving passive-aggressive feedback",
                detail = "Replying defensively in 10 seconds escalates small misunderstandings publicly.",
                response = "Read once, pause two breaths, thank them for clarifying, and answer only the facts."
            ),
            GuideScenario(
                context = "Family Group Chats",
                title = "Someone drops a provocative remark",
                detail = "Scoring points in front of relatives rarely changes minds.",
                response = "Wait, soften your tone, or move sensitive topics gently to a private 1-on-1 call."
            )
        ),
        practicalSteps = listOf(
            "Read tricky messages twice before touching the keyboard.",
            "Ask: 'Is this true, necessary, and dignified?'",
            "Save heated drafts in Notes for 15 minutes before deciding to send."
        )
    ),
    ItemGuide(
        id = "t5",
        category = GuideCategory.FOCUS,
        arabicTitle = "الرَّاحَة",
        title = "Set a Calm Stopping Time for Work Screens",
        subtitle = "Protecting sleep, family presence, and tomorrow's emotional balance.",
        overview = "Always-on devices blur rest and labor into one exhausting stretch. Quranic design intentionally pairs effort with sleep and recovery — honoring limits makes your work sharper and your relationships warmer.",
        verses = listOf(
            GuideVerse(
                arabic = "وَجَعَلْنَا نَوْمَكُمْ سُبَاتًا",
                translation = "And We made your sleep as a means of deep rest.",
                ref = "Surah An-Naba 78:9",
                lesson = "Rest is a mercy and responsibility, not laziness."
            ),
            GuideVerse(
                arabic = "لَا يُكَلِّفُ اللَّهُ نَفْسًا إِلَّا وُسْعَهَا",
                translation = "God does not burden any soul beyond its capacity.",
                ref = "Surah Al-Baqarah 2:286",
                lesson = "Acknowledging healthy human limits reflects gratitude and wisdom."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Remote Work",
                title = "Checking Slack or email at 10 PM",
                detail = "Late messages reopen stress loops right when your brain needs calm.",
                response = "Enable Do Not Disturb after your chosen shutoff hour and list tomorrow's first task on paper instead."
            ),
            GuideScenario(
                context = "Students & Founders",
                title = "Mistaking late exhaustion for progress",
                detail = "Working depleted rarely delivers quality and often breaks morning prayers.",
                response = "Stop cleanly on time, rest properly, and bring fresh clarity to dawn."
            )
        ),
        practicalSteps = listOf(
            "Choose a realistic screen-shutoff time tonight (even 30 minutes before bed).",
            "Write down tomorrow's top priority so your mind feels safe letting go.",
            "Charge work devices away from your pillow."
        )
    )
)
