package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

/**
 * CEFR B1 Units 13–14 (b1_u3 & b1_u4): Workplace Polish, Press & Gérondif, Reported Speech,
 * Digital/Society Debates, Consumer Rights, Arts & Reviews, Indefinites, Passive Voice & B1 Capstone.
 */
object FrenchB1ExpansionCurriculum {

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "b1_u3",
            cefr = CefrLevel.B1,
            orderInLevel = 3,
            title = "Unit 13 • Workplace, Media & Exam B1 Fluency (NCLC 6)",
            description = "Write formal cover letters & emails, master Gérondif & Reported Speech, analyze press news & apply B1 TEF/TCF tactics.",
            trophyTitle = "La Défense Executive Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "b1_u3_l1",
                    unitId = "b1_u3",
                    cefr = CefrLevel.B1,
                    orderInUnit = 1,
                    title = "Workplace Emails, CV & Interviews",
                    subtitle = "Veuillez trouver ci-joint, entretien d'embauche, compétences & formules",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Madame, Monsieur, / Chère Madame Martin,", "Standard French letter openings (never start formal emails with 'Bonjour Monsieur' alone in print letters!).", "/ma.dam mə.sjø/", "Notice NO colon—use a comma after Madame, Monsieur, then capitalize the next paragraph."),
                        StudyCard("Veuillez trouver ci-joint mon CV et ma lettre de motivation.", "Please find attached my resume and cover letter.", "/vø.je tʁu.ve si ʒwɛ̃/", "Ci-joint = attached; en pièce jointe = as an attachment."),
                        StudyCard("Je me permets de vous contacter au sujet du poste de chef de projet.", "I am taking the liberty of contacting you regarding the PM role.", "/ʒə mə pɛʁ.mɛ/", "Ultra-polite opener used in both formal emails and TEF Oral Section A calls!"),
                        StudyCard("Doté(e) d'une solide expérience en gestion, je maîtrise les outils numériques.", "Equipped with solid management experience, I command digital tools.", "/do.te dyn/", "Doté(e) de = possessing/equipped with."),
                        StudyCard("Je reste à votre disposition pour un entretien à votre convenance.", "I remain at your disposal for an interview at your convenience.", "/a vɔtʁ kɔ̃v.nɑ̃s/", "Classic closing paragraph before the formal sign-off."),
                        StudyCard("Je vous prie d'agréer, Madame, l'expression de mes salutations distinguées.", "Yours faithfully / Respectfully yours (formal letter sign-off).", "/ʒə vu pʁi da.ɡʁe.e/", "Shorter modern email sign-off: Cordialement / Bien cordialement (for colleagues/known contacts)."),
                        StudyCard("Mes points forts : l'esprit d'équipe, la rigueur et l'adaptabilité.", "My strengths: teamwork, thoroughness, and adaptability.", "/lɛs.pʁi de.kip/", "Interview vocabulary: un stage (internship), un CDI (permanent contract), un CDD (fixed-term)."),
                        StudyCard("Pouvez-vous préciser les missions principales et la rémunération ?", "Could you clarify the core duties and compensation?", "/la ʁe.my.ne.ʁa.sjɔ̃/", "Le salaire brut (gross) vs net (take-home); les congés payés (paid leave).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u3_l1_q1", QuestionKind.FILL_BLANK, "Attach a resume cleanly: « Veuillez trouver ___ mon curriculum vitae. »", null, listOf("ci-joint", "ici-joint", "avec-joint", "attachant"), 0, "Veuillez trouver ci-joint / en pièce jointe."),
                        AssessmentQuestion("b1_u3_l1_q2", QuestionKind.MULTIPLE_CHOICE, "In French employment, what is « un CDI »?", null, listOf("A permanent open-ended contract (Contrat à Durée Indéterminée)", "A 6-month internship", "A freelance invoice", "A severance package"), 0, "CDI = permanent; CDD = fixed-term contract."),
                        AssessmentQuestion("b1_u3_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the job interview answer:", "Dotée de cinq ans d'expérience, j'aimerais relever de nouveaux défis au sein de votre équipe.", listOf("With 5 years' experience, eager to take on new challenges on your team.", "Looking for a short summer internship.", "Left her last job because of pay.", "Wants to work exclusively solo."), 0, "Relever des défis = take on challenges; au sein de = within."),
                        AssessmentQuestion("b1_u3_l1_q4", QuestionKind.MULTIPLE_CHOICE, "Which formal closing matches a cover letter to an unknown HR director?", null, listOf("Je vous prie d'agréer, Madame, Monsieur, mes salutations distinguées.", "Bises et à bientôt !", "Merci beaucoup pour tout, salut !", "Je vous souhaite bon courage."), 0, "Salutations distinguées is gold standard for TEF Section B & CVs."),
                        AssessmentQuestion("b1_u3_l1_q5", QuestionKind.FILL_BLANK, "Polite email starter: « Je me ___ de vous écrire concernant votre annonce. »", null, listOf("permets", "donne", "laisse", "fais"), 0, "Je me permets de + infinitive = polite formal opener."),
                        AssessmentQuestion("b1_u3_l1_q6", QuestionKind.MULTIPLE_CHOICE, "Difference between « salaire brut » and « salaire net »:", null, listOf("Brut = gross before deductions; net = take-home pay", "Brut = bonus only; net = base pay", "They are identical", "Brut = hourly; net = annual"), 0, "Le brut precedes social taxes; le net hits your account."),
                        AssessmentQuestion("b1_u3_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to HR:", "Nous proposons un poste en CDI avec trente jours de congés payés et deux jours de télétravail.", listOf("Permanent contract with 30 paid vacation days and 2 remote days.", "Temporary contract with no remote work.", "Unpaid internship for 3 months.", "Night shifts only."), 0, "Congés payés = paid time off."),
                        AssessmentQuestion("b1_u3_l1_q8", QuestionKind.FILL_BLANK, "Polite inquiry: « Je reste à votre entière ___ pour tout renseignement complémentaire. »", null, listOf("disposition", "place", "occasion", "réponse"), 0, "Rester à votre disposition = remain available.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u3_l2",
                    unitId = "b1_u3",
                    cefr = CefrLevel.B1,
                    orderInUnit = 2,
                    title = "Media Literacy & Le Gérondif (en + -ant)",
                    subtitle = "Simultaneity, manner, cause + press/radio vocabulary",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Gérondif formula: EN + nous-stem + -ant! (en parlant, en finissant, en lisant).", "Expresses 'while doing', 'by doing', or 'if you do'!", "/ɑ̃ paʁ.lɑ̃/", "ONLY 3 irregular stems: être (en étant), avoir (en ayant), savoir (en sachant)!"),
                        StudyCard("J'écoute la radio en préparant le dîner (simultaneous action).", "I listen to the radio while making dinner.", "/ɑ̃ pʁe.pa.ʁɑ̃/", "SUBJECT RULE: The gérondif ALWAYS shares the SAME subject as the main verb!"),
                        StudyCard("C'est en pratiquant tous les jours qu'on progresse vite (by doing).", "It's by practicing every day that you progress fast.", "/ɑ̃ pʁa.ti.kɑ̃/", "C'est en forgeant qu'on devient forgeron = Practice makes perfect!"),
                        StudyCard("En arrivant tôt, tu éviteras la foule (condition / if).", "By arriving / If you arrive early, you'll avoid the crowd.", "/ɑ̃.n‿a.ʁi.vɑ̃/", "Compact stylistic alternative to 'Si tu arrives tôt...'."),
                        StudyCard("À la une aujourd'hui : un reportage inédit sur la transition verte.", "On the front page today: an exclusive report on green transition.", "/a la yn/", "La une = front page; le titre = headline; le rédacteur = editor."),
                        StudyCard("Ce journal hebdomadaire / quotidien analyse les faits de société.", "This weekly / daily paper analyzes social issues.", "/kɔ.ti.djɛ̃/", "Quotidien (daily), hebdomadaire (weekly), mensuel (monthly)."),
                        StudyCard("Il faut vérifier ses sources pour lutter contre la désinformation.", "One must verify sources to fight misinformation.", "/de.zɛ̃.fɔʁ.ma.sjɔ̃/", "Les fausses nouvelles / les rumeurs = fake news / rumors."),
                        StudyCard("Tout en reconnaissant les risques, le journaliste salue l'initiative.", "While acknowledging the risks, the journalist praises the initiative.", "/tu.t‿ɑ̃ ʁə.kɔ.nɛ.sɑ̃/", "TOUT EN + -ant expresses strong contrast ('while nevertheless')—essential for B1–C1!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u3_l2_q1", QuestionKind.FILL_BLANK, "Irregular gérondif (savoir): « ___ cela d'avance, j'aurais agi autrement. » (By knowing / Knowing)", null, listOf("En sachant", "En savant", "En su", "En savoir"), 0, "The 3 irregular -ant stems: étant, ayant, sachant!"),
                        AssessmentQuestion("b1_u3_l2_q2", QuestionKind.FILL_BLANK, "Contrast gérondif: « ___ partageant mes doutes, elle m'a soutenu. » (While nevertheless)", null, listOf("Tout en", "Sans en", "Pour en", "Pendant en"), 0, "Tout en + -ant expresses 'even while / despite doing'."),
                        AssessmentQuestion("b1_u3_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the media tip:", "On améliore nettement son accent en écoutant des podcasts francophones chaque matin.", listOf("Listening to French podcasts every morning clearly improves pronunciation.", "Morning podcasts are too fast for beginners.", "Reading silently improves accent most.", "Radio news replaced print papers."), 0, "En écoutant = by listening."),
                        AssessmentQuestion("b1_u3_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Which publication comes out ONCE A WEEK?", null, listOf("Un hebdomadaire", "Un quotidien", "Un mensuel", "Une édition annuelle"), 0, "Quotidien = daily; hebdomadaire = weekly; mensuel = monthly."),
                        AssessmentQuestion("b1_u3_l2_q5", QuestionKind.FILL_BLANK, "Front-page French term: « Cette découverte scientifique fait ___ aujourd'hui. »", null, listOf("la une", "le deux", "le coin", "la page bas"), 0, "Faire la une = make front-page headlines."),
                        AssessmentQuestion("b1_u3_l2_q6", QuestionKind.MULTIPLE_CHOICE, "Spot the gérondif subject rule violation:", null, listOf("En entrant dans la salle, le téléphone a sonné. (Who entered? The phone?!)", "En entrant dans la salle, j'ai entendu le téléphone.", "Elle travaille en chantant.", "Il s'est blessé en courant."), 0, "Gérondif must share the same subject as the main clause!"),
                        AssessmentQuestion("b1_u3_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the news brief:", "Tout en soulignant la baisse des prix, le chroniqueur appelle à vérifier les sources officielles.", listOf("While noting falling prices, the columnist urges verifying official sources.", "Prices tripled overnight.", "Official sources refused to comment.", "Everyone canceled subscriptions."), 0, "Tout en soulignant = while nonetheless noting."),
                        AssessmentQuestion("b1_u3_l2_q8", QuestionKind.FILL_BLANK, "Regular gérondif of finir: « ___ son article plus tôt, elle a pris un café. »", null, listOf("En finissant", "En finant", "En fini", "En finir"), 0, "Nous finissons → en finissant.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u3_l3",
                    unitId = "b1_u3",
                    cefr = CefrLevel.B1,
                    orderInUnit = 3,
                    title = "Reported Speech (Discours Indirect)",
                    subtitle = "Saying what someone said, asked, or ordered (present & past tense shifts)",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Statement: Il dit : « Je viens » → Il dit qu'il vient ; Il a dit qu'il venait.", "When reporting verb is PAST (a dit, a expliqué), Présent shifts to Imparfait!", "/il a di kil və.nɛ/", "No tense shift happens if the reporting verb is present ('Il dit qu'il vient')."),
                        StudyCard("Past shift: « J'ai fini » → Il a affirmé qu'il avait fini.", "Passé Composé shifts one step deeper into Plus-que-parfait!", "/kil a.vɛ fi.ni/", "Imparfait stays imparfait."),
                        StudyCard("Future shift: « Je partirai demain » → Elle a promis qu'elle partirait le lendemain.", "Futur Simple shifts into CONDITIONNEL PRÉSENT (called 'future in the past')!", "/kɛl paʁ.ti.ʁɛ/", "Demain → le lendemain; hier → la veille; aujourd'hui → ce jour-là!"),
                        StudyCard("Yes/No question: « Viens-tu ? » → Il m'a demandé si je venais.", "Use SI (never 'que' or 'est-ce que') for indirect yes/no questions!", "/ma də.mɑ̃.de si/", "Notice pronouns also adapt ('tu' → 'je')."),
                        StudyCard("Open WH-question: « Qu'est-ce que tu lis ? » → Il demande ce que je lis.", "'Qu'est-ce que' → CE QUE; 'Qu'est-ce qui' → CE QUI.", "/sə kə ʒə li/", "Où/quand/comment/pourquoi stay unchanged without inversion."),
                        StudyCard("Commands: « Sortez ! » → Le guide nous a dit DE sortir.", "Imperative shifts cleanly into DE + INFINITIVE!", "/a di də sɔʁ.tiʁ/", "Negatives: « Ne criez pas ! » → Il nous a demandé de ne pas crier!"),
                        StudyCard("Reporting verbs beyond 'dire': affirmer, préciser, expliquer, nier, assurer, avouer.", "Upgrade B1/B2 narratives with varied reporting verbs!", "/a.fiʁ.me ... a.vwe/", "Avouer = admit/confess; prétendre = claim; nier = deny."),
                        StudyCard("Selon le porte-parole, la décision entrerait en vigueur lundi.", "According to the spokesperson, the rule would take effect Monday.", "/sə.lɔ̃/", "Clean journalistic summary frame.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u3_l3_q1", QuestionKind.FILL_BLANK, "Future-in-past shift: « Paul a dit : 'Je t'appellerai.' » → « Paul a dit qu'il m'___. »", null, listOf("appellerait", "appellera", "appelle", "a appelé"), 0, "Past reporting verb shifts futur simple → conditionnel présent (appellerait)."),
                        AssessmentQuestion("b1_u3_l3_q2", QuestionKind.FILL_BLANK, "Indirect command: « Le médecin m'a conseillé : 'Reposez-vous !' » → « Il m'a conseillé ___ me reposer. »", null, listOf("de", "que je", "à", "pour"), 0, "Imperatives report via verb + DE + infinitive!"),
                        AssessmentQuestion("b1_u3_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the news report:", "La directrice a précisé qu'elle avait déjà signé l'accord la veille.", listOf("Director clarified she had already signed the deal the day before.", "Director refuses to sign tomorrow.", "Agreement expires next week.", "She is signing right now."), 0, "Plus-que-parfait (avait signé) + la veille (the day before)."),
                        AssessmentQuestion("b1_u3_l3_q4", QuestionKind.FILL_BLANK, "Negative command reported: « Le gardien leur a demandé ___ toucher aux œuvres. »", null, listOf("de ne pas", "ne pas de", "qu'ils ne pas", "pas de"), 0, "Put both 'ne pas' BEFORE infinitive: de ne pas + verb."),
                        AssessmentQuestion("b1_u3_l3_q5", QuestionKind.FILL_BLANK, "Time marker shift in past speech: « Elle a dit le 4 mai : 'Je pars demain.' » → « Elle a dit qu'elle partait ___. »", null, listOf("le lendemain", "demain", "la veille", "hier"), 0, "Demain shifts to le lendemain in reported past!"),
                        AssessmentQuestion("b1_u3_l3_q6", QuestionKind.FILL_BLANK, "Present-to-imparfait shift: « Marc m'a expliqué qu'il ___ en réunion. » (être)", null, listOf("était", "est", "soit", "sera"), 0, "A expliqué (past) shifts 'je suis' → 'il était'."),
                        AssessmentQuestion("b1_u3_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to Emma's summary:", "Le client m'a demandé si nous pouvions lui envoyer un devis mis à jour.", listOf("Client asked whether we could send an updated quote.", "Client complained about the invoice.", "Client cancelled the contract.", "Client paid immediately."), 0, "Demandé si + imparfait; un devis = price quote/estimate."),
                        AssessmentQuestion("b1_u3_l3_q8", QuestionKind.MULTIPLE_CHOICE, "Which reporting verb means 'to admit / confess'?", null, listOf("avouer", "nier", "préciser", "conseiller"), 0, "Avouer = admit; nier = deny.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u3_l4",
                    unitId = "b1_u3",
                    cefr = CefrLevel.B1,
                    orderInUnit = 4,
                    title = "Digital Life, Education & Society",
                    subtitle = "Télétravail, réseaux sociaux, vie privée & égalité des chances",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Le télétravail offre de la souplesse, mais risque d'isoler les salariés.", "Remote work brings flexibility, yet risks isolating employees.", "/te.le.tʁa.vaj/", "La souplesse = flexibility; l'isolement = isolation."),
                        StudyCard("Il faut préserver les données personnelles et le droit à la déconnexion.", "We must protect personal data and the right to disconnect.", "/dʁwa a la de.kɔ.nɛk.sjɔ̃/", "France enacted the famous 'right to disconnect' law after work hours!"),
                        StudyCard("Les écrans captent l'attention des jeunes au détriment du sommeil.", "Screens capture youth attention at the expense of sleep.", "/o de.tʁi.mɑ̃ dy/", "Au détriment de = at the expense/detriment of."),
                        StudyCard("L'enseignement à distance démocratise l'accès au savoir.", "Distance learning democratizes access to knowledge.", "/lɑ̃.sɛɲ.mɑ̃/", "Enseignement / formation continue = education / lifelong training."),
                        StudyCard("L'égalité des chances exige de réduire la fracture numérique.", "Equal opportunity requires bridging the digital divide.", "/fʁak.tyʁ ny.me.ʁik/", "Fracture numérique = gap in internet/tech access."),
                        StudyCard("Selon moi, la vigilance s'impose face aux algorithmes.", "In my view, vigilance is essential regarding algorithms.", "/la vi.ʒi.lɑ̃s sɛ̃.poz/", "S'imposer = to be clearly needed/required."),
                        StudyCard("Mettre en place des ateliers d'éducation aux médias.", "Set up media-literacy workshops.", "/mɛtʁ ɑ̃ plas/", "Mettre en place = implement/put in place (universal B1–C1 verb!)."),
                        StudyCard("Ce phénomène suscite un vif débat au sein de la société.", "This trend sparks lively debate within society.", "/sy.sit œ̃ vif de.ba/", "Susciter un débat = spark a debate.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u3_l4_q1", QuestionKind.MULTIPLE_CHOICE, "What is « le droit à la déconnexion » in French labor culture?", null, listOf("Employees' legal right not to answer work emails/calls outside work hours", "Free public Wi-Fi in parks", "A tax on smartphones", "Remote-only contracts"), 0, "French labor law protects after-hours rest from digital messages."),
                        AssessmentQuestion("b1_u3_l4_q2", QuestionKind.FILL_BLANK, "Idiomatic phrase 'at the expense of': « Trop travailler nuit ___ sa santé. » -> wait: « Il joue toute la nuit ___ son sommeil. »", null, listOf("au détriment de", "grâce à", "en faveur de", "à la une de"), 0, "Au détriment de = at the expense/harm of."),
                        AssessmentQuestion("b1_u3_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the educator:", "La fracture numérique pénalise encore les zones rurales faute de connexion haut débit.", listOf("The digital divide still hurts rural areas due to lack of high-speed internet.", "Rural schools prefer paper textbooks.", "Every village has fiber internet now.", "Students refuse tablets."), 0, "Fracture numérique = digital divide; faute de = due to lack of."),
                        AssessmentQuestion("b1_u3_l4_q4", QuestionKind.FILL_BLANK, "Collocation 'implement / set up': « L'école va ___ un programme de tutorat. »", null, listOf("mettre en place", "prendre place", "donner coup", "faire dehors"), 0, "Mettre en place = establish / put in place."),
                        AssessmentQuestion("b1_u3_l4_q5", QuestionKind.MULTIPLE_CHOICE, "Meaning of « la souplesse d'horaire »:", null, listOf("Schedule flexibility", "Mandatory overtime", "Early retirement", "Strict punch clock"), 0, "Souplesse = flexibility."),
                        AssessmentQuestion("b1_u3_l4_q6", QuestionKind.FILL_BLANK, "Verb meaning 'to spark/arouse debate': « Cette loi ___ de vives réactions. »", null, listOf("suscite", "écoute", "paie", "téléphone"), 0, "Susciter des réactions / un débat."),
                        AssessmentQuestion("b1_u3_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the debate:", "Sans formation continue, les travailleurs risquent d'être dépassés par l'évolution technologique.", listOf("Without ongoing training, workers risk being left behind by tech shifts.", "Training is only for interns.", "Technology never affects jobs.", "Workers already know all software."), 0, "Formation continue = lifelong/continuing training."),
                        AssessmentQuestion("b1_u3_l4_q8", QuestionKind.MULTIPLE_CHOICE, "What are « les données personnelles »?", null, listOf("Personal data / privacy info", "Monthly bank fees", "Public transit fares", "Exam scores"), 0, "Protéger ses données personnelles = protect personal data.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u3_l5",
                    unitId = "b1_u3",
                    cefr = CefrLevel.B1,
                    orderInUnit = 5,
                    title = "TEF & TCF B1 Exam Tactics (NCLC 5–6)",
                    subtitle = "No negative marking, distractor elimination & 10-question sprint",
                    xpReward = 65,
                    plumeReward = 25,
                    studyCards = listOf(
                        StudyCard("Dans le TCF et le TEF actuel, les mauvaises réponses ne retirent aucun point !", "Never leave a blank—no points are deducted for wrong answers!", "/o.kœ̃ pwɛ̃ ʁə.ti.ʁe/", "If time runs down, eliminate 2 distractors and guess smartly."),
                        StudyCard("Méfiez-vous des distracteurs qui répètent mot pour mot l'audio !", "Audio exams love repeating exact audio words inside WRONG choices!", "/me.fje vu/", "The correct answer almost ALWAYS paraphrases using a synonym!"),
                        StudyCard("En CO (Listening), l'enregistrement n'est joué qu'UNE SEULE fois en examen réel.", "Train your ear to catch 'mais / cependant / finalement' updates on the first listen!", "/yn sœl fwa/", "Read the 4 choices BEFORE the clip starts playing whenever shown."),
                        StudyCard("En CE (Reading), repérez d'abord le genre du texte : annonce, courriel, article ou critique.", "Identify text purpose & tone in 5 seconds before scanning details.", "/lə ʒɑ̃ʁ dy tɛkst/", "Match tone words: ironique, enthousiaste, inquiet, neutre."),
                        StudyCard("En Expression Écrite, gardez 4 minutes pour vérifier : genre, accords et conjugaisons.", "Reserving 4 minutes to proofread subject-verb & adjective agreement saves massive points!", "/ʁə.li.ʁ/", "Check every 'être' past participle and plural '-s / -nt'!"),
                        StudyCard("Pour TEF Section A (appel), préparez 8 questions variées en utilisant 'vous'.", "Mix Est-ce que, Qui/Quand/Combien, Y a-t-il, and Pourriez-vous.", "/kɛs.tjɔ̃ va.ʁje/", "Cover price, schedule, location, policy, and special requests."),
                        StudyCard("NCLC 5–6 (B1) ouvre le seuil de naturalisation française ; NCLC 7+ (B2) débloque Express Entry.", "Target scores: ~300–399/699 for B1; 400+/699 for B2!", "/lə sœj/", "Track all 4 skills (CE, CO, EE, EO) evenly."),
                        StudyCard("La régularité bat le bachotage : 20 minutes par jour valent mieux que 3 heures le dimanche.", "Consistency beats cramming!", "/la ʁe.ɡy.la.ʁi.te/", "Use Pip's SRS Memory Review daily to lock vocabulary permanently.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u3_l5_q1", QuestionKind.MULTIPLE_CHOICE, "Should you guess when unsure on TEF or TCF multiple-choice items?", null, listOf("Yes—neither TEF nor TCF deducts penalty points for wrong guesses.", "Never—wrong answers subtract 2 points.", "Only in Reading, never Listening.", "Only on the last 3 items."), 0, "Zero negative marking—never leave an answer blank."),
                        AssessmentQuestion("b1_u3_l5_q2", QuestionKind.MULTIPLE_CHOICE, "In TCF/TEF Listening, why is an option repeating exact audio words verbatim often a trap?", null, listOf("Exam designers recycle audio words out of context; right answers paraphrase.", "Audio never matches transcripts.", "Synonyms are penalized.", "Only short options are right."), 0, "Look for faithful paraphrases rather than word-trap matches."),
                        AssessmentQuestion("b1_u3_l5_q3", QuestionKind.LISTENING_CHOICE, "Catch the final update (distractor training):", "La conférence devait avoir lieu mardi à Lyon, puis on l'a avancée à lundi matin à Grenoble.", listOf("Moved earlier to Monday morning in Grenoble.", "Happens Tuesday in Lyon as planned.", "Postponed to Wednesday in Paris.", "Cancelled permanently."), 0, "Avancer un rendez-vous = move earlier; reporter = postpone!"),
                        AssessmentQuestion("b1_u3_l5_q4", QuestionKind.MULTIPLE_CHOICE, "How many times do official TCF/TEF exams play each Listening (CO) recording?", null, listOf("Once only (no replays in real exam conditions!)", "Three times automatically", "Unlimited replays", "Twice after reading text"), 0, "Real CO plays once—use Pip's Timed Exam mode to practice authentically!"),
                        AssessmentQuestion("b1_u3_l5_q5", QuestionKind.FILL_BLANK, "Proofread check for plural 's': « Les lettres que j'ai ___ hier étaient longues. » (écrire)", null, listOf("écrites", "écrit", "écris", "écrite"), 0, "Preceding feminine plural COD 'les lettres' → écrites."),
                        AssessmentQuestion("b1_u3_l5_q6", QuestionKind.MULTIPLE_CHOICE, "Which score on the 699-point TEF/TCF scale roughly opens B1 (NCLC 5–6)?", null, listOf("300–399 / 699", "100–199 / 699", "50–120 / 699", "600–699 / 699"), 0, "B1 ≈ 300–399; B2 ≈ 400–499; C1 ≈ 500–599; C2 ≈ 600–699."),
                        AssessmentQuestion("b1_u3_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to the tone check:", "Oui, bien sûr, doubler les tarifs sans améliorer le service est une idée absolument brillante...", listOf("Irony / sarcasm criticizing a price hike without service improvement.", "Enthusiastic support for higher prices.", "Neutral factual announcement.", "Gratitude to management."), 0, "Tone awareness catches sarcasm/irony in B1–C1 exams!"),
                        AssessmentQuestion("b1_u3_l5_q8", QuestionKind.MULTIPLE_CHOICE, "What is the smartest way to spend the last 4 minutes of Written Expression (EE)?", null, listOf("Proofread verb conjugations, gender/plural agreements & connectors.", "Add 10 unrelated adjectives.", "Erase your conclusion.", "Rewrite everything in pencil."), 0, "Targeted proofreading catches costly agreement slips.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b1_u3_rev_1", QuestionKind.FILL_BLANK, "Indirect future: « Léa a promis : 'J'arriverai tôt.' » → « Léa a promis qu'elle ___ tôt. »", null, listOf("arriverait", "arrivera", "arrive", "est arrivée"), 0, "Future shifts to conditionnel présent after past reporting verb."),
                AssessmentQuestion("b1_u3_rev_2", QuestionKind.FILL_BLANK, "Gérondif irregular: « ___ patient, on résout bien des soucis. » (être)", null, listOf("En étant", "En ayant", "En sont", "En est"), 0, "Être → en étant."),
                AssessmentQuestion("b1_u3_rev_3", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Le responsable a annoncé que la réunion prévue jeudi serait finalement reportée à lundi prochain.", listOf("Thursday's meeting was postponed until next Monday.", "The meeting moved earlier to Wednesday.", "Monday's meeting is cancelled.", "Everyone is working remotely Thursday."), 0, "Serait reportée = would be postponed."),
                AssessmentQuestion("b1_u3_rev_4", QuestionKind.MULTIPLE_CHOICE, "Formal cover-letter word for 'attached herewith':", null, listOf("ci-joint", "ci-dessus", "en bas", "par là"), 0, "Veuillez trouver ci-joint mon CV."),
                AssessmentQuestion("b1_u3_rev_5", QuestionKind.FILL_BLANK, "Negative indirect command: « Il m'a conseillé ___ oublier mes clés. »", null, listOf("de ne pas", "ne pas de", "qu'il ne pas", "de pas"), 0, "Conseiller de ne pas + infinitive."),
                AssessmentQuestion("b1_u3_rev_6", QuestionKind.FILL_BLANK, "Contrast gérondif: « ___ respectant la tradition, ce chef innove. »", null, listOf("Tout en", "Sans en", "Pour", "Avant"), 0, "Tout en + -ant = while still/nonetheless."),
                AssessmentQuestion("b1_u3_rev_7", QuestionKind.MULTIPLE_CHOICE, "Weekly newspaper term:", null, listOf("Un hebdomadaire", "Un quotidien", "Un mensuel", "Un brouillon"), 0, "Hebdomadaire = weekly."),
                AssessmentQuestion("b1_u3_rev_8", QuestionKind.FILL_BLANK, "Society phrase: « Il faut ___ des ateliers numériques pour tous. » (implement)", null, listOf("mettre en place", "mettre dehors", "prendre place", "donner lieu"), 0, "Mettre en place = set up / implement.")
            )
        ),

        CurriculumUnit(
            id = "b1_u4",
            cefr = CefrLevel.B1,
            orderInLevel = 4,
            title = "Unit 14 • Culture, Consumer Rights & B1 Capstone (NCLC 6)",
            description = "Handle returns & complaints, review films/books, master indefinites (chacun/aucun/n'importe) & Passive Voice.",
            trophyTitle = "Laurier B1 Certifié",
            lessons = listOf(
                CurriculumLesson(
                    id = "b1_u4_l1",
                    unitId = "b1_u4",
                    cefr = CefrLevel.B1,
                    orderInUnit = 1,
                    title = "Consumer Rights, Returns & Complaints",
                    subtitle = "Service après-vente, garantie, défectueux, réclamation & dédommagement",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("L'appareil est défectueux dès la première utilisation ; il est sous garantie.", "The device is defective from first use; it's under warranty.", "/de.fɛk.tɥø ... ɡa.ʁɑ̃.ti/", "Sous garantie = under warranty; tomber en panne = break down."),
                        StudyCard("Je souhaite contacter le service après-vente (SAV) pour une réclamation.", "I'd like to contact after-sales customer support to file a claim.", "/yn ʁe.kla.ma.sjɔ̃/", "Faire une réclamation = lodge a complaint/claim."),
                        StudyCard("Malgré trois relances par courriel, ma commande n'est toujours pas livrée.", "Despite three follow-up emails, my order still hasn't been delivered.", "/ʁə.lɑ̃s/", "Une relance = follow-up reminder; un délai de livraison = delivery timeframe."),
                        StudyCard("Conformément aux conditions générales, j'exige un remboursement intégral.", "In accordance with terms & conditions, I demand a full refund.", "/kɔ̃.fɔʁ.me.mɑ̃ o/", "Conformément à = in accordance with (classic TEF Section B complaint word!)."),
                        StudyCard("La facture comporte une erreur de facturation de quarante euros.", "The invoice contains a 40-euro billing error.", "/yn e.ʁœʁ/", "Comporter = contain/include; erreur de facturation = billing mistake."),
                        StudyCard("À défaut d'échange, je demanderai un geste commercial ou un avoir.", "Failing an exchange, I'll request a goodwill discount or store credit.", "/œ̃.n‿a.vwaʁ/", "Un avoir = store credit voucher; un geste commercial = goodwill gesture/discount."),
                        StudyCard("Veuillez accuser réception de ce courrier dans les plus brefs délais.", "Please acknowledge receipt of this letter as soon as possible.", "/da.ky.ze ʁe.sɛp.sjɔ̃/", "Accuser réception = acknowledge receipt; dans les plus brefs délais = promptly."),
                        StudyCard("Faute de réponse sous huitaine, je saisirai le médiateur.", "Failing a reply within 8 days, I will escalate to the ombudsman.", "/sɛ.ziʁ lə me.dja.tœʁ/", "Faute de = for lack of; sous huitaine = within one week.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u4_l1_q1", QuestionKind.MULTIPLE_CHOICE, "What is « un avoir » offered by a French store after returning an item?", null, listOf("A store credit voucher for future purchases", "A late penalty fee", "A receipt copy", "A shipping box"), 0, "Un avoir = store credit; un remboursement = cash/card refund."),
                        AssessmentQuestion("b1_u4_l1_q2", QuestionKind.FILL_BLANK, "Formal letter citation: « ___ vos conditions de vente, ce produit est couvert deux ans. »", null, listOf("Conformément à", "Grâce que", "Malgré de", "À faute de"), 0, "Conformément à = pursuant to / in accordance with."),
                        AssessmentQuestion("b1_u4_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the customer support agent:", "Nous sommes navrés pour ce colis endommagé ; nous vous envoyons un appareil de remplacement sans frais.", listOf("Apologizes for damaged parcel; sending a free replacement unit.", "Refuses warranty after 2 days.", "Charges 20 euros return shipping.", "Asks you to repair it yourself."), 0, "Endommagé = damaged; sans frais = free of charge."),
                        AssessmentQuestion("b1_u4_l1_q4", QuestionKind.MULTIPLE_CHOICE, "What is « une relance » in formal customer service?", null, listOf("A follow-up reminder message", "A product launch", "A discount code", "A gift card"), 0, "Relancer quelqu'un = follow up with someone."),
                        AssessmentQuestion("b1_u4_l1_q5", QuestionKind.FILL_BLANK, "Polite firmness: « Pourriez-vous m'accorder un ___ commercial suite à ce retard ? »", null, listOf("geste", "coup", "fait", "don"), 0, "Un geste commercial = goodwill credit/discount."),
                        AssessmentQuestion("b1_u4_l1_q6", QuestionKind.FILL_BLANK, "Promptly formula: « Merci d'agir dans les plus ___ délais. »", null, listOf("brefs", "courts", "rapides", "petits"), 0, "Fixed formal idiom: dans les plus brefs délais."),
                        AssessmentQuestion("b1_u4_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the complaint:", "Mon lave-linge neuf est tombé en panne au bout de trois jours et personne ne répond au SAV !", listOf("New washing machine broke down after 3 days and customer service isn't answering.", "Washing machine arrived 3 days early.", "Bought a used fridge.", "Got a full refund immediately."), 0, "Tomber en panne = break down; SAV = after-sales service."),
                        AssessmentQuestion("b1_u4_l1_q8", QuestionKind.MULTIPLE_CHOICE, "What does « sous huitaine » mean in French admin letters?", null, listOf("Within eight days / roughly a week", "After eight months", "At eight o'clock sharp", "Eight times in a row"), 0, "Sous huitaine = within one week.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u4_l2",
                    unitId = "b1_u4",
                    cefr = CefrLevel.B1,
                    orderInUnit = 2,
                    title = "Cinema, Books & Cultural Critique",
                    subtitle = "Intrigue, mise en scène, jeu d'acteurs, coup de cœur & décevoir",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Ce long métrage raconte l'histoire bouleversante d'un chef d'orchestre.", "This feature film tells the moving story of a conductor.", "/lɔ̃ me.tʁaʒ/", "Court métrage = short film; long métrage = feature film; VOST = subtitled original audio!"),
                        StudyCard("La mise en scène sobre et la bande originale subliment le scénario.", "The understated directing and soundtrack elevate the screenplay.", "/miz ɑ̃ sɛn/", "Le metteur en scène (theater) / le réalisateur (film director)."),
                        StudyCard("Le jeu des acteurs est d'une justesse remarquable.", "The acting is remarkably spot-on.", "/lə ʒø de.z‿ak.tœʁ/", "Un rôle = a role; tourner un film = shoot a movie."),
                        StudyCard("Mon coup de cœur de l'année ! C'est un chef-d'œuvre incontournable.", "My favorite pick of the year! It's a must-see masterpiece.", "/ku də kœʁ/", "Coup de cœur = personal favorite; incontournable = unmissable/essential."),
                        StudyCard("En revanche, la fin m'a un peu déçu(e) par son rythme lent.", "On the other hand, the ending slightly disappointed me with its slow pace.", "/ma de.sy/", "Décevoir (je déçois, j'ai déçu) = disappoint; décevant = disappointing!"),
                        StudyCard("L'intrigue tient le lecteur en haleine du début à la fin.", "The plot keeps the reader on the edge of their seat from start to finish.", "/ɑ̃.n‿a.lɛn/", "Tenir en haleine = keep in suspense!"),
                        StudyCard("Ce roman aborde avec finesse des thèmes universels tels que l'exil.", "This novel delicately tackles universal themes such as exile.", "/a.bɔʁd/", "Aborder un thème = tackle/address a theme; tel que = such as."),
                        StudyCard("Je vous le recommande vivement si vous appréciez les récits policiers.", "I warmly recommend it if you enjoy mystery/detective stories.", "/vɔ.z‿ɑ̃ ʁə.kɔ.mɑ̃d/", "Vivement = warmly/strongly; un polar = detective novel.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u4_l2_q1", QuestionKind.MULTIPLE_CHOICE, "On a French movie poster, what does « VOSTFR » mean?", null, listOf("Original audio version with French subtitles", "French dubbed version", "Black-and-white classic", "Director's commentary only"), 0, "VOST = Version Originale Sous-Titrée; VF = French dubbed!"),
                        AssessmentQuestion("b1_u4_l2_q2", QuestionKind.FILL_BLANK, "Past participle of décevoir: « Malgré un bon casting, le film m'a ___. »", null, listOf("déçu", "décevé", "déçui", "décevu"), 0, "Décevoir → j'ai déçu (with ç!)."),
                        AssessmentQuestion("b1_u4_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the book review:", "Ce roman policier est mon grand coup de cœur de l'automne : l'intrigue tient le lecteur en haleine !", listOf("Detective novel is her favorite pick of fall; plot keeps readers hooked.", "She stopped reading halfway because it was boring.", "It's a nonfiction history textbook.", "The ending ruined the book."), 0, "Coup de cœur = favorite; tenir en haleine = keep in suspense."),
                        AssessmentQuestion("b1_u4_l2_q4", QuestionKind.MULTIPLE_CHOICE, "What is « un chef-d'œuvre »?", null, listOf("A masterpiece", "A movie stuntman", "A bookshop owner", "A theater ticket"), 0, "Notice silent 'f' in plural 'des chefs-d'œuvre' (/ʃe dœvʁ/), pronounced in singular (/ʃɛ dœvʁ/)."),
                        AssessmentQuestion("b1_u4_l2_q5", QuestionKind.FILL_BLANK, "Film vocabulary: « La ___ originale de ce film a gagné un César. » (soundtrack)", null, listOf("bande", "scène", "mise", "carte"), 0, "La bande originale (BO) = movie soundtrack."),
                        AssessmentQuestion("b1_u4_l2_q6", QuestionKind.FILL_BLANK, "Warm recommendation: « Je recommande ___ cette exposition à tous les curieux. »", null, listOf("vivement", "gravement", "lentement", "aucunement"), 0, "Recommander vivement = warmly recommend."),
                        AssessmentQuestion("b1_u4_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the theater critic:", "Si les décors restent minimalistes, le jeu d'acteurs compense largement par son intensité.", listOf("Though sets are minimalist, the acting more than makes up with intensity.", "Sets were lavish and expensive.", "Actors forgot their lines.", "The play lasted five hours."), 0, "Jeu d'acteurs = acting performance."),
                        AssessmentQuestion("b1_u4_l2_q8", QuestionKind.MULTIPLE_CHOICE, "What does « incontournable » mean in cultural guides?", null, listOf("Unmissable / a must-see", "Impossible to understand", "Out of print", "Strictly forbidden"), 0, "Incontournable = impossible to skip / essential.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u4_l3",
                    unitId = "b1_u4",
                    cefr = CefrLevel.B1,
                    orderInUnit = 3,
                    title = "Indefinite Pronouns & Adjectives",
                    subtitle = "Chacun, aucun, quelqu'un de + adj, n'importe quel/quoi/qui",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Chacun (each one — pronoun) vs Chaque (each/every — BEFORE noun only).", "Chacun a son avis ; Chaque étudiant reçoit un livre.", "/ʃa.kœ̃ ... ʃak/", "CRITICAL: NEVER put 'chaque' alone without a noun (*chaque a dit* → Chacun a dit)!"),
                        StudyCard("Aucun(e) + ne (none / not a single one — ALWAYS SINGULAR!).", "Aucune erreur n'a été tolérée ; Aucun des candidats n'est venu.", "/o.kœ̃ ... o.kyn/", "Even after 'aucun des + plural', keep the verb SINGULAR!"),
                        StudyCard("Quelqu'un DE génial / quelque chose D'intéressant / rien DE neuf.", "Indefinite pronouns + DE + masculine singular adjective!", "/ʁjɛ̃ də nœf/", "ALWAYS insert DE + masculine singular adjective after quelqu'un, quelque chose, rien, personne!"),
                        StudyCard("N'importe qui (anyone), n'importe quoi (anything/nonsense), n'importe où (anywhere), n'importe quand.", "'No matter who/what/where/when'!", "/nɛ̃.pɔʁt kwa/", "Tu dis n'importe quoi = You're talking nonsense!"),
                        StudyCard("N'importe quel(le)(s) + noun = Any (whichever) noun!", "Choisis n'importe quelle date, je suis disponible.", "/nɛ̃.pɔʁt kɛl/", "Agrees with the noun: n'importe quel jour / n'importe quelles heures."),
                        StudyCard("Certains (some people), plusieurs (several — invariable!), la plupart (+ PLURAL verb!).", "La plupart des étudiants SONT motivés.", "/la ply.paʁ/", "Notice LA PLUPART DES + plural noun takes a PLURAL verb (sont, ont), while 'tout le monde' takes SINGULAR (est)!"),
                        StudyCard("Tout le monde EST d'accord vs Tous les participants SONT d'accord.", "Everyone (tout le monde) = ALWAYS 3rd person singular!", "/tu lə mɔ̃d ɛ/", "Classic mistake: *Tout le monde sont là* → Tout le monde EST là!"),
                        StudyCard("Quiconque (whoever — formal) / Tel(le)(s) (such / like).", "Quiconque souhaite réussir doit persévérer.", "/ki.kɔ̃k/", "Quiconque = anyone who (formal C1-ready pronoun).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u4_l3_q1", QuestionKind.FILL_BLANK, "Indefinite + DE + adj: « Il y a quelque chose ___ dans ce silence. » (strange)", null, listOf("d'étrange", "étrange", "de étrange", "d'étranges"), 0, "Quelque chose / rien / personne + DE + masculine singular adjective!"),
                        AssessmentQuestion("b1_u4_l3_q2", QuestionKind.FILL_BLANK, "Every/Each pronoun vs adj: « ___ doit apporter sa pièce d'identité. » (Each person)", null, listOf("Chacun", "Chaque", "Chaque un", "Plusieurs"), 0, "Standalone pronoun = chacun (fem. chacune); chaque needs a noun!"),
                        AssessmentQuestion("b1_u4_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the team rule:", "Aucune de ces excuses n'est valable ; chacun doit rendre son rapport à temps.", listOf("None of those excuses are valid; each person must submit their report on time.", "Several excuses were accepted.", "Everyone is late today.", "Nobody wrote a report."), 0, "Aucune de... takes singular verb (n'est); chacun = each one."),
                        AssessmentQuestion("b1_u4_l3_q4", QuestionKind.FILL_BLANK, "Singular verb trap: « Tout le monde ___ impatient de commencer ! » (être)", null, listOf("est", "sont", "sommes", "êtes"), 0, "Tout le monde ALWAYS takes 3rd-person singular (est)!"),
                        AssessmentQuestion("b1_u4_l3_q5", QuestionKind.FILL_BLANK, "Plural verb after 'la plupart': « La plupart des Français ___ le pain frais. » (aimer)", null, listOf("aiment", "aime", "aimons", "est aimé"), 0, "La plupart de + plural noun → plural verb (aiment)!"),
                        AssessmentQuestion("b1_u4_l3_q6", QuestionKind.MULTIPLE_CHOICE, "Meaning of « Il raconte n'importe quoi ! »:", null, listOf("He is talking complete nonsense!", "He tells amazing true stories.", "He rarely speaks aloud.", "He asks everyone politely."), 0, "N'importe quoi = anything at all / nonsense."),
                        AssessmentQuestion("b1_u4_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to Maya:", "Tu peux passer me voir n'importe quand cette semaine, je n'ai rien de prévu.", listOf("You can drop by anytime this week; I have nothing planned.", "Wait until next month.", "I'm busy every single evening.", "Call before noon only."), 0, "N'importe quand = anytime; rien de prévu = nothing planned."),
                        AssessmentQuestion("b1_u4_l3_q8", QuestionKind.FILL_BLANK, "Agree 'n'importe quel': « Prends ___ chaise, elles sont toutes libres. » (f.s.)", null, listOf("n'importe quelle", "n'importe quel", "n'importe quoi", "chacune"), 0, "Chaise is feminine singular → n'importe quelle.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u4_l4",
                    unitId = "b1_u4",
                    cefr = CefrLevel.B1,
                    orderInUnit = 4,
                    title = "Passive Voice & Natural Alternatives",
                    subtitle = "Être + PP + par/de vs Pronominal passive (Cela se dit) & On",
                    xpReward = 60,
                    plumeReward = 22,
                    studyCards = listOf(
                        StudyCard("Le pont a été construit en 1889 par Eiffel.", "Passive formula: ÊTRE (in any tense!) + Past Participle (agrees with subject!).", "/a e.te kɔ̃s.tʁɥi/", "La lettre sera envoyée demain (future passive); La loi est votée (present passive)."),
                        StudyCard("Agent preposition: PAR (actions) vs DE (feelings/states/habitual facts).", "Elle est aimée DE tous ; La ville est entourée DE montagnes.", "/ɑ̃.tu.ʁe də/", "Respecté de, apprécié de, couvert de, rempli de use DE instead of PAR!"),
                        StudyCard("FRENCH PREFERS 'ON' over clunky passives: On m'a volé mon sac (NOT *J'ai été volé*!).", "CRITICAL: Indirect objects (give TO, tell TO, steal FROM) CANNOT become French passive subjects!", "/ɔ̃ ma vɔ.le/", "Never translate English 'I was told' as *Je suis été dit* → On m'a dit que!"),
                        StudyCard("Only DIRECT transitive objects can flip into passive: On a invité Paul → Paul a été invité.", "Test: Can the noun take le/la directly? If yes, passive works; if 'à', use ON!", "/pɔl a e.te ɛ̃.vi.te/", "Téléphoner À Marie → On a téléphoné à Marie (NOT *Marie a été téléphonée*!)."),
                        StudyCard("Pronominal Passive (everyday idiom!): Ça ne se fait pas ! / Ça se prononce comment ?", "Thing + se + 3rd-person verb = 'is done / is said / is sold'!", "/sa sə pʁɔ.nɔ̃s/", "Ce vin se boit frais = This wine is drunk chilled!"),
                        StudyCard("Les billets se vendent uniquement en ligne.", "Tickets are sold online only.", "/sə vɑ̃d/", "Cleaner and more idiomatic than 'Les billets sont vendus...' for general habits."),
                        StudyCard("L'immeuble s'est construit en six mois ; Ce mot s'écrit avec deux T.", "Reflexive passive even works in past tenses and spelling questions!", "/sə kɔ̃s.tʁɥi/", "Comment s'écrit votre nom ?"),
                        StudyCard("Se faire + infinitive (get oneself done / experience): Il s'est fait embaucher / renvoyer.", "Dynamic passive often heard in news & conversation!", "/sɛ fɛ.t‿ɑ̃.bo.ʃe/", "Elle s'est fait couper les cheveux = She got her hair cut.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u4_l4_q1", QuestionKind.MULTIPLE_CHOICE, "Translate 'I was told that the train is late' into natural French (avoiding English passive trap!):", null, listOf("On m'a dit que le train avait du retard.", "Je suis été dit que le train est tard.", "J'ai été dit le train en retard.", "Le train m'était dit."), 0, "Dire À quelqu'un cannot flip to passive 'je'—use active 'On m'a dit'!"),
                        AssessmentQuestion("b1_u4_l4_q2", QuestionKind.FILL_BLANK, "Passive agent with state/emotion: « Ce professeur est respecté ___ tous ses élèves. »", null, listOf("de", "par à", "avec", "pour"), 0, "Emotion/state verbs (aimé, respecté, entouré, couvert) take DE."),
                        AssessmentQuestion("b1_u4_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the wine steward:", "Ce fromage se déguste à température ambiante et ce vin blanc se sert bien frais.", listOf("This cheese is enjoyed at room temp; this white wine is served chilled.", "Serve both straight from the freezer.", "Heat the cheese in the oven.", "Neither item is sold here."), 0, "Pronominal passive: se déguste / se sert."),
                        AssessmentQuestion("b1_u4_l4_q4", QuestionKind.FILL_BLANK, "Passé composé passive (fem. pluriel): « Les nouvelles mesures ___ hier. » (voter)", null, listOf("ont été votées", "sont été votées", "ont votées", "étaient voté"), 0, "Passé composé of être = ont été + agreed participle votées!"),
                        AssessmentQuestion("b1_u4_l4_q5", QuestionKind.MULTIPLE_CHOICE, "Ask how a French word is spelled using the pronominal passive:", null, listOf("Comment s'écrit ce mot ?", "Comment écrit-il ce mot ?", "Comment est écrivant ce mot ?", "Comment on a écrit ça ?"), 0, "Comment ça s'écrit ? / Comment s'écrit ce mot ?"),
                        AssessmentQuestion("b1_u4_l4_q6", QuestionKind.FILL_BLANK, "Dynamic 'se faire + inf': « Mon vélo ___ réparer ce matin. » (is getting repaired — wait, for a person: « Paul ___ embaucher chez Airbus ! »)", null, listOf("s'est fait", "est fait", "s'a fait", "a fait"), 0, "Se faire embaucher = get hired → Paul s'est fait embaucher!"),
                        AssessmentQuestion("b1_u4_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the museum tour:", "La cathédrale a été restaurée au XIXe siècle par Viollet-le-Duc.", listOf("The cathedral was restored in the 19th century by Viollet-le-Duc.", "The cathedral burned down in 1850.", "Only one tower was built.", "Visitors restore it every summer."), 0, "Action passive + named agent takes PAR."),
                        AssessmentQuestion("b1_u4_l4_q8", QuestionKind.FILL_BLANK, "Everyday cultural warning: « Parler la bouche pleine, ça ne ___ pas ! »", null, listOf("se fait", "fait", "est fait par", "se dit à"), 0, "Ça ne se fait pas = That isn't done / It's rude.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u4_l5",
                    unitId = "b1_u4",
                    cefr = CefrLevel.B1,
                    orderInUnit = 5,
                    title = "B1 Synthesis & Transition to B2 (NCLC 7)",
                    subtitle = "Mixed tense mastery, precision verbs & IRCC Express Entry readiness",
                    xpReward = 65,
                    plumeReward = 25,
                    studyCards = listOf(
                        StudyCard("Bridge present, past, future, conditional & subjunctive seamlessly inside one narrative.", "Example: Quand j'étais jeune, je pensais que ce serait dur, mais bien que j'aie hésité, j'ai réussi !", "/bjɛ̃ kə ʒɛ e.zi.te/", "Demonstrates full B1 command ready for B2 argumentation."),
                        StudyCard("Distinguer: 'à travers' (across/through) vs 'au bout de' (at the end of) vs 'au cours de' (during).", "Elevated time & space prepositions for B2!", "/o kuʁ də/", "Au cours de l'année = over the course of the year."),
                        StudyCard("S'intéresser À, participer À, renoncer À, hésiter À vs dépendre DE, profiter DE, se méfier DE.", "Lock key verb prepositions before B2!", "/pʁɔ.fi.te də/", "Notice 'profiter de' = make the most of / take advantage of (positive OR negative)!"),
                        StudyCard("En dépit des obstacles, nous sommes parvenus à un accord.", "In spite of obstacles, we managed to reach an agreement.", "/paʁ.və.niʁ a/", "Parvenir à (+ noun or inf) = succeed in / manage to reach."),
                        StudyCard("Il s'agit DE + noun/infinitive = It is a question of / It concerns.", "NEVER say *Il agit de*—always reflexive IL S'AGIT DE!", "/il sa.ʒi də/", "Dans cet article, il s'agit de l'économie verte."),
                        StudyCard("Avoir lieu (take place) vs Tenir compte de (take into account).", "Two indispensable formal collocations!", "/tə.niʁ kɔ̃t də/", "Nous tiendrons compte de vos remarques = We will take your remarks into account."),
                        StudyCard("Donner raison à quelqu'un vs Donner tort à someone.", "Prove someone right vs prove someone wrong.", "/dɔ.ne ʁɛ.zɔ̃ a/", "L'avenir lui a donné raison = Time proved him right."),
                        StudyCard("Cap sur B2 (NCLC 7–8) : 3e conditionnel, fait divers et dissertation !", "Full speed ahead to B2 (NCLC 7–8): 3rd conditional, press writing & essays!", "/kap syʁ be dø/", "Pass Unit 14 Revision to unlock CEFR B2!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u4_l5_q1", QuestionKind.FILL_BLANK, "Fixed impersonal collocation: « Dans ce débat, ___ de trouver un juste équilibre. »", null, listOf("il s'agit", "il agit", "ça fait", "il s'y est"), 0, "Il s'agit de = It is a matter of / It's about."),
                        AssessmentQuestion("b1_u4_l5_q2", QuestionKind.FILL_BLANK, "Verb preposition: « Il faut absolument ___ compte des besoins locaux. »", null, listOf("tenir", "prendre", "faire", "avoir"), 0, "Tenir compte de = take into account."),
                        AssessmentQuestion("b1_u4_l5_q3", QuestionKind.LISTENING_CHOICE, "Listen to the milestone reflection:", "Bien que la grammaire m'ait semblé difficile au début, nous sommes parvenus à tenir une vraie conversation.", listOf("Though grammar seemed hard at first, they managed to hold a real conversation.", "Grammar stayed impossible all year.", "They skipped conversation practice.", "She switched back to English."), 0, "Parvenir à = succeed in / manage to."),
                        AssessmentQuestion("b1_u4_l5_q4", QuestionKind.FILL_BLANK, "Preposition with profiter: « Nous avons profité ___ beau temps pour randonner. »", null, listOf("du", "au", "le", "par le"), 0, "Profiter DE + le = du."),
                        AssessmentQuestion("b1_u4_l5_q5", QuestionKind.FILL_BLANK, "Collocation 'take place': « La remise des diplômes ___ vendredi prochain. »", null, listOf("aura lieu", "prendra place", "tiendra endroit", "fera place"), 0, "Avoir lieu = take place (never *prendre place* for events!)."),
                        AssessmentQuestion("b1_u4_l5_q6", QuestionKind.MULTIPLE_CHOICE, "Meaning of « Ce résultat lui a donné raison »:", null, listOf("This outcome proved him right.", "He apologized for being wrong.", "He forgot his argument.", "They gave him a prize."), 0, "Donner raison à quelqu'un = prove/declare someone right."),
                        AssessmentQuestion("b1_u4_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to the advice:", "Méfiez-vous des fausses promesses et profitez plutôt de cette formation certifiante.", listOf("Be wary of false promises and take advantage of this certifying training.", "Trust every email advertisement.", "Avoid official training programs.", "Wait until next year to enroll."), 0, "Se méfier de = be wary of / distrust."),
                        AssessmentQuestion("b1_u4_l5_q8", QuestionKind.MULTIPLE_CHOICE, "Verb preposition check: which pair is 100% accurate?", null, listOf("participer à / dépendre de", "participer dans / dépendre sur", "participer de / dépendre à", "dépendre en / renoncer de"), 0, "Participer à; dépendre de!")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b1_u4_rev_1", QuestionKind.FILL_BLANK, "Complaint letter formula: « ___ garanties légales, je demande l'échange. »", null, listOf("Conformément aux", "Malgré que", "En dépit", "À faute des"), 0, "Conformément à + les = aux."),
                AssessmentQuestion("b1_u4_rev_2", QuestionKind.FILL_BLANK, "Indefinite + DE + adj: « Nous avons vu quelqu'un ___ au festival. » (famous)", null, listOf("de célèbre", "célèbre", "du célèbre", "de célèbres"), 0, "Quelqu'un + de + masc. sing. adj."),
                AssessmentQuestion("b1_u4_rev_3", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Les billets de ce spectacle se vendent très vite ; il s'agit de réserver avant vendredi.", listOf("Show tickets sell very fast; it's a matter of booking before Friday.", "Tickets are free at the door.", "Show was moved to next month.", "Wait until Friday evening."), 0, "Pronominal passive (se vendent) + il s'agit de."),
                AssessmentQuestion("b1_u4_rev_4", QuestionKind.MULTIPLE_CHOICE, "Avoid the indirect passive trap for 'She was offered a job':", null, listOf("On lui a proposé un poste.", "Elle a été proposée un poste.", "Elle est proposée un poste.", "Un poste s'est proposé elle."), 0, "Proposer À quelqu'un → On lui a proposé!"),
                AssessmentQuestion("b1_u4_rev_5", QuestionKind.FILL_BLANK, "Singular vs Plural: « Tout le monde ___ là, mais la plupart des invités ___ déjà partis. »", null, listOf("est / sont", "sont / est", "est / est", "sont / sont"), 0, "Tout le monde = singular; la plupart des + pl = plural."),
                AssessmentQuestion("b1_u4_rev_6", QuestionKind.FILL_BLANK, "Collocation 'take place': « Le sommet ___ à Genève au printemps. »", null, listOf("aura lieu", "prendra place", "sera endroit", "tiendra compte"), 0, "Avoir lieu = take place."),
                AssessmentQuestion("b1_u4_rev_7", QuestionKind.FILL_BLANK, "Movie review verb: « L'intrigue de ce roman m'a vraiment ___. » (disappointed)", null, listOf("déçu", "déçue", "décevé", "déçui"), 0, "'m'' is m.s. or generic here; note déçu is the irregular past participle of décevoir!"),
                AssessmentQuestion("b1_u4_rev_8", QuestionKind.MULTIPLE_CHOICE, "What is « un geste commercial »?", null, listOf("A goodwill discount/voucher offered by a business", "A rude gesture", "A company merger", "A product warranty"), 0, "Un geste commercial = customer goodwill concession.")
            )
        )
    )
}
