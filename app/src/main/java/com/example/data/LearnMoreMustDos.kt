package com.example.data

internal val LEARN_MORE_MUST_DOS: List<ItemGuide> = listOf(
    ItemGuide(
        id = "md_truth",
        category = GuideCategory.MUST_DO,
        arabicTitle = "الصِّدْق",
        title = "Practice Honesty & Truthfulness",
        subtitle = "Aligning words, data, and impressions cleanly with reality.",
        overview = "Truthfulness (sidq) is the foundation of moral credibility in the Quran. It goes far beyond avoiding blatant lies: it means not mixing truth with convenient spin, not exaggerating achievements, and giving accurate context even when honesty is slightly uncomfortable. When people trust your word, your life becomes simpler and calmer.",
        verses = listOf(
            GuideVerse(
                arabic = "يَا أَيُّهَا الَّذِينَ آمَنُوا اتَّقُوا اللَّهَ وَكُونُوا مَعَ الصَّادِقِينَ",
                translation = "O you who have believed, be mindful of God and be with those who are truthful.",
                ref = "Surah At-Tawbah 9:119",
                lesson = "Honesty shapes both your character and the company you keep."
            ),
            GuideVerse(
                arabic = "وَلَا تَلْبِسُوا الْحَقَّ بِالْبَاطِلِ وَتَكْتُمُوا الْحَقَّ وَأَنتُمْ تَعْلَمُونَ",
                translation = "And do not mix the truth with falsehood or conceal the truth while you know it.",
                ref = "Surah Al-Baqarah 2:42",
                lesson = "Selective omission and spin erode integrity just like direct falsehood."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Workplace & Reports",
                title = "Inflating project numbers or hiding delays",
                detail = "Optimistic spin feels safer in meetings but breaks trust when reality catches up.",
                response = "Report exact figures alongside honest risks and a clear plan to fix gaps early."
            ),
            GuideScenario(
                context = "AI & Academia",
                title = "Submitting AI-assisted work dishonestly",
                detail = "Passing off unverified AI outputs or copying code/writing without disclosure misleads evaluators.",
                response = "Fact-check every detail yourself and disclose AI assistance transparently wherever expected."
            ),
            GuideScenario(
                context = "Resumes & Dating/Marriage",
                title = "Over-polishing who you actually are",
                detail = "Exaggerated skills, income, or character create fragile relationships built on performance.",
                response = "Present strengths confidently without padding weaknesses — genuine trust thrives on clarity."
            )
        ),
        practicalSteps = listOf(
            "State facts simply without dramatic exaggeration.",
            "Own small mistakes in one clean sentence instead of crafting excuses.",
            "Double-check figures, quotes, and AI outputs before putting your name on them."
        )
    ),
    ItemGuide(
        id = "md_promises",
        category = GuideCategory.MUST_DO,
        arabicTitle = "الْوَفَاءُ بِالْعُهُود",
        title = "Keep Promises, Contracts & Deadlines",
        subtitle = "Treating your word, schedule, and agreements as real trusts.",
        overview = "The Quran opens Surah Al-Ma'idah by commanding believers to honor their contracts and reminds us that every promise will be accounted for. Whether it is a formal business agreement, a freelancer deadline, a family favor, or a text reply you promised to send, reliability makes you a source of peace to others.",
        verses = listOf(
            GuideVerse(
                arabic = "يَا أَيُّهَا الَّذِينَ آمَنُوا أَوْفُوا بِالْعُقُودِ",
                translation = "O you who have believed, fulfill all contracts.",
                ref = "Surah Al-Ma'idah 5:1",
                lesson = "Written and verbal agreements carry real moral weight."
            ),
            GuideVerse(
                arabic = "وَأَوْفُوا بِالْعَهْدِ ۖ إِنَّ الْعَهْدَ كَانَ مَسْئُولًا",
                translation = "And fulfill every commitment; indeed, every commitment will be questioned.",
                ref = "Surah Al-Isra 17:34",
                lesson = "Promise thoughtfully so you can deliver cleanly."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Career & Freelancing",
                title = "Missing a deadline silently",
                detail = "Ghosting a client or manager until the last minute multiplies stress and damages trust.",
                response = "Message early the moment a risk appears, explain honestly, and propose a realistic updated time."
            ),
            GuideScenario(
                context = "Subscriptions & Loans",
                title = "Letting informal IOUs linger",
                detail = "Forgetting small money owed to friends or family quietly strains relationships.",
                response = "Log exact repayment dates in your calendar and pay or communicate before they ever have to ask."
            ),
            GuideScenario(
                context = "Family Commitments",
                title = "Overpromising out of guilt",
                detail = "Saying 'yes' automatically to avoid awkwardness leads to repeated cancellations.",
                response = "Say a calm, honest 'let me check my schedule' before committing."
            )
        ),
        practicalSteps = listOf(
            "Under-promise slightly so you can deliver consistently without panic.",
            "Write every commitment into a single trusted list or calendar.",
            "If plans truly change, notify early with dignity and a concrete replacement plan."
        )
    ),
    ItemGuide(
        id = "md_fairness",
        category = GuideCategory.MUST_DO,
        arabicTitle = "الْعَدْل",
        title = "Act With Justice & Fairness",
        subtitle = "Applying the same standard of honesty to friends, strangers, and yourself.",
        overview = "Quranic justice (adl) does not bend for status, family loyalty, or personal benefit. Surah An-Nisa instructs us to stand firmly for fairness even if it goes against ourselves or those we love. Fair credit, transparent pricing, and evidence-based judgment create healthy workplaces and homes.",
        verses = listOf(
            GuideVerse(
                arabic = "يَا أَيُّهَا الَّذِينَ آمَنُوا كُونُوا قَوَّامِينَ بِالْقِسْطِ شُهَدَاءَ لِلَّهِ وَلَوْ عَلَىٰ أَنفُسِكُمْ",
                translation = "O you who have believed, stand firmly for justice as witnesses for God, even if against yourselves or parents and relatives.",
                ref = "Surah An-Nisa 4:135",
                lesson = "Real fairness stays steady even when bias or loyalty pulls the other way."
            ),
            GuideVerse(
                arabic = "إِنَّ اللَّهَ يَأْمُرُ بِالْعَدْلِ وَالْإِحْسَانِ",
                translation = "Indeed, God commands justice and excellence.",
                ref = "Surah An-Nahl 16:90",
                lesson = "Fairness is the baseline; generosity and grace elevate it."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Teamwork & Leadership",
                title = "Taking sole credit for shared work",
                detail = "Forgetting to name junior contributors or teammates silently breeds resentment.",
                response = "Credit colleagues publicly by name and assign tasks transparently."
            ),
            GuideScenario(
                context = "Business & Customers",
                title = "Hidden fees or biased reviews",
                detail = "Fine-print traps or unfair refunds violate trust for short-term profit.",
                response = "Price transparently and resolve customer disputes honestly on the facts."
            ),
            GuideScenario(
                context = "Home & Disputes",
                title = "Taking sides before hearing both stories",
                detail = "Reacting emotionally to the first version of events often causes unfair blame.",
                response = "Hear every perspective calmly before forming or sharing a conclusion."
            )
        ),
        practicalSteps = listOf(
            "Ask 'Would I call this fair if the roles were reversed?'",
            "Give full credit when others contribute to your success.",
            "Judge disagreements on verified facts rather than personality or mood."
        )
    ),
    ItemGuide(
        id = "md_gratitude",
        category = GuideCategory.MUST_DO,
        arabicTitle = "الشُّكْرُ وَالذِّكْر",
        title = "Pause for Remembrance & Gratitude",
        subtitle = "Training the heart to notice sufficiency instead of constant scarcity.",
        overview = "Comparison feeds greed and anxiety; remembrance (dhikr) and gratitude (shukr) restore steadiness. The Quran links gratefulness directly to abundance — not just material wealth, but deeper peace, contentment, and clarity in what you already hold.",
        verses = listOf(
            GuideVerse(
                arabic = "لَئِن شَكَرْتُمْ لَأَزِيدَنَّكُمْ",
                translation = "If you are grateful, I will surely increase you in favor.",
                ref = "Surah Ibrahim 14:7",
                lesson = "Gratitude multiplies both inner peace and wise appreciation of blessings."
            ),
            GuideVerse(
                arabic = "فَاذْكُرُونِي أَذْكُرْكُمْ وَاشْكُرُوا لِي وَلَا تَكْفُرُونِ",
                translation = "So remember Me; I will remember you. And be grateful to Me and do not deny Me.",
                ref = "Surah Al-Baqarah 2:152",
                lesson = "Conscious remembrance anchors you directly in divine care."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Social Comparison",
                title = "Feeling behind after viewing highlight reels",
                detail = "Seeing curated vacations, cars, or milestones triggers quiet envy.",
                response = "Mute accounts that provoke discontent and name three quiet, real blessings right in front of you."
            ),
            GuideScenario(
                context = "Everyday Relationships",
                title = "Taking helpers and loved ones for granted",
                detail = "Routine support from partners, parents, or coworkers easily goes unthanked.",
                response = "Send one specific, genuine thank-you message today describing what they did."
            )
        ),
        practicalSteps = listOf(
            "Take two screen-free minutes today to pause in quiet remembrance.",
            "Write or name three concrete blessings — health, safety, people, or small mercies.",
            "Thank one person directly today for something specific."
        )
    ),
    ItemGuide(
        id = "md_family",
        category = GuideCategory.MUST_DO,
        arabicTitle = "بِرُّ الْوَالِدَيْنِ",
        title = "Respect & Care for Parents & Family",
        subtitle = "Speaking with warmth, patience, and practical presence to those who raised you.",
        overview = "Immediately after worship of God, the Quran repeatedly places kindness to parents (birr al-walidayn). Even as responsibilities grow and opinions differ, lowering our voice, avoiding impatience, and offering consistent practical care preserve deep family dignity.",
        verses = listOf(
            GuideVerse(
                arabic = "وَقَضَىٰ رَبُّكَ أَلَّا تَعْبُدُوا إِلَّا إِيَّاهُ وَبِالْوَالِدَيْنِ إِحْسَانًا",
                translation = "And your Lord has decreed that you worship none but Him, and show excellence to parents.",
                ref = "Surah Al-Isra 17:23",
                lesson = "Kindness to parents sits among the very highest Quranic duties."
            ),
            GuideVerse(
                arabic = "وَوَصَّيْنَا الْإِنسَانَ بِوَالِدَيْهِ حَمَلَتْهُ أُمُّهُ وَهْنًا عَلَىٰ وَهْنٍ",
                translation = "And We have enjoined upon humanity care for parents — his mother carried him in weakness upon weakness.",
                ref = "Surah Luqman 31:14",
                lesson = "Remembering their sacrifices nurtures gentleness even during disagreements."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Generational Differences",
                title = "Disagreeing about career, tech, or choices",
                detail = "Sharp debates leave lasting hurt even when your reasoning is valid.",
                response = "Hold respectful boundaries calmly without sarcasm, eye-rolling, or raising your voice."
            ),
            GuideScenario(
                context = "Busy Adult Life",
                title = "Weeks passing with only hasty texts",
                detail = "Elders often miss simple conversation far more than expensive gifts.",
                response = "Schedule a regular unhurried call, listen without multitasking, and help practically with errands or tech."
            )
        ),
        practicalSteps = listOf(
            "Check in with parents or a close relative today without checking notifications simultaneously.",
            "Replace sighs or blunt answers with one gentle clarifying sentence.",
            "Remember that respect does not prevent calm, honest boundaries when needed."
        )
    ),
    ItemGuide(
        id = "md_giving",
        category = GuideCategory.MUST_DO,
        arabicTitle = "الْإِنْفَاق",
        title = "Give & Support People in Need",
        subtitle = "Sharing clean wealth, food, skills, and time with dignity and privacy.",
        overview = "Generosity in the Quran purifies both wealth and ego. Giving what is good — not leftovers you despise — and keeping charity discreet whenever possible protects the recipient's dignity and keeps your own intention pure.",
        verses = listOf(
            GuideVerse(
                arabic = "يَا أَيُّهَا الَّذِينَ آمَنُوا أَنفِقُوا مِن طَيِّبَاتِ مَا كَسَبْتُمْ",
                translation = "O you who have believed, spend from the good things which you have earned.",
                ref = "Surah Al-Baqarah 2:267",
                lesson = "Give quality help that genuinely respects the person receiving it."
            ),
            GuideVerse(
                arabic = "وَإِن تُخْفُوهَا وَتُؤْتُوهَا الْفُقَرَاءَ فَهُوَ خَيْرٌ لَّكُمْ",
                translation = "And if you conceal charity and give it to the poor, it is better for you.",
                ref = "Surah Al-Baqarah 2:271",
                lesson = "Quiet generosity guards against showing off and honors the receiver's pride."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Online Culture",
                title = "Filming charity for likes or views",
                detail = "Posting people's vulnerability for content reduces dignity to clout.",
                response = "Donate quietly or anonymously, and encourage others with general principles rather than spotlighting recipients."
            ),
            GuideScenario(
                context = "Early Career or Tight Budget",
                title = "Thinking you have to be wealthy to give",
                detail = "Waiting until 'later' often delays generosity indefinitely.",
                response = "Give what fits honestly — a shared meal, CV review, tutoring hour, or small recurring donation."
            )
        ),
        practicalSteps = listOf(
            "Automate even a modest monthly transfer to a transparent, trusted cause.",
            "Share skills or mentorship with one person trying to grow.",
            "Ensure every gift protects the dignity of the person receiving it."
        )
    ),
    ItemGuide(
        id = "md_kind_speech",
        category = GuideCategory.MUST_DO,
        arabicTitle = "الْقَوْلُ الْحَسَن",
        title = "Use Calm, Respectful Speech",
        subtitle = "Speaking with honesty and courtesy across chats, meetings, and hard talks.",
        overview = "Words build bridges or burn them permanently. The Quran calls speech 'that which is best' — meaning truthfulness paired with respect. Being firm on ideas never requires belittling the human being across from you.",
        verses = listOf(
            GuideVerse(
                arabic = "وَقُولُوا لِلنَّاسِ حُسْنًا",
                translation = "And speak kindly to people.",
                ref = "Surah Al-Baqarah 2:83",
                lesson = "Courtesy is owed to all people, not only those who agree with us."
            ),
            GuideVerse(
                arabic = "وَقُل لِّعِبَادِي يَقُولُوا الَّتِي هِيَ أَحْسَنُ",
                translation = "And tell My servants to say that which is best; indeed, Satan sows discord among them.",
                ref = "Surah Al-Isra 17:53",
                lesson = "Harsh wording fuels unnecessary division even when your point is right."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Code Reviews & Meetings",
                title = "Delivering blunt criticism that humiliates",
                detail = "Sarcastic feedback shuts down honesty and harms morale.",
                response = "Critique the work clearly and suggest an improvement while keeping respect intact."
            ),
            GuideScenario(
                context = "Service Workers",
                title = "Snapping during delays or errors",
                detail = "Waiters, drivers, and support agents often absorb stress they didn't create.",
                response = "State the problem politely and remember their dignity matters as much as yours."
            )
        ),
        practicalSteps = listOf(
            "Remove sarcasm from written messages where tone easily reads cold.",
            "Address behavior and facts — never attack someone's character.",
            "Greet people warmly and thank them sincerely."
        )
    ),
    ItemGuide(
        id = "md_clean_wealth",
        category = GuideCategory.MUST_DO,
        arabicTitle = "الْكَسْبُ الطَّيِّب",
        title = "Earn Cleanly & Avoid Waste",
        subtitle = "Financial balance between wasteful excess and anxious stinginess.",
        overview = "Healthy stewardship in the Quran walks the middle path: earn transparently through genuine value, spend thoughtfully without waste, and avoid hoarding out of fear. Clean money brings far greater peace than inflated income built on deception.",
        verses = listOf(
            GuideVerse(
                arabic = "وَالَّذِينَ إِذَا أَنفَقُوا لَمْ يُسْرِفُوا وَلَمْ يَقْتُرُوا وَكَانَ بَيْنَ ذَٰلِكَ قَوَامًا",
                translation = "And those who, when they spend, are neither extravagant nor stingy, but hold a just balance between them.",
                ref = "Surah Al-Furqan 25:67",
                lesson = "Balance protects both future stability and generous living."
            ),
            GuideVerse(
                arabic = "وَلَا تَأْكُلُوا أَمْوَالَكُم بَيْنَكُم بِالْبَاطِلِ",
                translation = "And do not consume one another's wealth unjustly.",
                ref = "Surah Al-Baqarah 2:188",
                lesson = "Integrity in income matters just as much as charity afterward."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Everyday Spending",
                title = "Impulse shopping driven by ads or stress",
                detail = "One-click checkouts accumulate clutter, debt, and wasted food.",
                response = "Apply a 24-hour pause on non-essential purchases and meal-plan around food already in the kitchen."
            ),
            GuideScenario(
                context = "Side Hustles & Business",
                title = "Selling hype instead of real value",
                detail = "Misleading marketing or junk fees damage long-term reputation and conscience.",
                response = "Ensure every customer leaves feeling they received honest, fair value."
            )
        ),
        practicalSteps = listOf(
            "Finish leftovers or freeze meals before ordering fresh takeout.",
            "Audit one unused recurring subscription this month.",
            "Keep business expenses, invoices, and taxes cleanly documented."
        )
    ),
    ItemGuide(
        id = "md_humility",
        category = GuideCategory.MUST_DO,
        arabicTitle = "التَّوَاضُع",
        title = "Walk With Humility & Forgive Slights",
        subtitle = "Strength without arrogance, grace without keeping score.",
        overview = "The Quran describes the servants of the Most Merciful as walking gently upon the earth and responding to ignorance with peace. Humility lets you learn faster, admit mistakes cleanly, and forgive minor offenses before bitterness takes root.",
        verses = listOf(
            GuideVerse(
                arabic = "وَعِبَادُ الرَّحْمَٰنِ الَّذِينَ يَمْشُونَ عَلَى الْأَرْضِ هَوْنًا",
                translation = "And the servants of the Most Merciful are those who walk upon the earth humbly.",
                ref = "Surah Al-Furqan 25:63",
                lesson = "Quiet confidence never needs to overshadow or look down on others."
            ),
            GuideVerse(
                arabic = "وَالْكَاظِمِينَ الْغَيْظَ وَالْعَافِينَ عَنِ النَّاسِ",
                translation = "Those who restrain anger and pardon people — and God loves the doers of good.",
                ref = "Surah Ali 'Imran 3:134",
                lesson = "Letting go of petty slights frees your own heart first."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Being Corrected",
                title = "Getting defensive when someone spots your error",
                detail = "Ego wants to save face even when admitting fault solves everything in 10 seconds.",
                response = "Say simply: 'Good catch — thank you, I'll fix that.' Watch how quickly trust deepens."
            ),
            GuideScenario(
                context = "Everyday Friction",
                title = "Someone cuts you off or forgets a courtesy",
                detail = "Holding grudges over minor human lapses poisons your mood for hours.",
                response = "Release it quietly and save your energy for issues that genuinely matter."
            )
        ),
        practicalSteps = listOf(
            "Acknowledge one thing you still want to learn from someone younger or less senior.",
            "Apologize cleanly without attaching 'but you also...' excuses.",
            "Forgive one minor annoyance today without announcing it."
        )
    ),
    ItemGuide(
        id = "md_verify",
        category = GuideCategory.MUST_DO,
        arabicTitle = "التَّثَبُّتُ وَالْعِلْم",
        title = "Seek Knowledge & Verify Facts",
        subtitle = "Intellectual honesty in an age of viral clips, rumors, and AI content.",
        overview = "The Quran repeatedly urges believers to ask for increased knowledge and warns strictly against speaking or acting without verification. In a world saturated with edited screenshots, clickbait headlines, and AI hallucinations, checking facts is a daily spiritual responsibility.",
        verses = listOf(
            GuideVerse(
                arabic = "وَلَا تَقْفُ مَا لَيْسَ لَكَ بِهِ عِلْمٌ",
                translation = "And do not pursue that of which you have no knowledge.",
                ref = "Surah Al-Isra 17:36",
                lesson = "Sharing unverified claims makes you accountable for the confusion they cause."
            ),
            GuideVerse(
                arabic = "وَقُل رَّبِّ زِدْنِي عِلْمًا",
                translation = "And say: My Lord, increase me in knowledge.",
                ref = "Surah Ta-Ha 20:114",
                lesson = "Lifelong curiosity keeps faith thoughtful, open, and grounded."
            )
        ),
        scenarios = listOf(
            GuideScenario(
                context = "Viral News & WhatsApp",
                title = "Forwarding emotional posts instantly",
                detail = "Outrage screenshots often lack context, dates, or authentic sources.",
                response = "Check two reliable primary sources before forwarding — or leave it unshared."
            ),
            GuideScenario(
                context = "Religious & Health Claims",
                title = "Trusting unverified advice clips",
                detail = "Confident speakers online can spread inaccurate health or spiritual claims.",
                response = "Read the actual Quran verse in context and verify health advice with qualified professionals."
            )
        ),
        practicalSteps = listOf(
            "Read past the headline before reacting or commenting.",
            "Verify dates, sources, and primary quotes before sharing anything.",
            "Spend 10 minutes learning something genuinely beneficial today."
        )
    )
)
