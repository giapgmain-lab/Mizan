package com.example.i18n

// Full localized checklist packs for 10 global languages: fr, es, hi, zh, ru, pt, de, sw, ha, ta
internal val GLOBAL_CHECKLIST_I18N: Map<AppLanguage, ChecklistLocaleBundle> = mapOf(
    AppLanguage.FR to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "Esprit", "INTEGRITY" to "Intégrité", "FINANCE" to "Finance", "SPEECH" to "Parole", "BALANCE" to "Équilibre"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("Fajr", "Aube", "Commencez dans le calme avant les e-mails ou réseaux."),
            "dhuhr" to LocalizedPrayer("Dhuhr", "Midi", "Prenez 10 minutes calmes pour recentrer votre journée."),
            "asr" to LocalizedPrayer("Asr", "Après-midi", "Protégez cette pause quand la fatigue monte."),
            "maghrib" to LocalizedPrayer("Maghrib", "Coucher", "Passez du travail à la famille et à la gratitude."),
            "isha" to LocalizedPrayer("Isha", "Nuit", "Clôturez la journée en paix avant les écrans nocturnes.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("Prenez 3 respirations calmes avant votre téléphone", "Le silence stabilise l'attention avant le bruit numérique."),
            "t2" to LocalizedTask("Tenez une petite promesse envers vous-même", "Les petits engagements bâtissent la confiance."),
            "t3" to LocalizedTask("Fermez l'application pour éviter de défiler", "Réduire la distraction bat la simple volonté."),
            "t4" to LocalizedTask("Attendez 2 secondes avant de répondre à un message tendu", "Une pause transforme la réaction en réponse sage."),
            "t5" to LocalizedTask("Fixez une heure pour couper vos écrans ce soir", "Le repos protège la clarté et la patience de demain.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("Pratiquer l'honnêteté et la vérité", "Partagez des faits exacts sans exagération."),
            "md_promises" to LocalizedMustDo("Tenir ses promesses et délais", "Livrez à temps ou prévenez tôt."),
            "md_fairness" to LocalizedMustDo("Agir avec justice et équité", "Reconnaissez le mérite et jugez sur les faits."),
            "md_gratitude" to LocalizedMustDo("Pause de rappel et gratitude", "Prenez deux instants sans écran pour remercier."),
            "md_family" to LocalizedMustDo("Respecter et aider parents et famille", "Écoutez avec patience et soutenez concrètement."),
            "md_giving" to LocalizedMustDo("Donner et soutenir les nécessiteux", "Aidez discrètement sans chercher les éloges."),
            "md_kind_speech" to LocalizedMustDo("Parler avec calme et respect", "Gardez des propos courtois en message et réunion."),
            "md_clean_wealth" to LocalizedMustDo("Gagner honnêtement et éviter le gaspillage", "Dépensez avec mesure et ne jetez pas de nourriture."),
            "md_humility" to LocalizedMustDo("Rester humble et pardonner", "Assumez vos erreurs sans excuses défensives."),
            "md_verify" to LocalizedMustDo("Apprendre et vérifier les faits", "Vérifiez toute nouvelle avant de la partager.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("Ego, statut ou quête d'approbation", "Ex : céder ses principes pour des likes.", "Coupez les métriques d'ego 24 h."),
            "ma_deception" to LocalizedMustAvoid("Mensonge, fraude ou manipulation", "Ex : fausser un rapport ou cacher un défaut.", "Corrigez une inexactitude aujourd'hui."),
            "ma_backbiting" to LocalizedMustAvoid("Médisance, ragots ou moquerie", "Ex : critiquer un collègue en groupe.", "Coupez le fil de ragots."),
            "ma_usury" to LocalizedMustAvoid("Usure ou profit abusif", "Ex : imposer des intérêts écrasants.", "Gardez des conditions justes."),
            "ma_cheating" to LocalizedMustAvoid("Triche ou salaire retenu", "Ex : gonfler des frais ou retarder un paiement.", "Payez ce qui est dû rapidement."),
            "ma_parents_neglect" to LocalizedMustAvoid("Dureté envers les parents", "Ex : s'emporter sous le stress.", "Envoyez des excuses ou un appel calme."),
            "ma_indecency" to LocalizedMustAvoid("Dépasser la pudeur numérique", "Ex : navigation ou messages déplacés.", "Activez des limites d'applis ce soir."),
            "ma_intoxicants" to LocalizedMustAvoid("Alcool ou substances altérant l'esprit", "Ex : habitudes nuisant au jugement.", "Marchez, buvez de l'eau et priez."),
            "ma_aggression" to LocalizedMustAvoid("Colère, harcèlement ou tort", "Ex : messages impulsifs ou intimidation.", "Brouillonnez et attendez 15 minutes."),
            "ma_waste_envy" to LocalizedMustAvoid("Gaspillage, avidité ou envie", "Ex : jeter des repas ou se comparer.", "Désabonnez-vous de 3 comptes comparatifs."),
            "ma_rumors" to LocalizedMustAvoid("Rumeurs non vérifiées", "Ex : transférer une vidéo virale sans preuve.", "Vérifiez deux sources ou gardez le silence."),
            "ma_corruption" to LocalizedMustAvoid("Corruption, favoritisme ou trahison", "Ex : pots-de-vin ou fuites privées.", "Protégez la confidentialité.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "Action :", prayed = "Faite", done = "Fait", slip = "Écart", clear = "Clair", each = "chacun",
            secPrayers = "Prières obligatoires", secAvoid = "Un interdit a-t-il été franchi ?", secMustDo = "Devoirs quotidiens",
            secFocus = "Actions prioritaires", secRecovery = "Actions de reprise", tapBoundary = "Appuyez seulement si une limite a été franchie",
            resetPlanActive = "Plan de reprise actif", resetSub = "Pénalité appliquée. Stoppez les déclencheurs ci-dessous.",
            priorityGuardrails = "Garde-fous prioritaires", buildReset = "Créer un plan de reprise", refreshReset = "Actualiser",
            exitReset = "Quitter", buildingReset = "Création de votre plan coranique...",
            boundariesClear = "Limites tenues :", adaptFocus = "Adapter les actions",
            adaptTitle = "Comment est votre énergie ?", adaptSub = "Prières et limites restent fixes.",
            keepActions = "Garder les actions actuelles", lowDesc = "Étapes essentielles par faible énergie.",
            steadyDesc = "Engagements quotidiens équilibrés.", energizedDesc = "Actions ciblées pour avancer plus vite.",
            preparing = "Préparation de votre liste coranique...", adjusting = "Ajustement des actions restantes...",
            resetsLabel = "Reprises", resetAtLabel = "seuil", triggersReset = "active le plan", penAbbr = "pén.",
            dykBadge = "Le saviez-vous ?", dykNext = "Verset suivant"
        )
    ),
    AppLanguage.ES to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "Mente", "INTEGRITY" to "Integridad", "FINANCE" to "Finanzas", "SPEECH" to "Habla", "BALANCE" to "Equilibrio"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("Fajr", "Alba", "Empieza con calma antes de correos o redes."),
            "dhuhr" to LocalizedPrayer("Dhuhr", "Mediodía", "Toma 10 minutos tranquilos para reenfocarte."),
            "asr" to LocalizedPrayer("Asr", "Tarde", "Protege esta pausa cuando aumenta el cansancio."),
            "maghrib" to LocalizedPrayer("Maghrib", "Atardecer", "Pasa del trabajo a la familia y la gratitud."),
            "isha" to LocalizedPrayer("Isha", "Noche", "Cierra el día en paz antes del scroll nocturno.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("Respira 3 veces con calma antes del móvil", "El silencio centra tu atención antes del ruido."),
            "t2" to LocalizedTask("Cumple una pequeña promesa contigo mismo", "Los pequeños compromisos crean confianza."),
            "t3" to LocalizedTask("Cierra la app para evitar el scroll sin fin", "Reducir tentaciones funciona mejor que forzar."),
            "t4" to LocalizedTask("Espera 2 segundos antes de responder un mensaje tenso", "Una pausa convierte la reacción en sabiduría."),
            "t5" to LocalizedTask("Fija una hora para apagar pantallas esta noche", "Descansar protege la claridad de mañana.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("Practicar honestidad y verdad", "Comparte datos exactos sin exagerar."),
            "md_promises" to LocalizedMustDo("Cumplir promesas y plazos", "Entrega a tiempo o avisa con antelación."),
            "md_fairness" to LocalizedMustDo("Actuar con justicia y equidad", "Reconoce el mérito y juzga con hechos."),
            "md_gratitude" to LocalizedMustDo("Pausa de recuerdo y gratitud", "Dos momentos sin pantalla para agradecer."),
            "md_family" to LocalizedMustDo("Respetar y cuidar a padres y familia", "Escucha con paciencia y apoya de verdad."),
            "md_giving" to LocalizedMustDo("Dar y apoyar a quien lo necesita", "Ayuda en silencio sin buscar aplausos."),
            "md_kind_speech" to LocalizedMustDo("Hablar con calma y respeto", "Mantén cortesía en mensajes y reuniones."),
            "md_clean_wealth" to LocalizedMustDo("Ganar honestamente y evitar el derroche", "Gasta con equilibrio y no desperdicies comida."),
            "md_humility" to LocalizedMustDo("Actuar con humildad y perdonar", "Admite errores sin excusas defensivas."),
            "md_verify" to LocalizedMustDo("Buscar saber y verificar hechos", "Confirma las noticias antes de reenviarlas.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("Ego, estatus o búsqueda de fama", "Ej.: ceder principios por likes.", "Apaga métricas de vanidad 24 h."),
            "ma_deception" to LocalizedMustAvoid("Mentira, fraude o engaño", "Ej.: alterar informes u ocultar fallos.", "Corrige hoy una afirmación inexacta."),
            "ma_backbiting" to LocalizedMustAvoid("Murmuración, chisme o burla", "Ej.: criticar a colegas en chats.", "Silencia el grupo de chismes."),
            "ma_usury" to LocalizedMustAvoid("Usura o ganancia abusiva", "Ej.: cobrar intereses excesivos.", "Mantén tratos justos y claros."),
            "ma_cheating" to LocalizedMustAvoid("Trampa o retener pagos", "Ej.: inflar gastos o retrasar salarios.", "Paga lo debido puntualmente."),
            "ma_parents_neglect" to LocalizedMustAvoid("Dureza con los padres", "Ej.: responder mal por estrés.", "Pide disculpas o llama 5 minutos."),
            "ma_indecency" to LocalizedMustAvoid("Cruzar límites de pudor digital", "Ej.: navegación o mensajes impropios.", "Activa límites y deja el móvil fuera."),
            "ma_intoxicants" to LocalizedMustAvoid("Intoxicantes o abusos", "Ej.: sustancias que nublan el juicio.", "Camina, bebe agua y ora."),
            "ma_aggression" to LocalizedMustAvoid("Ira, acoso o daño", "Ej.: mensajes furiosos o intimidación.", "Guarda el borrador 15 minutos."),
            "ma_waste_envy" to LocalizedMustAvoid("Derroche, codicia o envidia", "Ej.: tirar comida o compararte.", "Deja de seguir 3 cuentas de comparación."),
            "ma_rumors" to LocalizedMustAvoid("Difundir rumores sin pruebas", "Ej.: reenviar clips virales sin revisar.", "Verifica dos fuentes o guarda silencio."),
            "ma_corruption" to LocalizedMustAvoid("Soborno, favoritismo o traición", "Ej.: comisiones ilícitas o filtrar secretos.", "Protege la confidencialidad.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "Paso:", prayed = "Hecha", done = "Hecho", slip = "Fallo", clear = "Bien", each = "c/u",
            secPrayers = "Oraciones obligatorias", secAvoid = "¿Se cruzó algún límite?", secMustDo = "Lista diaria",
            secFocus = "Acciones de enfoque", secRecovery = "Acciones de recuperación", tapBoundary = "Toca solo si cruzaste un límite hoy",
            resetPlanActive = "Plan de reinicio activo", resetSub = "Penalización aplicada. Detén los detonantes abajo.",
            priorityGuardrails = "Límites prioritarios", buildReset = "Crear plan de reinicio", refreshReset = "Actualizar",
            exitReset = "Salir", buildingReset = "Creando tu plan coránico...",
            boundariesClear = "Límites claros:", adaptFocus = "Adaptar acciones",
            adaptTitle = "¿Cómo está tu energía hoy?", adaptSub = "Oraciones y límites permanecen fijos.",
            keepActions = "Mantener acciones", lowDesc = "Pasos esenciales con poca energía.",
            steadyDesc = "Compromisos diarios equilibrados.", energizedDesc = "Acciones para mayor impulso.",
            preparing = "Preparando tu lista coránica...", adjusting = "Ajustando acciones restantes...",
            resetsLabel = "Reinicios", resetAtLabel = "límite", triggersReset = "activa el plan", penAbbr = "pen.",
            dykBadge = "¿Sabías que?", dykNext = "Siguiente verso"
        )
    ),
    AppLanguage.HI to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "मन", "INTEGRITY" to "ईमानदारी", "FINANCE" to "वित्त", "SPEECH" to "वाणी", "BALANCE" to "संतुलन"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("फ़ज्र", "भोर", "ईमेल या सोशल मीडिया से पहले शांत शुरुआत करें।"),
            "dhuhr" to LocalizedPrayer("ज़ुहर", "दोपहर", "काम के बीच 10 मिनट का शांत विराम लें।"),
            "asr" to LocalizedPrayer("अस्र", "शाम पहले", "थकान बढ़ने पर इस विराम की रक्षा करें।"),
            "maghrib" to LocalizedPrayer("मग़रिब", "सूर्यास्त", "काम से परिवार और कृतज्ञता की ओर लौटें।"),
            "isha" to LocalizedPrayer("इशा", "रात", "देर रात स्क्रॉलिंग से पहले शांति से दिन समाप्त करें।")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("फ़ोन खोलने से पहले 3 शांत साँसें लें", "शांति डिजिटल शोर से पहले ध्यान स्थिर करती है।"),
            "t2" to LocalizedTask("खुद से किया एक छोटा वादा पूरा करें", "छोटी प्रतिबद्धताएँ आत्मविश्वास बनाती हैं।"),
            "t3" to LocalizedTask("ऐप बंद कर अनावश्यक स्क्रॉलिंग से बचें", "ध्यान भटकाने वाले साधन हटाना आसान होता है।"),
            "t4" to LocalizedTask("कठिन संदेश का जवाब देने से पहले 2 सेकंड रुकें", "थोड़ा ठहराव प्रतिक्रिया को समझदारी में बदलता है।"),
            "t5" to LocalizedTask("आज रात काम की स्क्रीन बंद करने का समय तय करें", "विश्राम कल के धैर्य और स्पष्टता को बचाता है।")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("सत्य और ईमानदारी का अभ्यास", "सही जानकारी दें और बढ़ा-चढ़ाकर न कहें।"),
            "md_promises" to LocalizedMustDo("वादे और समयसीमा निभाएँ", "समय पर काम करें या पहले सूचित करें।"),
            "md_fairness" to LocalizedMustDo("न्याय और निष्पक्षता से काम करें", "सही श्रेय दें और तथ्यों पर निर्णय लें।"),
            "md_gratitude" to LocalizedMustDo("स्मरण और कृतज्ञता के लिए रुकें", "स्क्रीन-मुक्त दो क्षणों में धन्यवाद दें।"),
            "md_family" to LocalizedMustDo("माता-पिता व परिवार का सम्मान करें", "धैर्य से सुनें और वास्तविक सहयोग दें।"),
            "md_giving" to LocalizedMustDo("ज़रूरतमंदों की सहायता करें", "बिना दिखावे के चुपचाप दान करें।"),
            "md_kind_speech" to LocalizedMustDo("शांत व सम्मानजनक वाणी रखें", "संदेशों और बैठकों में विनम्र रहें।"),
            "md_clean_wealth" to LocalizedMustDo("सच्ची कमाई और अपव्यय से बचें", "संतुलित खर्च करें और भोजन न फेंकें।"),
            "md_humility" to LocalizedMustDo("विनम्रता रखें और क्षमा करें", "बिना बहाने गलती स्वीकारें और शांत रहें।"),
            "md_verify" to LocalizedMustDo("ज्ञान लें और तथ्यों की जाँच करें", "साझा करने से पहले खबर सत्यापित करें।")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("अहंकार, दिखावा या पद का मोह", "उदाहरण: लाइक के लिए सिद्धांत छोड़ना।", "24 घंटे वैनिटी मीट्रिक्स बंद रखें।"),
            "ma_deception" to LocalizedMustAvoid("झूठ, धोखा या भ्रम फैलाना", "उदाहरण: गलत रिपोर्ट या दोष छुपाना।", "आज एक गलत बात सीधे सुधारें।"),
            "ma_backbiting" to LocalizedMustAvoid("चुगली, गपशप या उपहास", "उदाहरण: ग्रुप चैट में बुराई करना।", "गपशप ग्रुप म्यूट करें।"),
            "ma_usury" to LocalizedMustAvoid("शोषणकारी ब्याज या मुनाफ़ा", "उदाहरण: ज़रूरतमंद पर भारी ब्याज।", "शर्तें निष्पक्ष और स्पष्ट रखें।"),
            "ma_cheating" to LocalizedMustAvoid("धोखाधड़ी या वेतन रोकना", "उदाहरण: खर्च बढ़ाकर दिखाना।", "बकाया समय पर चुकाएँ।"),
            "ma_parents_neglect" to LocalizedMustAvoid("माता-पिता के प्रति कठोरता", "उदाहरण: तनाव में झल्लाना।", "आज क्षमा माँगें या 5 मिनट बात करें।"),
            "ma_indecency" to LocalizedMustAvoid("डिजिटल मर्यादा का उल्लंघन", "उदाहरण: अनुचित ब्राउज़िंग या संदेश।", "ऐप सीमा लगाएँ और फ़ोन बाहर रखें।"),
            "ma_intoxicants" to LocalizedMustAvoid("नशीले पदार्थों का सेवन", "उदाहरण: निर्णय बिगाड़ने वाली लत।", "टहलें, पानी पिएँ और प्रार्थना करें।"),
            "ma_aggression" to LocalizedMustAvoid("क्रोध, धमकाना या क्षति पहुँचाना", "उदाहरण: गुस्से में संदेश भेजना।", "जवाब ड्राफ्ट करें और 15 मिनट रुकें।"),
            "ma_waste_envy" to LocalizedMustAvoid("अपव्यय, लालच या ईर्ष्या", "उदाहरण: खाना फेंकना या तुलना करना।", "3 तुलना वाले खाते अनफ़ॉलो करें।"),
            "ma_rumors" to LocalizedMustAvoid("बिना जाँचे अफ़वाह फैलाना", "उदाहरण: वायरल क्लिप बिना जाँचे भेजना।", "दो स्रोतों से जाँचें या शांत रहें।"),
            "ma_corruption" to LocalizedMustAvoid("रिश्वत, पक्षपात या विश्वासघात", "उदाहरण: गोपनीय बातें लीक करना।", "गोपनीयता सुरक्षित रखें।")
        ),
        ui = ChecklistUiStrings(
            resetStep = "सुधार कदम:", prayed = "पूर्ण", done = "पूर्ण", slip = "चूक", clear = "साफ़", each = "प्रत्येक",
            secPrayers = "अनिवार्य प्रार्थनाएँ", secAvoid = "क्या कोई सीमा टूटी?", secMustDo = "दैनिक कर्तव्य सूची",
            secFocus = "आज के मुख्य कार्य", secRecovery = "पुनर्प्राप्ति कार्य", tapBoundary = "सीमा टूटने पर ही टैप करें",
            resetPlanActive = "रीसेट योजना सक्रिय", resetSub = "कटौती लागू। नीचे दिए गए कारण रोकें।",
            priorityGuardrails = "प्राथमिक सीमाएँ", buildReset = "रीसेट योजना बनाएँ", refreshReset = "अपडेट करें",
            exitReset = "बाहर निकलें", buildingReset = "आपकी क़ुरआनी योजना बन रही है...",
            boundariesClear = "सुरक्षित सीमाएँ:", adaptFocus = "कार्य समायोजित करें",
            adaptTitle = "आज आपकी ऊर्जा कैसी है?", adaptSub = "प्रार्थनाएँ और सीमाएँ स्थिर रहेंगी।",
            keepActions = "वर्तमान कार्य रखें", lowDesc = "कम ऊर्जा के लिए आवश्यक कदम।",
            steadyDesc = "संतुलित दैनिक कार्य।", energizedDesc = "अधिक गति के लिए केंद्रित कार्य।",
            preparing = "आपकी दैनिक क़ुरआनी सूची तैयार हो रही है...", adjusting = "शेष कार्य समायोजित हो रहे हैं...",
            resetsLabel = "रीसेट", resetAtLabel = "सीमा", triggersReset = "रीसेट शुरू करता है", penAbbr = "कटौती",
            dykBadge = "क्या आप जानते हैं?", dykNext = "अगली आयत"
        )
    ),
    AppLanguage.ZH to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "心境", "INTEGRITY" to "诚信", "FINANCE" to "财务", "SPEECH" to "言语", "BALANCE" to "平衡"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("晨礼", "黎明", "在查看邮件或社交前安静开启清晨。"),
            "dhuhr" to LocalizedPrayer("晌礼", "正午", "留出10分钟安静时间恢复专注。"),
            "asr" to LocalizedPrayer("晡礼", "午后", "疲惫升起时守住下午的停顿。"),
            "maghrib" to LocalizedPrayer("昏礼", "日落", "从工作切换回家庭与感恩。"),
            "isha" to LocalizedPrayer("宵礼", "夜晚", "睡前刷屏前以真诚与安宁结束一天。")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("解锁手机前深呼吸3次", "数字噪音前，宁静能让注意力归位。"),
            "t2" to LocalizedTask("完成一个对自己的小承诺", "守住小承诺能重建自信。"),
            "t3" to LocalizedTask("关闭应用避免无意义刷屏", "减少诱惑比单靠意志更有效。"),
            "t4" to LocalizedTask("回复紧张消息前停顿2秒", "短暂留白让情绪反应变成理性回应。"),
            "t5" to LocalizedTask("今晚设定关闭工作屏幕的时间", "充足休息守护明天的清晰与耐心。")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("践行诚实与真实", "分享准确数据，不夸大其词。"),
            "md_promises" to LocalizedMustDo("信守承诺与期限", "按时交付，延期提前沟通。"),
            "md_fairness" to LocalizedMustDo("公正公平待人", "如实肯定他人，基于事实判断。"),
            "md_gratitude" to LocalizedMustDo("停下纪念与感恩", "留出两个无屏幕时刻表达感谢。"),
            "md_family" to LocalizedMustDo("孝敬并关心父母家人", "耐心倾听并给予实际支持。"),
            "md_giving" to LocalizedMustDo("施舍并帮助需要的人", "低调行善，不求炫耀。"),
            "md_kind_speech" to LocalizedMustDo("言语温和且尊重", "在消息和会议中保持礼貌。"),
            "md_clean_wealth" to LocalizedMustDo("正当谋生避免浪费", "适度消费，不浪费食物。"),
            "md_humility" to LocalizedMustDo("保持谦逊并宽恕", "坦诚认错，不找借口。"),
            "md_verify" to LocalizedMustDo("求知并核实事实", "转发前先核实信息真伪。")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("傲慢、炫耀与追逐名利", "例：为点赞牺牲原则。", "关闭虚荣指标24小时。"),
            "ma_deception" to LocalizedMustAvoid("谎言、欺诈或误导", "例：伪造数据或隐瞒缺陷。", "今天直接更正一句不实表述。"),
            "ma_backbiting" to LocalizedMustAvoid("背后议论、八卦或嘲讽", "例：在群聊里贬低同事。", "将八卦群静音。"),
            "ma_usury" to LocalizedMustAvoid("高利贷或剥削性牟利", "例：向困境者收取苛刻利息。", "保持借贷与定价公平。"),
            "ma_cheating" to LocalizedMustAvoid("欺骗或拖欠报酬", "例：虚报费用或克扣工资。", "及时结清应付款项。"),
            "ma_parents_neglect" to LocalizedMustAvoid("对父母粗暴或疏远", "例：因压力发火或忽略联系。", "今天道歉或简短问候。"),
            "ma_indecency" to LocalizedMustAvoid("越过数字端庄界限", "例：深夜不当浏览或私信。", "开启应用限制并把手机放卧室外。"),
            "ma_intoxicants" to LocalizedMustAvoid("饮酒或麻醉滥用", "例：削弱判断力的不良习惯。", "用散步、喝水和祈祷替代。"),
            "ma_aggression" to LocalizedMustAvoid("愤怒、欺凌或伤害", "例：情绪化发送辱骂消息。", "先写草稿等待15分钟。"),
            "ma_waste_envy" to LocalizedMustAvoid("浪费、贪婪或嫉妒", "例：丢弃食物或攀比生活。", "取关3个引发攀比的账号。"),
            "ma_rumors" to LocalizedMustAvoid("传播未经核实的谣言", "例：盲目转发争议视频。", "核实两个来源或保持沉默。"),
            "ma_corruption" to LocalizedMustAvoid("贿赂、偏袒或失信", "例：收受回扣或泄露机密。", "严守隐私，回避利益冲突。")
        ),
        ui = ChecklistUiStrings(
            resetStep = "重置步骤：", prayed = "已礼", done = "已完成", slip = "越界", clear = "良好", each = "每项",
            secPrayers = "每日必礼", secAvoid = "今天有越界吗？", secMustDo = "每日必做清单",
            secFocus = "今日专注行动", secRecovery = "恢复行动", tapBoundary = "仅在今天越界时点击",
            resetPlanActive = "重置计划已启用", resetSub = "已应用扣分，请先制止以下诱因。",
            priorityGuardrails = "优先防线", buildReset = "生成重置计划", refreshReset = "刷新计划",
            exitReset = "退出重置", buildingReset = "正在生成古兰经重置计划...",
            boundariesClear = "守住界限：", adaptFocus = "调整专注行动",
            adaptTitle = "今天精力如何？", adaptSub = "礼拜与界限保持不变，仅调整额外行动。",
            keepActions = "保留当前行动", lowDesc = "低精力日的核心步骤。",
            steadyDesc = "均衡的日常承诺。", energizedDesc = "更有动力时的进阶行动。",
            preparing = "正在准备每日古兰经清单...", adjusting = "正在调整剩余行动...",
            resetsLabel = "重置", resetAtLabel = "触发线", triggersReset = "触发重置计划", penAbbr = "扣",
            dykBadge = "你知道吗？", dykNext = "下一节经文"
        )
    ),
    AppLanguage.RU to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "Разум", "INTEGRITY" to "Честность", "FINANCE" to "Финансы", "SPEECH" to "Речь", "BALANCE" to "Баланс"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("Фаджр", "Рассвет", "Начните утро спокойно до почты и соцсетей."),
            "dhuhr" to LocalizedPrayer("Зухр", "Полдень", "Сделайте 10-минутную тихую паузу для фокуса."),
            "asr" to LocalizedPrayer("Аср", "После полудня", "Сохраните опору, когда растёт усталость."),
            "maghrib" to LocalizedPrayer("Магриб", "Закат", "Перейдите от работы к семье и благодарности."),
            "isha" to LocalizedPrayer("Иша", "Ночь", "Завершите день с миром до ночного скроллинга.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("Сделайте 3 спокойных вдоха до разблокировки", "Тишина возвращает фокус до цифрового шума."),
            "t2" to LocalizedTask("Выполните одно маленькое обещание себе", "Малые шаги укрепляют доверие к себе."),
            "t3" to LocalizedTask("Закройте приложение вместо бесцельного скролла", "Меньше соблазнов — проще держаться."),
            "t4" to LocalizedTask("Подождите 2 секунды перед напряжённым ответом", "Пауза превращает реакцию в мудрый ответ."),
            "t5" to LocalizedTask("Задайте время выключения рабочих экранов", "Отдых защищает ясность и терпение завтра.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("Практиковать честность и правду", "Делитесь точными фактами без преувеличений."),
            "md_promises" to LocalizedMustDo("Держать обещания и сроки", "Выполняйте вовремя или предупреждайте заранее."),
            "md_fairness" to LocalizedMustDo("Поступать справедливо", "Отмечайте заслуги и судите по фактам."),
            "md_gratitude" to LocalizedMustDo("Пауза для поминания и благодарности", "Два тихих момента без экрана."),
            "md_family" to LocalizedMustDo("Уважать и поддерживать семью", "Слушайте терпеливо и помогайте делом."),
            "md_giving" to LocalizedMustDo("Помогать нуждающимся", "Помогайте тихо, без показухи."),
            "md_kind_speech" to LocalizedMustDo("Спокойная и уважительная речь", "Сохраняйте вежливость в чатах и встречах."),
            "md_clean_wealth" to LocalizedMustDo("Честный заработок без расточительства", "Тратьте умеренно и не выбрасывайте еду."),
            "md_humility" to LocalizedMustDo("Скромность и прощение", "Признавайте ошибки без оправданий."),
            "md_verify" to LocalizedMustDo("Искать знания и проверять факты", "Проверяйте новости перед пересылкой.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("Эго, тщеславие и показуха", "Пр.: жертвовать принципами ради лайков.", "Отключите метрики на 24 часа."),
            "ma_deception" to LocalizedMustAvoid("Ложь, обман или искажение", "Пр.: подделка отчётов или сокрытие ошибок.", "Исправьте сегодня неточное слово."),
            "ma_backbiting" to LocalizedMustAvoid("Злословие, сплетни и насмешки", "Пр.: обсуждать коллегу за спиной.", "Заглушите чат со сплетнями."),
            "ma_usury" to LocalizedMustAvoid("Ростовщичество и эксплуатация", "Пр.: грабительские проценты.", "Сохраняйте честные условия."),
            "ma_cheating" to LocalizedMustAvoid("Обман или удержание оплаты", "Пр.: завышать расходы.", "Оплатите долги вовремя."),
            "ma_parents_neglect" to LocalizedMustAvoid("Грубость к родителям", "Пр.: срываться от стресса.", "Извинитесь или позвоните на 5 минут."),
            "ma_indecency" to LocalizedMustAvoid("Нарушение цифровой скромности", "Пр.: непристойный просмотр ночью.", "Уберите телефон из спальни."),
            "ma_intoxicants" to LocalizedMustAvoid("Опьяняющие вещества", "Пр.: всё, что туманит разум.", "Замените прогулкой, водой и молитвой."),
            "ma_aggression" to LocalizedMustAvoid("Гнев, травля или вред", "Пр.: резкие сообщения на эмоциях.", "Подождите 15 минут перед отправкой."),
            "ma_waste_envy" to LocalizedMustAvoid("Расточительство, жадность и зависть", "Пр.: выбрасывать еду или сравнивать.", "Отпишитесь от 3 провоцирующих аккаунтов."),
            "ma_rumors" to LocalizedMustAvoid("Распространение непроверенных слухов", "Пр.: пересылка непроверенных видео.", "Проверьте два источника или промолчите."),
            "ma_corruption" to LocalizedMustAvoid("Взятки, кумовство и предательство", "Пр.: утечка личных данных.", "Берегите конфиденциальность.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "Шаг исправления:", prayed = "Выполнено", done = "Готово", slip = "Срыв", clear = "Чисто", each = "каждая",
            secPrayers = "Обязательные молитвы", secAvoid = "Были ли нарушения?", secMustDo = "Ежедневные обязанности",
            secFocus = "Фокус дня", secRecovery = "Шаги восстановления", tapBoundary = "Нажимайте только при нарушении границы",
            resetPlanActive = "План сброса активен", resetSub = "Применён штраф. Остановите причины ниже.",
            priorityGuardrails = "Приоритетные меры", buildReset = "Создать план сброса", refreshReset = "Обновить",
            exitReset = "Выйти", buildingReset = "Создаём план восстановления...",
            boundariesClear = "Границы в норме:", adaptFocus = "Настроить действия",
            adaptTitle = "Какой у вас уровень энергии?", adaptSub = "Молитвы и границы остаются неизменными.",
            keepActions = "Оставить текущие", lowDesc = "Минимум при низкой энергии.",
            steadyDesc = "Сбалансированный день.", energizedDesc = "Больше задач для темпа.",
            preparing = "Готовим ваш коранический список...", adjusting = "Обновляем оставшиеся шаги...",
            resetsLabel = "Сбросов", resetAtLabel = "порог", triggersReset = "включает план", penAbbr = "штр.",
            dykBadge = "Знаете ли вы?", dykNext = "Следующий аят"
        )
    ),
    AppLanguage.PT to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "Mente", "INTEGRITY" to "Integridade", "FINANCE" to "Finanças", "SPEECH" to "Fala", "BALANCE" to "Equilíbrio"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("Fajr", "Aurora", "Comece em silêncio antes de e-mails ou redes."),
            "dhuhr" to LocalizedPrayer("Dhuhr", "Meio-dia", "Reserve 10 minutos calmos para recuperar foco."),
            "asr" to LocalizedPrayer("Asr", "Tarde", "Proteja esta pausa quando o cansaço crescer."),
            "maghrib" to LocalizedPrayer("Maghrib", "Pôr do sol", "Volte do trabalho para a família e gratidão."),
            "isha" to LocalizedPrayer("Isha", "Noite", "Encerre o dia em paz antes das telas noturnas.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("Respire 3 vezes antes de desbloquear o celular", "O silêncio firma o foco antes do ruído."),
            "t2" to LocalizedTask("Cumpra uma pequena promessa feita a si mesmo", "Pequenos compromissos geram confiança."),
            "t3" to LocalizedTask("Feche o app para evitar rolagem excessiva", "Reduzir tentações supera a força de vontade."),
            "t4" to LocalizedTask("Pause 2 segundos antes de responder com tensão", "Uma pausa transforma reação em sabedoria."),
            "t5" to LocalizedTask("Defina a hora de desligar telas de trabalho hoje", "O descanso protege a clareza de amanhã.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("Praticar honestidade e verdade", "Compartilhe dados corretos sem exageros."),
            "md_promises" to LocalizedMustDo("Cumprir promessas e prazos", "Entregue no prazo ou avise cedo."),
            "md_fairness" to LocalizedMustDo("Agir com justiça e equidade", "Dê crédito devido e julgue por fatos."),
            "md_gratitude" to LocalizedMustDo("Pausa para lembrança e gratidão", "Dois momentos sem tela para agradecer."),
            "md_family" to LocalizedMustDo("Respeitar e cuidar dos pais e família", "Ouça com paciência e apoie de verdade."),
            "md_giving" to LocalizedMustDo("Doar e apoiar quem precisa", "Ajude em silêncio sem buscar aplausos."),
            "md_kind_speech" to LocalizedMustDo("Usar fala calma e respeitosa", "Mantenha cortesia em mensagens e reuniões."),
            "md_clean_wealth" to LocalizedMustDo("Ganho limpo e evitar desperdício", "Gaste com equilíbrio e não desperdice comida."),
            "md_humility" to LocalizedMustDo("Humildade e perdão", "Assuma erros sem desculpas defensivas."),
            "md_verify" to LocalizedMustDo("Buscar saber e checar fatos", "Verifique notícias antes de compartilhar.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("Ego, ostentação ou busca por status", "Ex.: ceder valores por curtidas.", "Desative métricas por 24 h."),
            "ma_deception" to LocalizedMustAvoid("Mentira, fraude ou engano", "Ex.: falsear relatórios ou esconder falhas.", "Corrija uma imprecisão hoje."),
            "ma_backbiting" to LocalizedMustAvoid("Fofoca, calúnia ou zombaria", "Ex.: criticar colegas em grupos.", "Silencie o grupo de fofoca."),
            "ma_usury" to LocalizedMustAvoid("Usura ou lucro abusivo", "Ex.: cobrar juros abusivos.", "Mantenha condições justas."),
            "ma_cheating" to LocalizedMustAvoid("Trapaça ou reter pagamentos", "Ex.: inflar despesas ou atrasar salários.", "Pague o devido em dia."),
            "ma_parents_neglect" to LocalizedMustAvoid("Aspereza com os pais", "Ex.: explodir por estresse.", "Peça desculpas ou ligue 5 minutos."),
            "ma_indecency" to LocalizedMustAvoid("Quebrar pudor digital", "Ex.: navegação ou mensagens impróprias.", "Ative limites e deixe o celular fora."),
            "ma_intoxicants" to LocalizedMustAvoid("Intoxicantes ou abusos", "Ex.: hábitos que nublam o juízo.", "Caminhe, beba água e ore."),
            "ma_aggression" to LocalizedMustAvoid("Raiva, assédio ou dano", "Ex.: mensagens agressivas.", "Espere 15 minutos antes de enviar."),
            "ma_waste_envy" to LocalizedMustAvoid("Desperdício, ganância ou inveja", "Ex.: jogar comida fora ou se comparar.", "Deixe de seguir 3 contas de comparação."),
            "ma_rumors" to LocalizedMustAvoid("Espalhar boatos sem prova", "Ex.: repassar vídeos virais sem checar.", "Confirme em duas fontes ou silencie."),
            "ma_corruption" to LocalizedMustAvoid("Suborno, favoritismo ou traição", "Ex.: vazar dados privados.", "Proteja a confidencialidade.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "Passo:", prayed = "Feita", done = "Feito", slip = "Falha", clear = "Livre", each = "cada",
            secPrayers = "Orações obrigatórias", secAvoid = "Algum limite foi quebrado?", secMustDo = "Obrigações diárias",
            secFocus = "Ações de foco", secRecovery = "Ações de retomada", tapBoundary = "Toque apenas se ultrapassou um limite hoje",
            resetPlanActive = "Plano de reinício ativo", resetSub = "Penalidade aplicada. Pare os gatilhos abaixo.",
            priorityGuardrails = "Limites prioritários", buildReset = "Criar plano de reinício", refreshReset = "Atualizar",
            exitReset = "Sair", buildingReset = "Criando seu plano corânico...",
            boundariesClear = "Limites seguros:", adaptFocus = "Adaptar ações",
            adaptTitle = "Como está sua energia hoje?", adaptSub = "Orações e limites permanecem fixos.",
            keepActions = "Manter ações atuais", lowDesc = "Passos essenciais com pouca energia.",
            steadyDesc = "Compromissos equilibrados.", energizedDesc = "Mais foco para ganhar ritmo.",
            preparing = "Preparando sua lista corânica...", adjusting = "Ajustando ações restantes...",
            resetsLabel = "Reinícios", resetAtLabel = "limite", triggersReset = "ativa o plano", penAbbr = "pen.",
            dykBadge = "Você sabia?", dykNext = "Próximo versículo"
        )
    ),
    AppLanguage.DE to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "Geist", "INTEGRITY" to "Integrität", "FINANCE" to "Finanzen", "SPEECH" to "Sprache", "BALANCE" to "Balance"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("Fajr", "Morgen", "Starte ruhig vor E-Mails oder sozialen Medien."),
            "dhuhr" to LocalizedPrayer("Dhuhr", "Mittag", "Nimm 10 ruhige Minuten für neuen Fokus."),
            "asr" to LocalizedPrayer("Asr", "Nachmittag", "Schütze diese Pause bei steigender Müdigkeit."),
            "maghrib" to LocalizedPrayer("Maghrib", "Abend", "Wechsle von Arbeit zu Familie und Dankbarkeit."),
            "isha" to LocalizedPrayer("Isha", "Nacht", "Schließe den Tag friedlich vor dem Scrollen.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("Atme 3-mal ruhig vor dem Entsperren", "Stille ordnet deinen Fokus vor digitalem Lärm."),
            "t2" to LocalizedTask("Halte ein kleines Versprechen an dich selbst", "Kleine Schritte bauen Vertrauen auf."),
            "t3" to LocalizedTask("Schließe die App statt weiterzuscrollen", "Weniger Ablenkung hilft mehr als Willenskraft."),
            "t4" to LocalizedTask("Warte 2 Sekunden vor einer gereizten Antwort", "Eine Pause macht aus Reaktion eine kluge Antwort."),
            "t5" to LocalizedTask("Lege fest, wann Arbeitsbildschirme ausgehen", "Ruhe schützt Klarheit und Geduld für morgen.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("Ehrlichkeit und Wahrhaftigkeit leben", "Teile genaue Fakten ohne Übertreibung."),
            "md_promises" to LocalizedMustDo("Versprechen und Fristen einhalten", "Liefere pünktlich oder informiere früh."),
            "md_fairness" to LocalizedMustDo("Gerecht und fair handeln", "Erkenne Leistung an und entscheide sachlich."),
            "md_gratitude" to LocalizedMustDo("Pause für Gedenken und Dankbarkeit", "Zwei bildschirmfreie Momente täglich."),
            "md_family" to LocalizedMustDo("Eltern und Familie achten", "Geduldig zuhören und konkret helfen."),
            "md_giving" to LocalizedMustDo("Geben und Bedürftige unterstützen", "Hilf still ohne Angeberei."),
            "md_kind_speech" to LocalizedMustDo("Ruhig und respektvoll sprechen", "Höflich bleiben in Nachrichten und Meetings."),
            "md_clean_wealth" to LocalizedMustDo("Redlich verdienen und nicht verschwenden", "Maßvoll ausgeben, Essen nicht wegwerfen."),
            "md_humility" to LocalizedMustDo("Demut zeigen und verzeihen", "Fehler ohne Ausreden eingestehen."),
            "md_verify" to LocalizedMustDo("Wissen suchen und Fakten prüfen", "Nachrichten vor dem Teilen prüfen.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("Ego, Geltungssucht oder Prunksucht", "Bsp.: Werte für Likes opfern.", "Schalte Eitelkeitsmetriken 24 h ab."),
            "ma_deception" to LocalizedMustAvoid("Lüge, Betrug oder Irreführung", "Bsp.: Berichte fälschen.", "Korrigiere heute eine falsche Aussage."),
            "ma_backbiting" to LocalizedMustAvoid("Üble Nachrede oder Spott", "Bsp.: über Kollegen lästern.", "Stelle die Läster-Gruppe stumm."),
            "ma_usury" to LocalizedMustAvoid("Wucher oder Ausbeutung", "Bsp.: überhöhte Zinsen verlangen.", "Halte Konditionen fair."),
            "ma_cheating" to LocalizedMustAvoid("Täuschung oder Lohnzurückhaltung", "Bsp.: Spesen aufblähen.", "Begleiche Schulden pünktlich."),
            "ma_parents_neglect" to LocalizedMustAvoid("Härte gegenüber den Eltern", "Bsp.: gereizt reagieren.", "Entschuldige dich oder rufe kurz an."),
            "ma_indecency" to LocalizedMustAvoid("Digitale Schamgrenzen brechen", "Bsp.: unpassendes nächtliches Surfen.", "Lass das Handy außerhalb des Schlafzimmers."),
            "ma_intoxicants" to LocalizedMustAvoid("Rauschmittel oder Missbrauch", "Bsp.: alles, was das Urteil trübt.", "Geh spazieren, trink Wasser, bete."),
            "ma_aggression" to LocalizedMustAvoid("Wut, Mobbing oder Schaden", "Bsp.: wütende Nachrichten senden.", "Warte 15 Minuten vor dem Absenden."),
            "ma_waste_envy" to LocalizedMustAvoid("Verschwendung, Gier oder Neid", "Bsp.: Essen wegwerfen oder vergleichen.", "Entfolge 3 Vergleichs-Accounts."),
            "ma_rumors" to LocalizedMustAvoid("Ungeprüfte Gerüchte verbreiten", "Bsp.: virale Clips ungeprüft teilen.", "Prüfe zwei Quellen oder schweige."),
            "ma_corruption" to LocalizedMustAvoid("Bestechung oder Vertrauensbruch", "Bsp.: Vertrauliches weitergeben.", "Schütze Privatsphäre.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "Schritt:", prayed = "Erfüllt", done = "Erledigt", slip = "Ausrutscher", clear = "Klar", each = "je",
            secPrayers = "Pflichtgebete", secAvoid = "Wurde eine Grenze gebrochen?", secMustDo = "Tägliche Pflichten",
            secFocus = "Fokus-Aktionen heute", secRecovery = "Wiederaufbau", tapBoundary = "Nur tippen, wenn eine Grenze verletzt wurde",
            resetPlanActive = "Reset-Plan aktiv", resetSub = "Abzug angewendet. Stoppe die Auslöser unten.",
            priorityGuardrails = "Prioritäre Leitplanken", buildReset = "Reset-Plan erstellen", refreshReset = "Aktualisieren",
            exitReset = "Beenden", buildingReset = "Erstelle deinen koranischen Reset-Plan...",
            boundariesClear = "Grenzen klar:", adaptFocus = "Aktionen anpassen",
            adaptTitle = "Wie ist deine Energie heute?", adaptSub = "Gebete und Grenzen bleiben fest.",
            keepActions = "Aktuelle behalten", lowDesc = "Das Wesentliche bei wenig Energie.",
            steadyDesc = "Ausgewogene Tagesaufgaben.", energizedDesc = "Fokussierte Schritte für mehr Schwung.",
            preparing = "Erstelle deine tägliche Checkliste...", adjusting = "Passe übrige Aktionen an...",
            resetsLabel = "Resets", resetAtLabel = "Grenze", triggersReset = "startet Reset-Plan", penAbbr = "Abz.",
            dykBadge = "Wusstest du?", dykNext = "Nächster Vers"
        )
    ),
    AppLanguage.SW to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "Akili", "INTEGRITY" to "Uadilifu", "FINANCE" to "Fedha", "SPEECH" to "Maneno", "BALANCE" to "Mizani"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("Alfajiri", "Asubuhi", "Anza asubuhi kwa utulivu kabla ya barua pepe."),
            "dhuhr" to LocalizedPrayer("Adhuhuri", "Mchana", "Pumzika dakika 10 tulivu kurejesha umakini."),
            "asr" to LocalizedPrayer("Alasiri", "Alasiri", "Linda muda huu uchovu unapoongezeka."),
            "maghrib" to LocalizedPrayer("Magharibi", "Machweo", "Rudi kwa familia, mapumziko na shukrani."),
            "isha" to LocalizedPrayer("Isha", "Usiku", "Funga siku kwa amani kabla ya skrini za usiku.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("Vuta pumzi 3 tulivu kabla ya kufungua simu", "Ukimya huimarisha umakini kabla ya kelele."),
            "t2" to LocalizedTask("Timiza ahadi ndogo uliyojipa", "Ahadi ndogo hujenga kujiamini."),
            "t3" to LocalizedTask("Funga programu kuepuka kuvinjari bila lengo", "Kupunguza vishawishi husaidia zaidi."),
            "t4" to LocalizedTask("Subiri sekunde 2 kabla ya kujibu ujumbe mkali", "Kusubiri hugeuza hasira kuwa hekima."),
            "t5" to LocalizedTask("Weka saa ya kuzima skrini za kazi usiku", "Kupumzika hulinda subira ya kesho.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("Sema ukweli na kuwa mwaminifu", "Shiriki taarifa sahihi bila kutia chumvi."),
            "md_promises" to LocalizedMustDo("Timiza ahadi na muda", "Fikisha kwa wakati au toa taarifa mapema."),
            "md_fairness" to LocalizedMustDo("Tenda haki na usawa", "Toa sifa kwa anayestahili."),
            "md_gratitude" to LocalizedMustDo("Kumbuka na kushukuru", "Dakika mbili bila skrini kumshukuru Mungu."),
            "md_family" to LocalizedMustDo("Heshimu na saidia wazazi na familia", "Sikiliza kwa subira na toa msaada."),
            "md_giving" to LocalizedMustDo("Toa na wasaidie wahitaji", "Saidia kimya kimya bila majivuno."),
            "md_kind_speech" to LocalizedMustDo("Tumia lugha tulivu na yenye heshima", "Kuwa mstaarabu katika jumbe na mikutano."),
            "md_clean_wealth" to LocalizedMustDo("Chuma halali na epuka ubadhirifu", "Tumia kwa kiasi na usitupe chakula."),
            "md_humility" to LocalizedMustDo("Kuwa mnyenyekevu na samehe", "Kubali makosa bila visingizio."),
            "md_verify" to LocalizedMustDo("Tafuta elimu na thibitisha habari", "Hakikisha ukweli kabla ya kusambaza.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("Kiburi au kujionyesha", "Mf.: kuacha maadili kwa ajili ya sifa.", "Zima vipimo vya majivuno kwa saa 24."),
            "ma_deception" to LocalizedMustAvoid("Uongo, ulaghai au kupotosha", "Mf.: kughushi ripoti.", "Rekebisha kauli isiyo sahihi leo."),
            "ma_backbiting" to LocalizedMustAvoid("Kusengenya au dhihaka", "Mf.: kumsema vibaya mwenzako.", "Nyamazisha kundi la udaku."),
            "ma_usury" to LocalizedMustAvoid("Riba au unyonyaji", "Mf.: kutoza riba kubwa.", "Weka masharti ya haki."),
            "ma_cheating" to LocalizedMustAvoid("Udanganyifu au kunyima malipo", "Mf.: kuchelewesha mishahara.", "Lipa haki kwa wakati."),
            "ma_parents_neglect" to LocalizedMustAvoid("Ukali kwa wazazi", "Mf.: kufoka kwa sababu ya msongo.", "Omba radhi au piga simu fupi."),
            "ma_indecency" to LocalizedMustAvoid("Kuvuka mipaka ya adabu mtandaoni", "Mf.: jumbe au tovuti zisizofaa.", "Weka simu nje ya chumba cha kulala."),
            "ma_intoxicants" to LocalizedMustAvoid("Vileo au dawa za kulevya", "Mf.: tabia zinazopoteza akili.", "Tembea, kunywa maji na usali."),
            "ma_aggression" to LocalizedMustAvoid("Hasira au kuonea wengine", "Mf.: jumbe za hasira.", "Subiri dakika 15 kabla ya kutuma."),
            "ma_waste_envy" to LocalizedMustAvoid("Ubadhirifu, uchoyo au wivu", "Mf.: kutupa chakula au kujilinganisha.", "Acha kufuata akaunti 3 za wivu."),
            "ma_rumors" to LocalizedMustAvoid("Kueneza uvumi bila uthibitisho", "Mf.: kutuma video bila kuhakiki.", "Thibitisha vyanzo viwili au nyamaza."),
            "ma_corruption" to LocalizedMustAvoid("Rushwa au usaliti wa amana", "Mf.: kuvujisha siri.", "Linda faragha.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "Hatua:", prayed = "Imesaliwa", done = "Tayari", slip = "Kosa", clear = "Safi", each = "kila moja",
            secPrayers = "Sala za Faradhi", secAvoid = "Je, umekiuka katazo?", secMustDo = "Orodha ya Kila Siku",
            secFocus = "Hatua za Leo", secRecovery = "Hatua za Kurejea", tapBoundary = "Gusa tu ikiwa umevuka mpaka leo",
            resetPlanActive = "Mpango wa Kurejea Umewashwa", resetSub = "Adhabu imewekwa. Zuia vichocheo hapo chini.",
            priorityGuardrails = "Mipaka ya Kipaumbele", buildReset = "Tengeneza Mpango", refreshReset = "Sasisha",
            exitReset = "Toka", buildingReset = "Inatayarisha mpango wako wa Kurani...",
            boundariesClear = "Mipaka salama:", adaptFocus = "Rekebisha Hatua",
            adaptTitle = "Nguvu zako zikoje leo?", adaptSub = "Sala na mipaka hubaki vilevile.",
            keepActions = "Baki na hatua hizi", lowDesc = "Hatua muhimu nguvu ikiwa chini.",
            steadyDesc = "Ahadi za siku zilizo na uwiano.", energizedDesc = "Hatua zaidi za kuongeza kasi.",
            preparing = "Inatayarisha orodha yako ya Kurani...", adjusting = "Inarekebisha hatua zilizobaki...",
            resetsLabel = "Marejesho", resetAtLabel = "kikomo", triggersReset = "huwasha mpango", penAbbr = "adhabu",
            dykBadge = "Je, wajua?", dykNext = "Aya Inayofuata"
        )
    ),
    AppLanguage.HA to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "Hankali", "INTEGRITY" to "Gaskiya", "FINANCE" to "Kudi", "SPEECH" to "Magana", "BALANCE" to "Daidaito"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("Asuba", "Alfijir", "Fara safiya cikin nutsuwa kafin imel."),
            "dhuhr" to LocalizedPrayer("Azahar", "Tsakar rana", "Huta minti 10 don sabunta hankali."),
            "asr" to LocalizedPrayer("La'asar", "Yamma", "Kiyaye wannan lokacin yayin da gajiya ke karuwa."),
            "maghrib" to LocalizedPrayer("Magariba", "Faduwar rana", "Koma ga iyali, hutu da godiya."),
            "isha" to LocalizedPrayer("Lisha", "Dare", "Rufe rana cikin salama kafin kallon waya.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("Numfasa sau 3 kafin bude waya", "Nutsuwa tana daidaita hankali kafin hayaniya."),
            "t2" to LocalizedTask("Cika wani karamin alkawari ga kanka", "Kananan alkawura suna gina kwarin gwiwa."),
            "t3" to LocalizedTask("Rufe manhaja don gujewa duba marar amfani", "Rage jan hankali ya fi karfin zuciya."),
            "t4" to LocalizedTask("Jira dakika 2 kafin amsa sakon zafi", "Dan tsayawa yana mayar da martani mai hikima."),
            "t5" to LocalizedTask("Sanya lokacin kashe allon aiki da daddare", "Hutu yana kare hakuri da hasken gobe.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("Rike gaskiya da amana", "Fadi daidai ba tare da kari ba."),
            "md_promises" to LocalizedMustDo("Cika alkawura da lokaci", "Isar a lokaci ko sanar da wuri."),
            "md_fairness" to LocalizedMustDo("Yin adalci da daidaito", "Yaba wa wanda ya cancanta."),
            "md_gratitude" to LocalizedMustDo("Tsaya don zikiri da godiya", "Lokaci biyu ba tare da waya ba."),
            "md_family" to LocalizedMustDo("Girmama iyaye da iyali", "Saurara da hakuri kuma taimaka."),
            "md_giving" to LocalizedMustDo("Bayarwa ga masu bukata", "Taimaka a boye ba don riyā ba."),
            "md_kind_speech" to LocalizedMustDo("Yin magana cikin ladabi", "Kiyaye nutsuwa a sakonni da taro."),
            "md_clean_wealth" to LocalizedMustDo("Neman halal da gujewa almubazzaranci", "Kashewa daidai kuma kar a zubar da abinci."),
            "md_humility" to LocalizedMustDo("Kankan da kai da yafiya", "Amince da kuskure ba tare da uzuri ba."),
            "md_verify" to LocalizedMustDo("Neman ilimi da tantance labari", "Tabbatar da gaskiya kafin yadawa.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("Girman kai ko nuna isa", "Misali: barin gaskiya don yabo.", "Rufe alkaluman riyā na awanni 24."),
            "ma_deception" to LocalizedMustAvoid("Karya ko yaudara", "Misali: murguda rahoto.", "Gyara wata magana marar daidai yau."),
            "ma_backbiting" to LocalizedMustAvoid("Gulma ko zolaya", "Misali: sukar abokin aiki a boye.", "Rufe rukunin gulma."),
            "ma_usury" to LocalizedMustAvoid("Riba ko zalunci a ciniki", "Misali: sanya riba mai tsauri.", "Rike sharudda masu adalci."),
            "ma_cheating" to LocalizedMustAvoid("Ha'inci ko hana albashi", "Misali: jinkirta biyan hakki.", "Biya hakki a kan lokaci."),
            "ma_parents_neglect" to LocalizedMustAvoid("Tsanani ga iyaye", "Misali: yin fushi saboda damuwa.", "Nemi gafara ko kira na minti 5."),
            "ma_indecency" to LocalizedMustAvoid("Keta alfarmar kamun kai", "Misali: sakonni marasa dacewa da dare.", "Ajiye waya a wajen daki."),
            "ma_intoxicants" to LocalizedMustAvoid("Abubuwan maye", "Misali: halayen da ke lalata hankali.", "Yi tafiya, sha ruwa kuma yi salla."),
            "ma_aggression" to LocalizedMustAvoid("Fushi ko cin zarafi", "Misali: tura sakon fushi.", "Jira minti 15 kafin turawa."),
            "ma_waste_envy" to LocalizedMustAvoid("Almubazzaranci ko hassada", "Misali: zubar da abinci ko kwatanta kai.", "Daina bin asusu 3 masu kawo hassada."),
            "ma_rumors" to LocalizedMustAvoid("Yada jita-jita", "Misali: tura bidiyo ba tare da bincike ba.", "Tabbatar daga tushe biyu ko yi shiru."),
            "ma_corruption" to LocalizedMustAvoid("Cin hanci ko cin amana", "Misali: fallasa sirri.", "Kiyaye sirri.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "Mataki:", prayed = "An yi", done = "An gama", slip = "Kuskure", clear = "Lafiya", each = "kowane",
            secPrayers = "Sallolin Farilla", secAvoid = "An karya wani hani?", secMustDo = "Ayyukan Yau",
            secFocus = "Ayyukan Mayar da Hankali", secRecovery = "Ayyukan Gyara", tapBoundary = "Danna kawai idan an karya iyaka yau",
            resetPlanActive = "Shirin Gyara Yana Aiki", resetSub = "An cire maki. Dakatar da abubuwan da ke kasa.",
            priorityGuardrails = "Iyakokin Farko", buildReset = "Gina Shirin Gyara", refreshReset = "Sabunta",
            exitReset = "Fita", buildingReset = "Ana shirya shirin gyara na Alkur'ani...",
            boundariesClear = "Iyakoki lafiya:", adaptFocus = "Daidaita Ayyuka",
            adaptTitle = "Yaya karfinka yau?", adaptSub = "Salloli da iyakoki ba su canzawa.",
            keepActions = "Ci gaba da wadannan", lowDesc = "Muhimman matakai yayin karancin karfi.",
            steadyDesc = "Daidaitattun ayyukan yau.", energizedDesc = "Karin ayyuka don kuzari.",
            preparing = "Ana shirya jerin Alkur'ani na yau...", adjusting = "Ana gyara sauran ayyuka...",
            resetsLabel = "Gyare-gyare", resetAtLabel = "iyaka", triggersReset = "yana kunna shiri", penAbbr = "cire",
            dykBadge = "Ka sani?", dykNext = "Aya ta gaba"
        )
    ),
    AppLanguage.TA to ChecklistLocaleBundle(
        pillars = mapOf("MIND" to "மனம்", "INTEGRITY" to "நேர்மை", "FINANCE" to "நிதி", "SPEECH" to "பேச்சு", "BALANCE" to "சமநிலை"),
        prayers = mapOf(
            "fajr" to LocalizedPrayer("ஃபஜ்ர்", "அதிகாலை", "மின்னஞ்சல் திறப்பதற்கு முன் அமைதியாகத் தொடங்குங்கள்."),
            "dhuhr" to LocalizedPrayer("ழுஹர்", "நண்பகல்", "கவனத்தை மீட்க 10 நிமிடம் அமைதியாக இருங்கள்."),
            "asr" to LocalizedPrayer("அஸ்ர்", "பிற்பகல்", "சோர்வு வரும்போது இந்த இடைவெளியைக் காத்திடுங்கள்."),
            "maghrib" to LocalizedPrayer("மக்ரிப்", "மாலை", "வேலையிலிருந்து குடும்பம் மற்றும் நன்றிக்கு திரும்புங்கள்."),
            "isha" to LocalizedPrayer("இஷா", "இரவு", "தூங்கும் முன் அமைதியுடன் நாளை முடியுங்கள்.")
        ),
        tasks = mapOf(
            "t1" to LocalizedTask("போனைத் திறக்கும் முன் 3 அமைதியான மூச்சு விடுங்கள்", "அமைதி கவனத்தை நிலைப்படுத்தும்."),
            "t2" to LocalizedTask("உங்களுக்குக் கொடுத்த ஒரு சிறு வாக்கைக் காத்திடுங்கள்", "சிறு வாக்குகள் நம்பிக்கையை வளர்க்கும்."),
            "t3" to LocalizedTask("செயலியை மூடி வீணான ஸ்க்ரோலிங்கைத் தவிருங்கள்", "கவனச்சிதறலைக் குறைப்பதே எளிய வழி."),
            "t4" to LocalizedTask("கடினமான செய்திக்குப் பதிலளிக்க 2 வினாடி நிறுத்துங்கள்", "சிறு நிறுத்தம் விவேகமான பதில் தரும்."),
            "t5" to LocalizedTask("இரவு வேலைத் திரையை மூடும் நேரத்தை முடிவு செய்க", "ஓய்வு நாளைய பொறுமையைக் காக்கும்.")
        ),
        mustDos = mapOf(
            "md_truth" to LocalizedMustDo("உண்மை மற்றும் நேர்மையைப் பின்பற்றுக", "துல்லியமான தகவலை மிகைப்படுத்தாமல் பகிருங்கள்."),
            "md_promises" to LocalizedMustDo("வாக்குறுதிகள் மற்றும் நேரத்தைக் காத்திடுங்கள்", "நேரத்திற்கு முடிக்கவும் அல்லது முன் தகவல் தரவும்."),
            "md_fairness" to LocalizedMustDo("நீதி மற்றும் நியாயத்துடன் செயல்படுக", "தகுந்த அங்கீகாரம் அளித்து நடுநிலையாக இருங்கள்."),
            "md_gratitude" to LocalizedMustDo("நினைவு மற்றும் நன்றிக்காக நிறுத்துங்கள்", "திரையில்லா இரண்டு கணங்களில் நன்றி கூறுங்கள்."),
            "md_family" to LocalizedMustDo("பெற்றோர் மற்றும் குடும்பத்தைப் பேணுக", "பொறுமையுடன் கேட்டு உதவுங்கள்."),
            "md_giving" to LocalizedMustDo("தேவையுள்ளோருக்கு உதவிடுக", "விளம்பரமின்றி அமைதியாகக் கொடுங்கள்."),
            "md_kind_speech" to LocalizedMustDo("அமைதியான, மரியாதையான பேச்சு", "செய்திகள் மற்றும் கூட்டங்களில் பண்பைக் காத்திடுங்கள்."),
            "md_clean_wealth" to LocalizedMustDo("நல்ல வருமானம் மற்றும் வீணாவதைத் தவிர்த்தல்", "அளவாகச் செலவு செய்து உணவை வீணாக்காதீர்கள்."),
            "md_humility" to LocalizedMustDo("பணிவு மற்றும் மன்னிக்கும் மனப்பான்மை", "சாக்குப்போக்கின்றித் தவறை ஏற்கவும்."),
            "md_verify" to LocalizedMustDo("அறிவைத் தேடி உண்மையைச் சரிபார்க்க", "பகிரும் முன் செய்தியை உறுதிசெய்யுங்கள்.")
        ),
        mustAvoids = mapOf(
            "ma_ego" to LocalizedMustAvoid("ஆணவம் அல்லது பெருமை தேடல்", "உதா.: விருப்பங்களுக்காகக் கொள்கையை விடுதல்.", "24 மணி நேரம் காட்சி அளவுகளை நிறுத்துங்கள்."),
            "ma_deception" to LocalizedMustAvoid("பொய், மோசடி அல்லது தவறான தகவல்", "உதா.: அறிக்கையை மாற்றுதல்.", "தவறான கருத்தை இன்று திருத்துங்கள்."),
            "ma_backbiting" to LocalizedMustAvoid("புறம் பேசுதல் அல்லது கேலி", "உதா.: குழுவில் சக ஊழியரைப் பழித்தல்.", "புறம் குழுவை அமைதிப்படுத்துங்கள்."),
            "ma_usury" to LocalizedMustAvoid("அநியாய வட்டி அல்லது சுரண்டல்", "உதா.: தேவையில் உள்ளவருக்குக் கடுமையான வட்டி.", "நிபந்தனைகளை நியாயமாக வையுங்கள்."),
            "ma_cheating" to LocalizedMustAvoid("ஏமாற்றுதல் அல்லது ஊதியம் நிறுத்தல்", "உதா.: கூடுதல் செலவு காட்டுதல்.", "பாக்கியை உடனே செலுத்துங்கள்."),
            "ma_parents_neglect" to LocalizedMustAvoid("பெற்றோரிடம் கடுமை", "உதா.: மன அழுத்தத்தில் கோபம் காட்டுதல்.", "இன்று மன்னிப்பு அல்லது 5 நிமிட அழைப்பு."),
            "ma_indecency" to LocalizedMustAvoid("டிஜிட்டல் ஒழுக்க வரம்பை மீறுதல்", "உதா.: இரவில் தகாத உலாவுதல்.", "போனை படுக்கையறைக்கு வெளியே வையுங்கள்."),
            "ma_intoxicants" to LocalizedMustAvoid("போதைப்பொருட்கள் பயன்பாடு", "உதா.: அறிவை மங்கச்செய்யும் பழக்கம்.", "நடந்து, நீர் அருந்தி, பிரார்த்தனை செய்யுங்கள்."),
            "ma_aggression" to LocalizedMustAvoid("கோபம் அல்லது துன்புறுத்தல்", "உதா.: கோபமான செய்தி அனுப்புதல்.", "15 நிமிடம் காத்திருந்து அனுப்புங்கள்."),
            "ma_waste_envy" to LocalizedMustAvoid("வீணடிப்பு, பேராசை அல்லது பொறாமை", "உதா.: உணவை வீணாக்குதல்.", "ஒப்பீடு தரும் 3 கணக்குகளை நீக்குங்கள்."),
            "ma_rumors" to LocalizedMustAvoid("உறுதிப்படுத்தப்படாத வதந்திகள்", "உதா.: சரிபார்க்காமல் பகிர்தல்.", "இரு ஆதாரங்களைச் சரிபார்த்துப் பகிருங்கள்."),
            "ma_corruption" to LocalizedMustAvoid("லஞ்சம் அல்லது நம்பிக்கைத் துரோகம்", "உதா.: ரகசியத்தை வெளியிடுதல்.", "ரகசியத்தைக் காத்திடுங்கள்.")
        ),
        ui = ChecklistUiStrings(
            resetStep = "மீட்பு படி:", prayed = "நிறைவு", done = "முடிந்தது", slip = "தவறு", clear = "நலம்", each = "ஒவ்வொன்றும்",
            secPrayers = "கடமையான தொழுகைகள்", secAvoid = "ஏதேனும் தடை மீறப்பட்டதா?", secMustDo = "தினசரி கடமைப் பட்டியல்",
            secFocus = "இன்றைய முக்கிய செயல்கள்", secRecovery = "மீட்பு செயல்கள்", tapBoundary = "இன்று வரம்பு மீறப்பட்டால் மட்டுமே தட்டவும்",
            resetPlanActive = "மீட்பு திட்டம் செயல்பாட்டில்", resetSub = "கழிப்பு செயல்படுத்தப்பட்டது. கீழே உள்ள காரணங்களை நிறுத்தவும்.",
            priorityGuardrails = "முன்னுரிமை வரம்புகள்", buildReset = "மீட்பு திட்டம் அமைக்க", refreshReset = "புதுப்பிக்க",
            exitReset = "வெளியேறு", buildingReset = "உங்கள் குர்ஆன் மீட்பு திட்டம் தயாராகிறது...",
            boundariesClear = "காத்த வரம்புகள்:", adaptFocus = "செயல்களை மாற்றுக",
            adaptTitle = "இன்று உங்கள் ஆற்றல் எப்படி?", adaptSub = "தொழுகைகளும் வரம்புகளும் மாறாது.",
            keepActions = "இவற்றையே வையுங்கள்", lowDesc = "குறைந்த ஆற்றலுக்கான முக்கிய படிகள்.",
            steadyDesc = "சமநிலையான தினசரி கடமைகள்.", energizedDesc = "கூடுதல் வேகத்திற்கான செயல்கள்.",
            preparing = "உங்கள் குர்ஆன் பட்டியல் தயாராகிறது...", adjusting = "மீதமுள்ள செயல்கள் மாற்றப்படுகின்றன...",
            resetsLabel = "மீட்புகள்", resetAtLabel = "வரம்பு", triggersReset = "திட்டத்தைத் தொடங்கும்", penAbbr = "கழிப்பு",
            dykBadge = "உங்களுக்குத் தெரியுமா?", dykNext = "அடுத்த வசனம்"
        )
    )
)
