package com.example.data

internal val LEARN_MORE_MUST_AVOIDS: List<ItemGuide> = listOf(
    ItemGuide(
        id = "ma_ego",
        category = GuideCategory.MUST_AVOID,
        arabicTitle = "الْكِبْرُ وَالْهَوَى",
        title = "Worshipping Ego, Clout or Status",
        subtitle = "Keeping validation, fame, and pride from replacing sincere principles.",
        overview = "In the Quran, assigning ultimate authority to anything besides God (shirk) begins subtly when ego, social status, money, or public applause steer our moral decisions. Luqman taught his son both humility and grounding so that praise never inflates him and criticism never crushes him.",
        verses = listOf(
            GuideVerse(
                arabic = "يَا بُنَيَّ لَا تُشْرِكْ بِاللَّهِ ۖ إِنَّ الشِّرْكَ لَظُلْمٌ عَظِيمٌ",
                translation = "O my son, do not associate anything with God. Indeed, associating others is a great injustice.",
                ref = "Surah Luqman 31:13",
                lesson = "Putting ego, trends, or approval above truth quietly distorts every other choice."
            ),
            GuideVerse(
                arabic = "وَلَا تُصَعِّرْ خَدَّكَ لِلنَّاسِ وَلَا تَمْشِ فِي الْأَرْضِ مَرَحًا",
                translation = "And do not turn your cheek in contempt toward people, nor walk through the earth exultantly.",
                ref = "Surah Luqman 31:18",
                lesson = "God does not love boastful arrogance — steady dignity needs no spotlight."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Social Media & Clout",
                title = "Compromising principles for engagement",
                detail = "Posting provocative takes, humblebragging purchases, or editing life to provoke envy feeds the ego loop.",
                response = "Ask before posting: 'Would I share this if zero people reacted?' Keep your best deeds private."
            ),
            GuideScenario(
                context = "Career & Titles",
                title = "Measuring human worth by salary or job title",
                detail = "Treating junior staff, cleaners, or service workers as lesser reflects hidden arrogance.",
                response = "Show equal warmth to the person greeting at the door and the executive in the boardroom."
            ),
            GuideScenario(
                context = "Debates & Disagreements",
                title = "Defending a wrong point just to 'win'",
                detail = "Refusing to yield once proven wrong turns truth into a trophy contest.",
                response = "Say 'I was mistaken, thank you for pointing it out' — honesty humbles ego immediately."
            )
        ),
        practicalSteps = listOf(
            "Mute likes, follower counts, or vanity dashboards for 24 hours.",
            "Do one genuinely helpful act today that no one else will ever know about.",
            "Compliment someone else's good work sincerely without turning the focus back to you."
        ),
        resetNote = "Notice the pull toward applause without shame. Step back privately, seek forgiveness, and quietly reset your intention toward sincerity."
    ),
    ItemGuide(
        id = "ma_deception",
        category = GuideCategory.MUST_AVOID,
        arabicTitle = "الْكَذِبُ وَالْغِشّ",
        title = "Lying, Fraud or Misleading Spin",
        subtitle = "Rejecting exaggeration, manipulated data, and convenient fabrications.",
        overview = "The Quran condemns fraud sharply — even tiny distortions in weight, measure, or reporting (Surah Al-Mutaffifin). Whether altering a spreadsheet, fabricating a sick excuse, or shipping defective work while hiding flaws, deception undermines the trust holding society together.",
        verses = listOf(
            GuideVerse(
                arabic = "وَيْلٌ لِّلْمُطَفِّفِينَ ۝ الَّذِينَ إِذَا اكْتَالُوا عَلَى النَّاسِ يَسْتَوْفُونَ",
                translation = "Woe to those who give less than due — who demand full measure when receiving, yet cheat when giving.",
                ref = "Surah Al-Mutaffifin 83:1-3",
                lesson = "Double standards in honesty break fairness and invite accountability."
            ),
            GuideVerse(
                arabic = "إِنَّمَا يَفْتَرِي الْكَذِبَ الَّذِينَ لَا يُؤْمِنُونَ بِآيَاتِ اللَّهِ",
                translation = "They only invent falsehood who do not believe in the verses of God.",
                ref = "Surah An-Nahl 16:105",
                lesson = "Truthfulness and conscious faith cannot stay separated for long."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Business & Sales",
                title = "Hiding product flaws or fine-print costs",
                detail = "Over-promising results to close a deal creates dishonest revenue and hurt customers.",
                response = "State clearly what the product or service does — and what it does not do."
            ),
            GuideScenario(
                context = "Work & AI Usage",
                title = "Submitting unverified AI fabrications as facts",
                detail = "Copying invented citations, fake quotes, or unreviewed outputs misleads teams.",
                response = "Verify primary sources directly and clearly mark drafts or AI assistance."
            ),
            GuideScenario(
                context = "Everyday Excuses",
                title = "Inventing fake reasons when running late",
                detail = "'Stuck in traffic' when you overslept quietly erodes personal integrity.",
                response = "Send a plain honest message: 'Running 10 minutes behind — sorry for the wait.'"
            )
        ),
        practicalSteps = listOf(
            "Correct one inaccurate statement directly today, even if it feels awkward.",
            "Keep double-standards out of metrics, invoices, and reviews.",
            "Pause before saying 'yes' so you never need a false excuse later."
        ),
        resetNote = "Repair beats denial. Correct the record plainly, apologize once without drama, and move forward truthfully."
    ),
    ItemGuide(
        id = "ma_backbiting",
        category = GuideCategory.MUST_AVOID,
        arabicTitle = "الْغِيبَةُ وَالسُّخْرِيَة",
        title = "Backbiting, Gossip or Mockery",
        subtitle = "Protecting absent people's dignity in chats, offices, and family circles.",
        overview = "Surah Al-Hujurat compares speaking harshly behind someone's back to eating the flesh of a deceased sibling — showing how deeply it violates human dignity. Even accurate criticism becomes gossip when shared for entertainment instead of solving a real issue with the person involved.",
        verses = listOf(
            GuideVerse(
                arabic = "وَلَا يَغْتَب بَّعْضُكُم بَعْضًا ۚ أَيُحِبُّ أَحَدُكُمْ أَن يَأْكُلَ لَحْمَ أَخِيهِ مَيْتًا فَكَرِهْتُمُوهُ",
                translation = "And do not backbite one another. Would any of you like to eat the flesh of his dead brother? You would abhor it.",
                ref = "Surah Al-Hujurat 49:12",
                lesson = "Backbiting harms someone who cannot defend themselves — and stains the speaker."
            ),
            GuideVerse(
                arabic = "يَا أَيُّهَا الَّذِينَ آمَنُوا لَا يَسْخَرْ قَوْمٌ مِّن قَوْمٍ",
                translation = "O you who have believed, let not a people ridicule another people — perhaps they may be better than them.",
                ref = "Surah Al-Hujurat 49:11",
                lesson = "Mockery and nicknames shrink empathy and spread quiet cruelty."
            ),
            GuideVerse(
                arabic = "وَيْلٌ لِّكُلِّ هُمَزَةٍ لُّمَزَةٍ",
                translation = "Woe to every scorner and mocker.",
                ref = "Surah Al-Humazah 104:1",
                lesson = "Casual snark and meme-mocking carry real moral weight."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Office Side-Channels",
                title = "Venting about coworkers in private DMs",
                detail = "'Sub-tweeting' or complaining behind a colleague's back poisons team culture.",
                response = "Share concerns constructively with the person directly — or step away from the venting thread."
            ),
            GuideScenario(
                context = "Group Chats & Family",
                title = "Trading rumors about someone's marriage or finances",
                detail = "Curiosity disguised as 'concern' spreads painful assumptions quickly.",
                response = "Redirect calmly: 'Let's not speculate — I hope things are well for them.'"
            ),
            GuideScenario(
                context = "Online Comments",
                title = "Mocking strangers' appearances or accents",
                detail = "Anonymity makes ridicule feel harmless, yet a real human sits behind every screen.",
                response = "Scroll past without joining mockery threads or sharing humiliating clips."
            )
        ),
        practicalSteps = listOf(
            "Ask 'Would I say this exact sentence calmly if they were standing beside me?'",
            "Mute or leave recurring gossip threads without preaching.",
            "Mention one positive trait about the person if you previously spoke harshly."
        ),
        resetNote = "Stop the conversation gracefully, ask God's forgiveness, and refuse to pass the story further."
    ),
    ItemGuide(
        id = "ma_usury",
        category = GuideCategory.MUST_AVOID,
        arabicTitle = "الرِّبَا",
        title = "Taking/Charging Usury or Exploitative Profit",
        subtitle = "Refusing to profit from someone else's debt distress or vulnerability.",
        overview = "The Quran strongly prohibits consuming and charging usury (riba) — compounding interest that traps vulnerable borrowers in endless debt. Importantly, the Quran directly addresses taking and exploiting people through usurious profit, while encouraging honest trade and giving time or relief to debtors in genuine hardship. Avoid turning another person's financial need into unfair gain.",
        verses = listOf(
            GuideVerse(
                arabic = "وَأَحَلَّ اللَّهُ الْبَيْعَ وَحَرَّمَ الرِّبَا",
                translation = "God has permitted trade and forbidden usury.",
                ref = "Surah Al-Baqarah 2:275",
                lesson = "Honest value creation (trade) is welcomed; exploitative lending is rejected."
            ),
            GuideVerse(
                arabic = "لَا تَأْكُلُوا الرِّبَا أَضْعَافًا مُّضَاعَفَةً",
                translation = "Do not consume usury, doubled and multiplied.",
                ref = "Surah Ali 'Imran 3:130",
                lesson = "Compounding predatory debt destroys families and communities."
            ),
            GuideVerse(
                arabic = "وَإِن كَانَ ذُو عُسْرَةٍ فَنَظِرَةٌ إِلَىٰ مَيْسَرَةٍ",
                translation = "And if someone is in hardship, grant postponement until a time of ease.",
                ref = "Surah Al-Baqarah 2:280",
                lesson = "Mercy toward struggling debtors reflects true Quranic justice."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Personal Lending",
                title = "Charging extra interest to a friend in need",
                detail = "Demanding extra repayment on a short-term emergency loan turns compassion into profit.",
                response = "Lend only what you can afford to wait on interest-free — or give a smaller amount as a gift."
            ),
            GuideScenario(
                context = "Business & Pricing",
                title = "Predatory late fees or surge exploitation",
                detail = "Stacking punitive penalties on desperate customers violates the spirit of fairness.",
                response = "Keep payment terms fair, transparent, and willing to grant grace during verified hardship."
            ),
            GuideScenario(
                context = "Modern Banking Context",
                title = "Navigating ordinary financial systems calmly",
                detail = "Modern mortgages, bills, and banking systems are unavoidable for many households.",
                response = "Focus on what you control: never charge exploitative interest, avoid reckless debt, and give generously."
            )
        ),
        practicalSteps = listOf(
            "Ensure any loan, contract, or payment plan you issue is free of predatory compounding.",
            "Show patience or flexible repayment if a debtor faces genuine hardship.",
            "Prioritize building value through honest trade, service, and transparent pricing."
        ),
        resetNote = "Review any lending or fee structure you control, remove unfair exploitation, and ask God for clean provision."
    ),
    ItemGuide(
        id = "ma_cheating",
        category = GuideCategory.MUST_AVOID,
        arabicTitle = "أَكْلُ الْمَالِ بِالْبَاطِلِ",
        title = "Unfair Taking, Cheating or Unpaid Work",
        subtitle = "Respecting every person's labor, intellectual property, and rightful dues.",
        overview = "The Quran forbids devouring one another's wealth unjustly. It extends beyond theft to subtle modern shortcuts: padding time logs, pirating paid software or courses, delaying freelancer invoices, or claiming reimbursements you did not earn.",
        verses = listOf(
            GuideVerse(
                arabic = "وَلَا تَأْكُلُوا أَمْوَالَكُم بَيْنَكُم بِالْبَاطِلِ",
                translation = "And do not consume one another's wealth unjustly.",
                ref = "Surah Al-Baqarah 2:188",
                lesson = "Taking what isn't rightfully yours corrupts both heart and livelihood."
            ),
            GuideVerse(
                arabic = "إِلَّا أَن تَكُونَ تِجَارَةً عَن تَرَاضٍ مِّنكُمْ",
                translation = "Except that it be a trade by mutual consent among you.",
                ref = "Surah An-Nisa 4:29",
                lesson = "Every fair exchange rests on honest, unforced mutual agreement."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Hiring & Freelancers",
                title = "Delaying payment after receiving completed work",
                detail = "Holding someone's paycheck hostage creates stress while you already benefit from their labor.",
                response = "Pay agreed invoices promptly and communicate proactively if a bank delay happens."
            ),
            GuideScenario(
                context = "Software & Media",
                title = "Using pirated tools, movies, or cracked courses",
                detail = "Bypassing creators' fair pay takes their livelihood without consent.",
                response = "Use free/open-source alternatives or pay legitimately for tools you rely on."
            ),
            GuideScenario(
                context = "Hourly & Expense Logs",
                title = "Rounding up unworked hours or personal receipts",
                detail = "'Nobody will notice' habits steadily dull conscience.",
                response = "Log time honestly and keep business expenses strictly accurate."
            )
        ),
        practicalSteps = listOf(
            "Pay or return anything owed to others right away.",
            "Replace one unauthorized/pirated tool with a free open-source option or paid license.",
            "Audit one recurring expense or invoice honestly this week."
        ),
        resetNote = "True repair starts by returning or paying what belongs to someone else whenever possible."
    ),
    ItemGuide(
        id = "ma_parents_neglect",
        category = GuideCategory.MUST_AVOID,
        arabicTitle = "عُقُوقُ الْوَالِدَيْنِ وَقَطِيعَةُ الرَّحِمِ",
        title = "Harshness to Parents or Cutting Family Ties",
        subtitle = "Guard against sharp frustration, silent treatment, and cold neglect.",
        overview = "Even a small sigh of contempt ('uff') toward parents is cautioned against in Surah Al-Isra. Likewise, severing kinship ties out of pride or impatience fractures the very community the Quran asks us to nurture — while still permitting calm, healthy self-protection in truly unsafe situations.",
        verses = listOf(
            GuideVerse(
                arabic = "فَلَا تَقُل لَّهُمَا أُفٍّ وَلَا تَنْهَرْهُمَا وَقُل لَّهُمَا قَوْلًا كَرِيمًا",
                translation = "Do not say to them even 'uff' and do not repel them, but speak to them a noble word.",
                ref = "Surah Al-Isra 17:23",
                lesson = "Tone matters deeply — even brief irritation hurts loved ones."
            ),
            GuideVerse(
                arabic = "وَاخْفِضْ لَهُمَا جَنَاحَ الذُّلِّ مِنَ الرَّحْمَةِ وَقُل رَّبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا",
                translation = "And lower to them the wing of humility out of mercy and say: My Lord, have mercy upon them as they brought me up when I was small.",
                ref = "Surah Al-Isra 17:24",
                lesson = "Mercy and gratitude soften years of misunderstanding."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Stress Spillover",
                title = "Snapping at parents after a hard workday",
                detail = "Family often absorbs frustration we held back politely at work.",
                response = "Pause 10 minutes after work to decompress before heavy calls or conversations."
            ),
            GuideScenario(
                context = "Silent Treatment",
                title = "Ignoring relatives for months after a disagreement",
                detail = "Withholding contact rarely heals tension — it only hardens both hearts.",
                response = "Keep a polite baseline check-in open even while maintaining calm boundaries where needed."
            )
        ),
        practicalSteps = listOf(
            "Send a simple, sincere apology if you recently spoke harshly.",
            "Schedule one short, calm check-in call this week.",
            "Pray for your parents' mercy and well-being quietly."
        ),
        resetNote = "A gentle 'I'm sorry I spoke sharply — I love you' heals more than waiting for the perfect day."
    ),
    ItemGuide(
        id = "ma_indecency",
        category = GuideCategory.MUST_AVOID,
        arabicTitle = "الْحَيَاءُ وَغَضُّ الْبَصَرِ",
        title = "Crossing Modesty & Digital Purity Boundaries",
        subtitle = "Guarding gaze, attention, and private habits in a hyper-stimulated world.",
        overview = "The Quran frames modesty and lowering the gaze as inner purification — protecting dignity, emotional trust, and real-world relationships. In modern life, crossing those boundaries happens silently inside private screens, algorithms, and late-night messaging rather than public streets.",
        verses = listOf(
            GuideVerse(
                arabic = "قُل لِّلْمُؤْمِنِينَ يَغُضُّوا مِنْ أَبْصَارِهِمْ وَيَحْفَظُوا فُرُوجَهُمْ ۚ ذَٰلِكَ أَزْكَىٰ لَهُمْ",
                translation = "Tell the believers to lower their gaze and guard their modesty; that is purer for them.",
                ref = "Surah An-Nur 24:30",
                lesson = "Guarding what you watch protects peace of heart and self-respect."
            ),
            GuideVerse(
                arabic = "وَلَا تَقْرَبُوا الزِّنَىٰ ۖ إِنَّهُ كَانَ فَاحِشَةً وَسَاءَ سَبِيلًا",
                translation = "And do not even approach immorality; indeed, it is shameful and an evil path.",
                ref = "Surah Al-Isra 17:32",
                lesson = "Staying clear of early triggers is far easier than stopping at the edge."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Algorithms & Feeds",
                title = "Suggestive feeds creeping into discovery tabs",
                detail = "A single pause teaches recommendation engines to flood your screen with temptation.",
                response = "Tap 'Not Interested' immediately, reset algorithms, and scroll with clear boundaries."
            ),
            GuideScenario(
                context = "Private Messaging",
                title = "Flirtatious or secretive late-night DMs",
                detail = "Messages you would hide from your spouse or loved ones signal a crossed boundary.",
                response = "Keep communication open, dignified, and purposeful — close risky threads promptly."
            ),
            GuideScenario(
                context = "Late-Night Isolation",
                title = "Tiredness plus alone-time with unlocked devices",
                detail = "Most relapses follow boredom, stress, and late-night isolation.",
                response = "Charge your phone outside the bedroom and use simple content filters as practical guardrails."
            )
        ),
        practicalSteps = listOf(
            "Enable built-in content restrictions or safe-search filters tonight.",
            "Keep screens out of the bedroom after Isha.",
            "Replace stress boredom quickly with movement, cold water, or calling a friend."
        ),
        resetNote = "Never let shame keep you stuck. Clean up the trigger environment immediately, ask forgiveness sincerely, and start the next hour pure."
    ),
    ItemGuide(
        id = "ma_intoxicants",
        category = GuideCategory.MUST_AVOID,
        arabicTitle = "الْخَمْرُ وَالْمُسْكِرَات",
        title = "Intoxicants or Mind-Numbing Abuse",
        subtitle = "Protecting a clear mind, steady judgment, and healthy stress recovery.",
        overview = "The Quran recognizes that intoxicants hold fleeting distraction yet bring far greater harm — clouding clarity, fueling conflict, and pulling people away from remembrance and responsibility. In contemporary life, guarding mental clarity also means watching compulsive numbing habits that steal presence from life.",
        verses = listOf(
            GuideVerse(
                arabic = "يَا أَيُّهَا الَّذِينَ آمَنُوا إِنَّمَا الْخَمْرُ وَالْمَيْسِرُ ... رِجْسٌ مِّنْ عَمَلِ الشَّيْطَانِ فَاجْتَنِبُوهُ",
                translation = "O you who have believed, intoxicants and gambling are an abomination of Satan's handiwork — so avoid them that you may succeed.",
                ref = "Surah Al-Ma'idah 5:90",
                lesson = "Stepping clear preserves clarity, relationships, and genuine peace."
            ),
            GuideVerse(
                arabic = "إِثْمُهُمَا أَكْبَرُ مِن نَّفْعِهِمَا",
                translation = "In them is great harm, though some apparent benefit; yet their harm is greater than their benefit.",
                ref = "Surah Al-Baqarah 2:219",
                lesson = "Short-lived numbness never solves long-term stress."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Networking & Events",
                title = "Social pressure around alcohol after work",
                detail = "Fitting in with teammates can make declining feel awkward at first.",
                response = "Order sparkling water with lime confidently — true colleagues respect clarity and conviction."
            ),
            GuideScenario(
                context = "Emotional Stress",
                title = "Reaching for substances or compulsive numbing",
                detail = "Using substances or destructive escapes to mute anxiety builds dependence over time.",
                response = "Build healthy relief habits — brisk walking, honest journaling, therapy, and prayer."
            )
        ),
        practicalSteps = listOf(
            "Remove triggers and reminders from your home environment.",
            "Plan simple non-alcoholic alternatives before social gatherings.",
            "Seek real medical or community support without shame if quitting feels hard."
        ),
        resetNote = "Every sober, clear hour counts. If you are struggling deeply, reach out to trusted family, community, or healthcare professionals — asking for help is strength."
    ),
    ItemGuide(
        id = "ma_aggression",
        category = GuideCategory.MUST_AVOID,
        arabicTitle = "الْغَضَبُ وَالْأَذَى",
        title = "Anger, Bullying or Harming Others",
        subtitle = "Restraining hot impulses instead of intimidating or hurting people.",
        overview = "Strength in the Quran is measured by restraint, not intimidation. Those who swallow anger and forgive when they could strike back are praised directly in Surah Ali 'Imran. One furious text, road-rage outburst, or act of workplace bullying can leave scars that last years.",
        verses = listOf(
            GuideVerse(
                arabic = "وَالْكَاظِمِينَ الْغَيْظَ وَالْعَافِينَ عَنِ النَّاسِ ۗ وَاللَّهُ يُحِبُّ الْمُحْسِنِينَ",
                translation = "Those who restrain anger and pardon people — and God loves the doers of good.",
                ref = "Surah Ali 'Imran 3:134",
                lesson = "Self-control in the heat of anger is one of the highest forms of courage."
            ),
            GuideVerse(
                arabic = "وَجَزَاءُ سَيِّئَةٍ سَيِّئَةٌ مِّثْلُهَا ۖ فَمَنْ عَفَا وَأَصْلَحَ فَأَجْرُهُ عَلَى اللَّهِ",
                translation = "Whoever pardons and reconciles — their reward is with God.",
                ref = "Surah Ash-Shura 42:40",
                lesson = "Reconciliation breaks cycles of harm that retaliation only prolongs."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Traffic & Commuting",
                title = "Road rage or tailgating",
                detail = "A reckless driver triggers instant adrenaline — escalating puts lives at risk.",
                response = "Exhale slowly, back off, and choose reaching home calmly over proving a point."
            ),
            GuideScenario(
                context = "Power Dynamics",
                title = "Intimidating juniors, staff, or kids",
                detail = "Shouting when you hold power crushes safety instead of teaching growth.",
                response = "Speak lower and firmer; separate clear accountability from fear."
            ),
            GuideScenario(
                context = "Digital Arguments",
                title = "Sending rage replies late at night",
                detail = "Once sent, screenshots endure long after your anger cools.",
                response = "Write in a private draft first and wait 15 minutes before sending anything."
            )
        ),
        practicalSteps = listOf(
            "Take 3 slow exhales and sip water the moment your pulse spikes.",
            "Step physically out of the room or away from the screen for 5 minutes.",
            "Apologize promptly whenever your tone crossed into harm."
        ),
        resetNote = "Cooling down early saves relationships. Own the outburst cleanly without blaming the other person."
    ),
    ItemGuide(
        id = "ma_waste_envy",
        category = GuideCategory.MUST_AVOID,
        arabicTitle = "الْإِسْرَافُ وَالْحَسَد",
        title = "Waste, Greed, Hoarding or Envy",
        subtitle = "Stepping out of excess consumption, food waste, and constant comparison.",
        overview = "The Quran warns strongly against wastefulness (israf) and endless competition for more (takathur). Hoarding things you never use, tossing edible food, and envying others' blessings keep the soul restless and blind to the mercy already on your table.",
        verses = listOf(
            GuideVerse(
                arabic = "إِنَّ الْمُبَذِّرِينَ كَانُوا إِخْوَانَ الشَّيَاطِينِ",
                translation = "Indeed, the wasteful are brothers of the devils.",
                ref = "Surah Al-Isra 17:27",
                lesson = "Careless waste disrespects the blessings entrusted to us."
            ),
            GuideVerse(
                arabic = "أَلْهَاكُمُ التَّكَاثُرُ ۝ حَتَّىٰ زُرْتُمُ الْمَقَابِرَ",
                translation = "Competition in worldly increase diverts you until you visit the graves.",
                ref = "Surah At-Takathur 102:1-2",
                lesson = "Chasing 'more' endlessly steals the one life you actually have."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Food & Hospitality",
                title = "Over-ordering and throwing away edible meals",
                detail = "Excess spreads look generous yet often end up filling bins while neighbors go hungry.",
                response = "Order realistically, freeze leftovers, or share extra sealed portions promptly."
            ),
            GuideScenario(
                context = "Lifestyle Comparison",
                title = "Impulse-buying to match peers online",
                detail = "Financing status purchases trades peace of mind for brief applause.",
                response = "Unfollow envy-triggering feeds and wait 48 hours before non-essential shopping."
            )
        ),
        practicalSteps = listOf(
            "Cook or finish one item already in your fridge before ordering out.",
            "Donate three unused clothes or items sitting idle in closets.",
            "Wish sincerely for blessings to increase for someone you felt envious of."
        ),
        resetNote = "Gratitude breaks greed immediately. Name what is already enough today."
    ),
    ItemGuide(
        id = "ma_rumors",
        category = GuideCategory.MUST_AVOID,
        arabicTitle = "الشَّائِعَاتُ وَالْبُهْتَان",
        title = "Spreading Unverified Rumors or False Blame",
        subtitle = "Verifying news, screenshots, and accusations before reacting or forwarding.",
        overview = "Surah Al-Hujurat commands believers to investigate reports carefully before passing them along — lest we harm innocent people out of ignorance and live with deep regret. Today, algorithms reward outrage far faster than truth, making calm verification an urgent daily virtue.",
        verses = listOf(
            GuideVerse(
                arabic = "يَا أَيُّهَا الَّذِينَ آمَنُوا إِن جَاءَكُمْ فَاسِقٌ بِنَبَإٍ فَتَبَيَّنُوا",
                translation = "O you who have believed, if a troublemaker brings you news, investigate carefully, lest you harm a people out of ignorance.",
                ref = "Surah Al-Hujurat 49:6",
                lesson = "Verification protects innocent reputations before damage becomes irreversible."
            ),
            GuideVerse(
                arabic = "وَلَا تَقْفُ مَا لَيْسَ لَكَ بِهِ عِلْمٌ ۚ إِنَّ السَّمْعَ وَالْبَصَرَ وَالْفُؤَادَ كُلُّ أُولَٰئِكَ كَانَ عَنْهُ مَسْئُولًا",
                translation = "Do not pursue what you have no knowledge of — hearing, sight, and heart will all be questioned.",
                ref = "Surah Al-Isra 17:36",
                lesson = "What we share and believe counts as part of our accountability."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Social Media & AI",
                title = "Deepfakes and cropped outrage clips",
                detail = "A 15-second clip stripped of context can destroy someone's safety or career overnight.",
                response = "Look for full recordings, dates, and independent reporting before commenting or sharing."
            ),
            GuideScenario(
                context = "Personal Conflicts",
                title = "Assuming the worst motive without asking",
                detail = "Filling missing facts with suspicion turns small delays into bitter accusations.",
                response = "Ask a calm clarifying question directly before jumping to blame."
            )
        ),
        practicalSteps = listOf(
            "Verify every shocking claim from at least two primary sources.",
            "If you cannot verify it, simply don't forward it.",
            "Issue a clear public correction if you accidentally shared inaccurate info."
        ),
        resetNote = "Delete or clarify any unverified post promptly — owning a mistake protects your honesty."
    ),
    ItemGuide(
        id = "ma_corruption",
        category = GuideCategory.MUST_AVOID,
        arabicTitle = "الْخِيَانَةُ وَالرِّشْوَة",
        title = "Bribery, Favoritism or Breaking Trust",
        subtitle = "Keeping confidential information safe and decisions completely clean.",
        overview = "Trust (amanah) is sacred in the Quran — whether entrusted with money, hiring authority, confidential work files, or a friend's private message. Bribery, kickbacks, nepotism, and leaking screenshots violate that trust quietly behind closed doors.",
        verses = listOf(
            GuideVerse(
                arabic = "يَا أَيُّهَا الَّذِينَ آمَنُوا لَا تَخُونُوا اللَّهَ وَالرَّسُولَ وَتَخُونُوا أَمَانَاتِكُمْ وَأَنتُمْ تَعْلَمُونَ",
                translation = "O you who have believed, do not betray God and the Messenger or betray your trusts while you know.",
                ref = "Surah Al-Anfal 8:27",
                lesson = "Every confidence entrusted to you is a real moral responsibility."
            ),
            GuideVerse(
                arabic = "إِنَّ اللَّهَ يَأْمُرُكُمْ أَن تُؤَدُّوا الْأَمَانَاتِ إِلَىٰ أَهْلِهَا",
                translation = "Indeed, God commands you to render trusts to whom they are due.",
                ref = "Surah An-Nisa 4:58",
                lesson = "Roles, public funds, and private secrets must be handled with clean stewardship."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Private Conversations",
                title = "Forwarding private screenshots for drama",
                detail = "Sharing a message sent in confidence betrays the trust of someone who felt safe with you.",
                response = "Keep private talks locked down — unless preventing serious real-world harm requires lawful reporting."
            ),
            GuideScenario(
                context = "Hiring & Procurement",
                title = "Accepting kickbacks or bypassing qualified candidates",
                detail = "Granting favors to unqualified friends steals opportunity from deserving people.",
                response = "Disclose conflicts of interest, recuse yourself, and judge strictly on merit."
            )
        ),
        practicalSteps = listOf(
            "Never screenshot or forward private messages without explicit permission.",
            "Decline gifts or perks tied to unfair business decisions.",
            "Protect sensitive customer, student, and employer data carefully."
        ),
        resetNote = "Restore confidentiality where possible, step away from conflicts of interest, and renew your commitment to clean stewardship."
    )
)
