package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

object FrenchB2Curriculum {

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "b2_u1",
            cefr = CefrLevel.B2,
            orderInLevel = 1,
            title = "Unit 15 • Complex Hypotheses & Registers (NCLC 7)",
            description = "Master 3rd conditionals, subjunctive clauses, double pronouns, formal vs informal registers & futur antérieur.",
            trophyTitle = "NCLC 7+ Diplomat Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "b2_u1_l1",
                    unitId = "b2_u1",
                    cefr = CefrLevel.B2,
                    orderInUnit = 1,
                    title = "Conditional Past & Regret",
                    subtitle = "Si + plus-que-parfait → conditionnel passé",
                    xpReward = 70,
                    plumeReward = 25,
                    studyCards = listOf(
                        StudyCard("Si j'avais su, je serais venu plus tôt.", "If I had known, I would have come earlier.", "/si ʒa.vɛ sy ʒə sə.ʁɛ və.ny/", "3rd conditional: Si + plus-que-parfait → conditionnel passé."),
                        StudyCard("Vous auriez dû vérifier la date limite.", "You should have checked the deadline.", "/vu.z‿o.ʁje dy/", "Aurais/auriez dû + infinitive = should have (hindsight reproach/regret)."),
                        StudyCard("À votre place, j'aurais accepté cette offre.", "In your shoes, I would have accepted that offer.", "/a vɔtʁ plas/", "Polite hypothetical advice using past conditional."),
                        StudyCard("Au cas où il y aurait un retard, prévenez-moi.", "In case there is a delay, let me know.", "/o ka u/", "Au cas où ALWAYS takes the conditional!"),
                        StudyCard("Sans votre aide, nous n'aurions jamais réussi.", "Without your help, we would never have succeeded.", "/sɑ̃ vɔtʁ ɛd/", "Sans + noun can cleanly replace a negative si-clause."),
                        StudyCard("J'aurais aimé assister à la conférence.", "I would have liked to attend the conference.", "/ʒo.ʁɛ.z‿ɛ.me/", "Polite regret: j'aurais aimé / j'aurais voulu + infinitive."),
                        StudyCard("Il aurait fallu anticiper cette panne.", "We/One should have anticipated this outage.", "/il o.ʁɛ fa.ly/", "Impersonal il aurait fallu + infinitive expresses collective hindsight."),
                        StudyCard("Si tu avais pris le train, tu serais déjà arrivé.", "If you had taken the train, you would already be here.", "/ty sə.ʁɛ de.ʒa a.ʁi.ve/", "Check avoir vs être auxiliaries in conditionnel passé (serais arrivé).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u1_l1_q1", QuestionKind.FILL_BLANK, "Complete: « S'il ___ plus tôt, il n'aurait pas raté le train. » (partir)", null, listOf("était parti", "partait", "est parti", "partira"), 0, "Si + plus-que-parfait (était parti) pairs with conditionnel passé."),
                        AssessmentQuestion("b2_u1_l1_q2", QuestionKind.MULTIPLE_CHOICE, "How do you express 'I should have called'?", null, listOf("J'aurais dû appeler.", "Je devais appeler.", "Je dois avoir appelé.", "J'avais dû appeler."), 0, "Devoir in past conditional (j'aurais dû) expresses hindsight regret."),
                        AssessmentQuestion("b2_u1_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the hypothetical reflection:", "Sans ton soutien, je n'aurais jamais réussi.", listOf("Without your support, I would never have succeeded.", "With your help, I will succeed.", "I didn't need support.", "I couldn't attend yesterday."), 0, "Sans + noun replaces a si-clause before conditionnel passé."),
                        AssessmentQuestion("b2_u1_l1_q4", QuestionKind.FILL_BLANK, "Complete: « Nous ___ venus si nous avions reçu l'invitation. »", null, listOf("serions", "aurions", "sommes", "étions"), 0, "Venir takes être in compound tenses → nous serions venus."),
                        AssessmentQuestion("b2_u1_l1_q5", QuestionKind.FILL_BLANK, "Choose the mood after 'au cas où': « Au cas où le dossier ___ incomplet, appelez-moi. »", null, listOf("serait", "est", "soit", "était"), 0, "Au cas où requires the conditional (serait)."),
                        AssessmentQuestion("b2_u1_l1_q6", QuestionKind.MULTIPLE_CHOICE, "Mixed conditional (past cause → present result): « Si j'avais accepté ce poste, je ___ à Lyon aujourd'hui. »", null, listOf("vivrais", "aurais vécu", "vivrai", "vais vivre"), 0, "Past unreal condition affecting today takes present conditional (vivrais)."),
                        AssessmentQuestion("b2_u1_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the manager's hindsight:", "Il aurait fallu réserver la salle deux semaines à l'avance.", listOf("We should have booked the room two weeks in advance.", "We booked the room too early.", "The room is free today.", "We must cancel the booking."), 0, "Il aurait fallu + infinitive = one should have."),
                        AssessmentQuestion("b2_u1_l1_q8", QuestionKind.FILL_BLANK, "Agreement check: « Si Marie était venue, je l'aurais ___. » (voir)", null, listOf("vue", "vu", "vus", "vues"), 0, "Preceding COD l' refers to Marie (feminine singular) → vue.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u1_l2",
                    unitId = "b2_u1",
                    cefr = CefrLevel.B2,
                    orderInUnit = 2,
                    title = "Nuance & Subjunctive Clauses",
                    subtitle = "Pourvu que, à moins que, afin de, sans que",
                    xpReward = 70,
                    plumeReward = 26,
                    studyCards = listOf(
                        StudyCard("À moins qu'il ne pleuve, la conférence aura lieu dehors.", "Unless it rains, the conference will take place outside.", "/a mwɛ̃ kil nə pløv/", "À moins que takes the subjunctive (and optional formal 'ne explétif')."),
                        StudyCard("Afin de réduire les coûts, l'entreprise innove.", "In order to reduce costs, the company innovates.", "/a.fɛ̃ də/", "Same subject → afin de + infinitive; different subject → afin que + subjunctive."),
                        StudyCard("Il va sans dire que cette réforme suscite le débat.", "It goes without saying that this reform sparks debate.", "/il va sɑ̃ diʁ/", "High-value B2/C1 opening phrase for TEF Section B essays."),
                        StudyCard("Bien que + subjonctif ≠ Malgré + nom", "Although (clause) vs Despite (noun)", "/bjɛ̃ kə/ • /mal.ɡʁe/", "Never write 'malgré que' in TEF/TCF exams—use bien que or quoique!"),
                        StudyCard("Pourvu qu'ils obtiennent leur visa à temps !", "Let's hope / provided that they get their visa in time!", "/puʁ.vy kil.z‿ɔp.tjɛn/", "Pourvu que + subjunctive expresses a strong wish or essential condition."),
                        StudyCard("Elle est partie sans que personne ne le remarque.", "She left without anyone noticing.", "/sɑ̃ kə pɛʁ.sɔn nə lə ʁə.maʁk/", "Notice sans que + subjunctive—do NOT add 'pas' with personne!"),
                        StudyCard("À condition que vous fournissiez une preuve d'achat.", "On condition that you provide proof of purchase.", "/a kɔ̃.di.sjɔ̃ kə/", "À condition que + subjunctive (or à condition de + same-subject infinitive)."),
                        StudyCard("Force est de constater que la demande augmente.", "One must acknowledge that demand is rising.", "/fɔʁs ɛ də kɔ̃s.ta.te/", "Authoritative B2/C1 transition phrase.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u1_l2_q1", QuestionKind.FILL_BLANK, "Same subject in both clauses: « Elle étudie ___ obtenir le B2. »", null, listOf("afin d'", "afin qu'", "pour que", "à moins qu'"), 0, "When subject is the same (elle/elle), use afin de + infinitive."),
                        AssessmentQuestion("b2_u1_l2_q2", QuestionKind.MULTIPLE_CHOICE, "What does « à moins que » mean?", null, listOf("Unless", "Provided that", "Even though", "Because"), 0, "À moins que = unless (+ subjunctive)."),
                        AssessmentQuestion("b2_u1_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the formal statement:", "Pourvu que la météo reste favorable tout le week-end !", listOf("Provided that / Let's hope the weather stays favorable all weekend!", "Because the weather ruined the weekend.", "Unless it snows next week.", "In order to check the forecast."), 0, "Pourvu que = provided that / let's hope."),
                        AssessmentQuestion("b2_u1_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Which phrase raises your essay register to B2?", null, listOf("Force est de constater que...", "C'est super cool que...", "Alors voilà...", "Ben je crois..."), 0, "Force est de constater que ('One must acknowledge that') is classic formal French."),
                        AssessmentQuestion("b2_u1_l2_q5", QuestionKind.FILL_BLANK, "Negation inside subjunctive clause: « Il agit ___ personne ___ le sache. »", null, listOf("sans que / ne", "sans qu' / ne pas", "malgré que / ne", "avant que / pas"), 0, "Sans que + personne already carries negation; only optional formal ne appears."),
                        AssessmentQuestion("b2_u1_l2_q6", QuestionKind.MULTIPLE_CHOICE, "Identify the error-free B2 sentence:", null, listOf("À condition que tu sois ponctuel, nous partirons à 8h.", "À condition que tu es ponctuel, nous partirons à 8h.", "Malgré que tu sois ponctuel, nous partons.", "Afin que réussir, il travaille dur."), 0, "À condition que requires the subjunctive (que tu sois)."),
                        AssessmentQuestion("b2_u1_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen for the nuance:", "Il va sans dire que cette mesure nécessitera un accompagnement financier.", listOf("It goes without saying that this measure will require financial support.", "Nothing was said about funding.", "Funding has been cancelled.", "The measure is entirely free."), 0, "Il va sans dire que = it goes without saying that."),
                        AssessmentQuestion("b2_u1_l2_q8", QuestionKind.FILL_BLANK, "Noun vs Clause: « ___ la grève, le colloque a été maintenu. »", null, listOf("Malgré", "Bien que", "Quoique", "Pourvu que"), 0, "La grève is a noun → usegré/malgré, never bien que.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u1_l3",
                    unitId = "b2_u1",
                    cefr = CefrLevel.B2,
                    orderInUnit = 3,
                    title = "Double Pronouns & Passive Voice",
                    subtitle = "Je le lui donne, donne-le-moi & être + participe",
                    xpReward = 70,
                    plumeReward = 26,
                    studyCards = listOf(
                        StudyCard("Ce dossier ? Je le lui ai transmis hier.", "This file? I forwarded it to him/her yesterday.", "/ʒə lə lɥi ɛ tʁɑ̃s.mi/", "Order before verb: me/te/nous/vous → le/la/les → lui/leur → y → en."),
                        StudyCard("Le contrat a été signé par les deux parties.", "The contract was signed by both parties.", "/a e.te si.ɲe/", "Passive voice = conjugated être + past participle (agrees with subject!)."),
                        StudyCard("On a souvent recours au télétravail.", "Remote work is often used.", "/ɔ̃.n‿a ʁə.kuʁ/", "French often prefers active 'on' or pronominal 'se vendre / se faire' over heavy passives."),
                        StudyCard("Ces documents ? Donne-les-moi tout de suite !", "These documents? Give them to me right now!", "/dɔn le mwa/", "Affirmative imperative reverses order: Verb - COD - moi/toi/lui - y/en!"),
                        StudyCard("Ne m'en parle plus, s'il te plaît.", "Don't talk to me about it anymore, please.", "/nə mɑ̃ paʁl ply/", "Negative imperative snaps pronouns back BEFORE the verb: Ne me/m'en parle pas!"),
                        StudyCard("La lettre qu'elle m'a envoyée est claire.", "The letter she sent me is clear.", "/kɛl ma ɑ̃.vwa.je/", "With preceding double pronouns (me la / la lui), past participle agrees ONLY with COD!"),
                        StudyCard("Les photos ? Elle nous en a montré quelques-unes.", "The photos? She showed us a few of them.", "/nu.z‿ɑ̃.n‿a mɔ̃.tʁe/", "Important exception: 'en' does NOT trigger past participle agreement → montré."),
                        StudyCard("Ce quartier s'est transformé en dix ans.", "This neighborhood transformed over ten years.", "/sɛ tʁɑ̃s.fɔʁ.me/", "Pronominal passive expresses change naturally without naming an agent.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u1_l3_q1", QuestionKind.FILL_BLANK, "Replace 'la clé' + 'à Paul': « Je ___ ai rendue. »", null, listOf("la lui", "lui la", "le lui", "la y"), 0, "Direct object (la) comes BEFORE 3rd-person indirect object (lui) → la lui."),
                        AssessmentQuestion("b2_u1_l3_q2", QuestionKind.FILL_BLANK, "Passive agreement: « Ces lois ont été ___ en mars. » (adopter)", null, listOf("adoptées", "adopté", "adoptés", "adopter"), 0, "Lois is feminine plural → adoptées."),
                        AssessmentQuestion("b2_u1_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the double pronoun:", "Il m'en a promis deux pour demain.", listOf("He promised me two of them for tomorrow.", "He gave them to him yesterday.", "He sent us there.", "He refused to share them."), 0, "m' (to me) comes before en (of them)."),
                        AssessmentQuestion("b2_u1_l3_q4", QuestionKind.MULTIPLE_CHOICE, "Which is natural French for 'French is spoken here'?", null, listOf("Ici, on parle français / Le français se parle ici.", "Le français est parlé par ici personne.", "On est parlé français.", "Le français parle ici."), 0, "Active 'on' or pronominal passive 'se parler' is idiomatic."),
                        AssessmentQuestion("b2_u1_l3_q5", QuestionKind.MULTIPLE_CHOICE, "Correct affirmative imperative with 2 pronouns ('la réponse à moi'):", null, listOf("Donne-la-moi !", "Donne-moi-la !", "Me la donne !", "Donne-le-moi !"), 0, "Affirmative imperative puts COD before moi/toi: Donne-la-moi."),
                        AssessmentQuestion("b2_u1_l3_q6", QuestionKind.FILL_BLANK, "Negative imperative: « Cette info, ne ___ répétez à personne ! » (le + leur)", null, listOf("la leur", "leur la", "la-leur", "en leur"), 0, "Negative imperative keeps normal order before verb: ne la leur répétez pas."),
                        AssessmentQuestion("b2_u1_l3_q7", QuestionKind.FILL_BLANK, "Agreement trap with 'en': « Des pommes ? Je leur ___ ai ___ trois. » (donner)", null, listOf("en / donné", "en / données", "les / donné", "y / donné"), 0, "No feminine/plural agreement with pronoun 'en' → donné."),
                        AssessmentQuestion("b2_u1_l3_q8", QuestionKind.LISTENING_CHOICE, "Listen to the office request:", "Tu as relu mon rapport ? Envoie-le-moi avant midi, s'il te plaît.", listOf("Have you proofread my report? Send it to me before noon.", "Give the report to him tomorrow.", "Don't send it to anyone.", "Read her email carefully."), 0, "Envoie-le-moi = send it to me.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u1_l4",
                    unitId = "b2_u1",
                    cefr = CefrLevel.B2,
                    orderInUnit = 4,
                    title = "Register Shifts: Soutenu to Familier",
                    subtitle = "Mastering formal exams vs authentic conversation",
                    xpReward = 72,
                    plumeReward = 26,
                    studyCards = listOf(
                        StudyCard("Un ouvrage (soutenu) • Un livre (courant) • Un bouquin (familier)", "Work / Book / Casual read", "/u.vʁaʒ/ • /bu.kɛ̃/", "B2 tests expect you to adapt vocabulary cleanly to context."),
                        StudyCard("S'ennuyer (courant) • Se morfondre (soutenu) • S'embêter (familier)", "To be bored / mope / get annoyed", "/sɑ̃.nɥi.je/", "Recognize familier expressions in CO audio while writing courant/soutenu in EE!"),
                        StudyCard("Bénéficier d'une rémunération (soutenu) vs Gagner sa vie (courant)", "Receive remuneration vs Earn a living", "/ʁe.my.ne.ʁa.sjɔ̃/", "Use rémunération / salaire in TEF Section B professional letters."),
                        StudyCard("J'ai eu un coup de fil imprévu. (courant/familier)", "I got an unexpected phone call.", "/ku də fil/", "Coup de fil = phone call; passer un appel = neutral; s'entretenir = formal."),
                        StudyCard("Ne t'en fais pas, on va se débrouiller ! (familier/courant)", "Don't worry, we'll manage/figure it out!", "/sə de.bʁu.je/", "Very common in TEF Speaking Section B friend roleplay!"),
                        StudyCard("Je vous saurais gré de bien vouloir m'indiquer... (soutenu)", "I would be grateful if you would kindly inform me...", "/ʒə vu so.ʁɛ ɡʁe/", "Gold-standard formal letter request formula (never mix with 'tu'!)."),
                        StudyCard("Ce quartier craint un peu le soir. (familier)", "This area is a bit sketchy at night.", "/kʁɛ̃/", "Listening recognition: 'ça craint' = that's bad/sketchy."),
                        StudyCard("À quel propos me contactez-vous ? (soutenu)", "Regarding what matter are you contacting me?", "/a kɛl pʁɔ.po/", "Formal alternative to 'Tu m'appelles pour quoi ?'")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u1_l4_q1", QuestionKind.MULTIPLE_CHOICE, "Match the formal (soutenu) synonym for 'un emploi / du travail':", null, listOf("une fonction / une activité professionnelle", "un boulot", "un truc", "un machin"), 0, "Un boulot is familier; une fonction/activité professionnelle fits formal essays."),
                        AssessmentQuestion("b2_u1_l4_q2", QuestionKind.MULTIPLE_CHOICE, "In a formal complaint letter to a director (TEF EE Section B), pick the right opening:", null, listOf("Je vous saurais gré de bien vouloir examiner ma requête.", "Salut, j'espère que ça roule !", "Faut absolument régler ce bazar.", "Écoutez, c'est n'importe quoi."), 0, "Je vous saurais gré de... marks crisp formal mastery."),
                        AssessmentQuestion("b2_u1_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the casual dialogue:", "Ne t'en fais pas, on va bien finir par trouver un créneau !", listOf("Don't worry, we'll manage to find a time slot!", "I'm furious we missed the slot.", "Please file a formal grievance.", "Let's cancel the project completely."), 0, "Ne t'en fais pas = don't worry; un créneau = time slot."),
                        AssessmentQuestion("b2_u1_l4_q4", QuestionKind.FILL_BLANK, "Upgrade to formal register: « Veuillez m'excuser ___ ce contretemps. » (for this mishap)", null, listOf("pour", "à", "chez", "avec"), 0, "Un contretemps = an unexpected snag/delay (formal alternative to un pépin)."),
                        AssessmentQuestion("b2_u1_l4_q5", QuestionKind.MULTIPLE_CHOICE, "What does « un bouquin » mean when heard in TCF Listening?", null, listOf("A book (informal)", "A bouquet", "A bakery", "A complaint"), 0, "Un bouquin = casual word for un livre."),
                        AssessmentQuestion("b2_u1_l4_q6", QuestionKind.MULTIPLE_CHOICE, "Which expression is inappropriate in an academic essay?", null, listOf("Franchement, c'est trop bien.", "Force est de constater que...", "En outre...", "Il convient de souligner que..."), 0, "Avoid 'franchement' and 'trop bien' in formal writing."),
                        AssessmentQuestion("b2_u1_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the colleague's remark:", "J'ai passé un coup de fil au fournisseur, mais il était injoignable.", listOf("I called the supplier, but he was unreachable.", "I sent a courier package.", "The supplier arrived early.", "The wire transfer succeeded."), 0, "Passer un coup de fil = give a call; injoignable = unreachable."),
                        AssessmentQuestion("b2_u1_l4_q8", QuestionKind.FILL_BLANK, "Formal equivalent of 'parler avec quelqu'un': « J'ai eu l'honneur de ___ avec la ministre. »", null, listOf("m'entretenir", "papoter", "blablater", "causer"), 0, "S'entretenir avec = have a formal conversation/interview with.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u1_l5",
                    unitId = "b2_u1",
                    cefr = CefrLevel.B2,
                    orderInUnit = 5,
                    title = "Futur Antérieur & Anteriority",
                    subtitle = "Quand j'aurai fini..., il aura sans doute oublié",
                    xpReward = 72,
                    plumeReward = 26,
                    studyCards = listOf(
                        StudyCard("Dès que tu auras signé, nous lancerons le projet.", "As soon as you have signed, we will launch the project.", "/dɛ kə ty o.ʁa si.ɲe/", "Futur antérieur = future of avoir/être + past participle. Signals an action completed BEFORE another future action!"),
                        StudyCard("Quand elle sera arrivée à Montréal, elle nous appellera.", "When she arrives in Montreal, she will call us.", "/kɑ̃.t‿ɛl sə.ʁa a.ʁi.ve/", "Remember: French uses future/futur antérieur after quand, lorsque, dès que, aussitôt que!"),
                        StudyCard("Il aura probablement oublié notre rendez-vous.", "He must have / has probably forgotten our meeting.", "/il o.ʁa pʁɔ.ba.blə.mɑ̃/", "Modal use: futur antérieur expresses probable explanation in the past!"),
                        StudyCard("D'ici demain soir, j'aurai rédigé tout le bilan.", "By tomorrow evening, I will have drafted the whole report.", "/di.si də.mɛ̃ swaʁ/", "D'ici + future time marker pairs naturally with futur antérieur."),
                        StudyCard("Aussitôt que les invités seront partis, nous rangerons.", "As soon as the guests leave, we will tidy up.", "/o.si.to kə/", "Check auxiliary + agreement: les invités (être) → seront partis."),
                        StudyCard("Une fois que tu te seras reposé, tout ira mieux.", "Once you have rested, everything will be better.", "/yn fwa kə/", "Reflexive futur antérieur uses être: je me serai, tu te seras."),
                        StudyCard("Ne t'inquiète pas, elle aura pris un autre train.", "Don't worry, she must have taken another train.", "/ɛl o.ʁa pʁi/", "Supposition about a past event: 'aura pris' = probably took."),
                        StudyCard("Tant que nous n'aurons pas reçu de réponse, attendons.", "As long as we haven't received a reply, let's wait.", "/tɑ̃ kə nu no.ʁɔ̃ pa/", "Tant que + future/futur antérieur when projecting ahead.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u1_l5_q1", QuestionKind.FILL_BLANK, "Complete: « Dès que vous ___ le rapport, envoyez-le au directeur. » (finir)", null, listOf("aurez fini", "avez fini", "finissez", "auriez fini"), 0, "Dès que + futur antérieur precedes a future imperative/action."),
                        AssessmentQuestion("b2_u1_l5_q2", QuestionKind.FILL_BLANK, "Reflexive + être: « Quand elle ___ préparée, nous partirons. » (se préparer)", null, listOf("se sera", "s'aura", "est", "sera s'"), 0, "Se préparer takes être → elle se sera préparée."),
                        AssessmentQuestion("b2_u1_l5_q3", QuestionKind.MULTIPLE_CHOICE, "What does « Il aura manqué son bus » express in context?", null, listOf("A probable hypothesis about why he's late ('He must have missed his bus')", "A promise for next week", "An ongoing habit", "A past regret"), 0, "Futur antérieur can express probability about a past event."),
                        AssessmentQuestion("b2_u1_l5_q4", QuestionKind.LISTENING_CHOICE, "Listen to the deadline promise:", "D'ici vendredi midi, l'équipe aura terminé l'audit complet.", listOf("By Friday noon, the team will have completed the full audit.", "The audit started last Friday.", "Nobody finished the audit.", "Friday's meeting was cancelled."), 0, "D'ici vendredi midi + aura terminé."),
                        AssessmentQuestion("b2_u1_l5_q5", QuestionKind.FILL_BLANK, "Match the agreement: « Aussitôt que nos collègues ___ arrivées, la séance commencera. »", null, listOf("seront", "auront", "sont", "étaient"), 0, "Arriver uses être → elles seront arrivées."),
                        AssessmentQuestion("b2_u1_l5_q6", QuestionKind.MULTIPLE_CHOICE, "Which time conjunction does NOT take future/futur antérieur, requiring subjunctive instead?", null, listOf("Avant que", "Dès que", "Lorsque", "Aussitôt que"), 0, "Avant que takes subjunctive; dès que/lorsque/aussitôt que take indicative/future."),
                        AssessmentQuestion("b2_u1_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to the instruction:", "Une fois que vous aurez validé le paiement, vous recevrez un reçu par courriel.", listOf("Once you confirm payment, you will receive an email receipt.", "Payment must be made in cash.", "Receipts take two weeks by mail.", "You cannot validate payment online."), 0, "Une fois que + aurez validé → futur antérieur."),
                        AssessmentQuestion("b2_u1_l5_q8", QuestionKind.FILL_BLANK, "Irregular stem: « Quand il ___ la vérité, il comprendra. » (savoir)", null, listOf("aura su", "aura savé", "sera su", "saurait"), 0, "Savoir past participle is su → aura su.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b2_u1_rev_1", QuestionKind.FILL_BLANK, "Complete: « Si vous ___ attentivement, vous ___ évité cette erreur. »", null, listOf("aviez lu / auriez", "lisez / aurez", "avez lu / auriez", "lisiez / aviez"), 0, "Past unreal condition: Si + plus-que-parfait → conditionnel passé."),
                AssessmentQuestion("b2_u1_rev_2", QuestionKind.MULTIPLE_CHOICE, "Different subjects: « J'explique clairement ___ chacun comprenne. »", null, listOf("pour que", "pour", "afin de", "de sorte à"), 0, "Different subjects (je / chacun) → pour que + subjunctive."),
                AssessmentQuestion("b2_u1_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the commentary:", "Quoi qu'on en dise, la transition numérique transforme nos métiers.", listOf("Whatever people say, the digital transition is transforming our jobs.", "Because nobody noticed, nothing changed.", "If people agree, we will pause.", "I should have studied digital design."), 0, "Quoi qu'on en dise = whatever people may say about it."),
                AssessmentQuestion("b2_u1_rev_4", QuestionKind.FILL_BLANK, "Double pronoun: « Des conseils ? Mon mentor ___ a donnés beaucoup. » (to me)", null, listOf("m'en", "en me", "me les", "lui en"), 0, "me + en contracts to m'en."),
                AssessmentQuestion("b2_u1_rev_5", QuestionKind.FILL_BLANK, "Complete: « Il ___ fallu prévenir les participants plus tôt. »", null, listOf("aurait", "serait", "avait", "aura"), 0, "Falloir takes avoir → il aurait fallu."),
                AssessmentQuestion("b2_u1_rev_6", QuestionKind.MULTIPLE_CHOICE, "Imperative with 2 pronouns: 'Give them (les clés) to me!'", null, listOf("Donne-les-moi !", "Donne-moi-les !", "Les me donne !", "Donne-leur-moi !"), 0, "Affirmative imperative places les before moi."),
                AssessmentQuestion("b2_u1_rev_7", QuestionKind.FILL_BLANK, "Futur antérieur: « Dès que je ___ rentré chez moi, je t'appellerai. »", null, listOf("serai", "aurai", "suis", "sois"), 0, "Rentrer takes être → je serai rentré."),
                AssessmentQuestion("b2_u1_rev_8", QuestionKind.MULTIPLE_CHOICE, "Best formal (soutenu) synonym for 'un problème / un imprévu':", null, listOf("un contretemps / un désagrément", "un truc", "une galère", "un bazar"), 0, "Contretemps/désagrément fits B2 official correspondence.")
            )
        ),
        CurriculumUnit(
            id = "b2_u2",
            cefr = CefrLevel.B2,
            orderInLevel = 2,
            title = "Unit 16 • Media, Society & Fait Divers (NCLC 7–8)",
            description = "Analyze editorials, tone, irony, fait divers craft, ecology, urbanism, AI & science.",
            trophyTitle = "Le Monde Analyst Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "b2_u2_l1",
                    unitId = "b2_u2",
                    cefr = CefrLevel.B2,
                    orderInUnit = 1,
                    title = "Economy, Cities & Work Lexicon",
                    subtitle = "Transition écologique, pouvoir d'achat, essor",
                    xpReward = 75,
                    plumeReward = 26,
                    studyCards = listOf(
                        StudyCard("Le covoiturage réduit l'empreinte carbone.", "Carpooling reduces the carbon footprint.", "/lɑ̃.pʁɛ̃t kaʁ.bɔn/", "Core TEF/TCF B2 lexical field: empreinte carbone, mobilité douce."),
                        StudyCard("L'essor du télétravail bouleverse l'immobilier.", "The rise of remote work is shaking up real estate.", "/lɛ.sɔʁ/", "Essor = boom/rapid growth; bouleverser = to disrupt profoundly."),
                        StudyCard("Il faut concilier vie professionnelle et vie privée.", "We must reconcile work and private life.", "/kɔ̃.si.lje/", "Concilier = to balance/reconcile competing priorities."),
                        StudyCard("La flambée des loyers fragilise le pouvoir d'achat.", "Soaring rents weaken purchasing power.", "/pu.vwaʁ da.ʃa/", "Pouvoir d'achat = purchasing power; flambée = sudden price surge."),
                        StudyCard("Une pénurie de main-d'œuvre qualifiée touche le secteur.", "A shortage of skilled labor affects the sector.", "/pe.ny.ʁi/", "Pénurie de = acute shortage of."),
                        StudyCard("Les collectivités cherchent à désengorger le centre-ville.", "Municipalities seek to ease downtown congestion.", "/de.zɑ̃.ɡɔʁ.ʒe/", "Désengorger = relieve congestion (traffic, services)."),
                        StudyCard("La précarité de l'emploi inquiète les jeunes diplômés.", "Job insecurity worries recent graduates.", "/pʁe.ka.ʁi.te/", "Précarité = precariousness/instability."),
                        StudyCard("Les subventions encouragent la reconversion professionnelle.", "Subsidies encourage career retraining.", "/ʁə.kɔ̃.vɛʁ.sjɔ̃/", "Reconversion professionnelle = career transition.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u2_l1_q1", QuestionKind.MULTIPLE_CHOICE, "In press articles, what does « l'essor » mean?", null, listOf("Rapid growth / boom", "Decline", "Regulation", "Lawsuit"), 0, "L'essor de = the rise/boom of."),
                        AssessmentQuestion("b2_u2_l1_q2", QuestionKind.FILL_BLANK, "Complete: « Les pistes cyclables favorisent la ___ douce. »", null, listOf("mobilité", "facture", "pénurie", "grève"), 0, "Mobilité douce = walking, cycling, low-carbon transit."),
                        AssessmentQuestion("b2_u2_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the news summary:", "Face à la flambée des loyers, de nombreuses familles s'éloignent du centre-ville.", listOf("Faced with soaring rents, many families are moving farther from downtown.", "Rents have dropped dramatically downtown.", "The city banned new apartments.", "Families prefer smaller downtown studios."), 0, "Flambée = sharp surge/spike."),
                        AssessmentQuestion("b2_u2_l1_q4", QuestionKind.MULTIPLE_CHOICE, "What is « une pénurie » in an economic article?", null, listOf("A shortage", "A surplus", "A tax cut", "A promotion"), 0, "Pénurie de = shortage of."),
                        AssessmentQuestion("b2_u2_l1_q5", QuestionKind.FILL_BLANK, "Complete: « L'inflation érode le ___ des ménages. »", null, listOf("pouvoir d'achat", "covoiturage", "télétravail", "centre-ville"), 0, "Pouvoir d'achat = purchasing power."),
                        AssessmentQuestion("b2_u2_l1_q6", QuestionKind.MULTIPLE_CHOICE, "What does « concilier » mean?", null, listOf("To balance / reconcile", "To cancel", "To monopolize", "To postpone"), 0, "Concilier X et Y = balance X and Y."),
                        AssessmentQuestion("b2_u2_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the labor report:", "Plusieurs hôpitaux peinent à recruter en raison d'une pénurie de personnel soignant.", listOf("Several hospitals struggle to hire due to a nursing/medical staff shortage.", "Hospitals have too many applicants.", "Hospital shifts were shortened.", "Salaries tripled overnight."), 0, "Peiner à + inf = struggle to; pénurie = shortage."),
                        AssessmentQuestion("b2_u2_l1_q8", QuestionKind.FILL_BLANK, "Complete: « Les bus gratuits visent à ___ les axes routiers. » (unclog)", null, listOf("désengorger", "aggraver", "fermer", "subir"), 0, "Désengorger = relieve congestion.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u2_l2",
                    unitId = "b2_u2",
                    cefr = CefrLevel.B2,
                    orderInUnit = 2,
                    title = "Editorial Tone & Implicit Meaning",
                    subtitle = "Sceptique, nuancé, critique, conditionnel journalistique",
                    xpReward = 75,
                    plumeReward = 26,
                    studyCards = listOf(
                        StudyCard("Ce projet ambitieux risque de rester lettre morte.", "This ambitious project risks remaining unimplemented.", "/lɛtʁ mɔʁt/", "Rester lettre morte = become a dead letter / never enforced."),
                        StudyCard("Force est d'admettre que les résultats sont mitigés.", "One must admit the results are mixed.", "/mi.ti.ʒe/", "Mitigé = mixed (neither clear success nor total failure). Common in TCF B2!"),
                        StudyCard("L'auteur adopte un ton réservé voire critique.", "The author adopts a cautious or even critical tone.", "/vwaʁ kʁi.tik/", "'Voire' means 'or even / indeed' (never confuse with voir = to see!)."),
                        StudyCard("Prétendre régler cela demain relève de l'utopie.", "Claiming to fix this tomorrow is wishful thinking.", "/ʁə.lɛv də ly.tɔ.pi/", "Relève de l'utopie = unrealistic idealism."),
                        StudyCard("On a préféré passer cette faiblesse sous silence.", "They chose to gloss over / omit this weakness.", "/pa.se su si.lɑ̃s/", "Passer sous silence = omit deliberately."),
                        StudyCard("Le bilan paraît séduisant sur le papier.", "The balance sheet looks attractive on paper.", "/syʁ lə pa.pje/", "Sur le papier signals skepticism about real-world execution."),
                        StudyCard("Selon un rapport, la mesure aurait coûté 10 millions.", "According to a report, the measure reportedly cost 10M.", "/o.ʁɛ ku.te/", "Conditionnel journalistique marks unverified claims."),
                        StudyCard("L'article dresse un tableau pour le moins nuancé.", "The article paints a picture that is nuanced to say the least.", "/puʁ lə mwɛ̃/", "Pour le moins = to say the least.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u2_l2_q1", QuestionKind.MULTIPLE_CHOICE, "If a reviewer calls a policy « mitigée », their assessment is:", null, listOf("Mixed (has both pros and weaknesses)", "Unanimously enthusiastic", "Completely hostile", "Indifferent"), 0, "Mitigé = mixed/lukewarm."),
                        AssessmentQuestion("b2_u2_l2_q2", QuestionKind.FILL_BLANK, "Choose the word meaning 'or even': « C'est difficile, ___ impossible. »", null, listOf("voire", "voir", "vraiment", "donc"), 0, "Voire = or even."),
                        AssessmentQuestion("b2_u2_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen for the speaker's attitude:", "Prétendre régler la crise en six mois relève de l'utopie.", listOf("Claiming to solve the crisis in six months is unrealistic / utopian.", "The crisis will end in six months.", "The plan was unanimously approved.", "More time isn't needed."), 0, "Relève de l'utopie = is wishful thinking (skeptical)."),
                        AssessmentQuestion("b2_u2_l2_q4", QuestionKind.MULTIPLE_CHOICE, "What does « passer sous silence » mean in a critique?", null, listOf("To omit / gloss over intentionally", "To speak quietly", "To applaud silently", "To publish immediately"), 0, "Passer sous silence = to leave unmentioned."),
                        AssessmentQuestion("b2_u2_l2_q5", QuestionKind.MULTIPLE_CHOICE, "What does « rester lettre morte » imply about a law?", null, listOf("It was never applied or enforced", "It went viral online", "It was written in ink", "It gained unanimous praise"), 0, "Rester lettre morte = remain unenforced on paper."),
                        AssessmentQuestion("b2_u2_l2_q6", QuestionKind.LISTENING_CHOICE, "Listen to the tone:", "Sur le papier, l'initiative semble prometteuse ; dans les faits, le financement manque.", listOf("Skeptical: sounds good on paper, but lacks real funding.", "Overjoyed that funding arrived.", "Neutral about all budgets.", "Confused about dates."), 0, "Sur le papier... dans les faits contrasts theory vs reality."),
                        AssessmentQuestion("b2_u2_l2_q7", QuestionKind.FILL_BLANK, "Complete: « La réforme est, ___ le moins, controversée. »", null, listOf("pour", "par", "avec", "sans"), 0, "Fixed idiom: pour le moins = to say the least."),
                        AssessmentQuestion("b2_u2_l2_q8", QuestionKind.MULTIPLE_CHOICE, "Which tone adjective describes an author warning sharply against risks?", null, listOf("Alarmiste / critique", "Élogieux", "Indifférent", "Comique"), 0, "Élogieux = praising; critique/alarmiste = critical/warning.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u2_l3",
                    unitId = "b2_u2",
                    cefr = CefrLevel.B2,
                    orderInUnit = 3,
                    title = "TEF Section A Fait Divers Craft",
                    subtitle = "Journalistic suspense, PC vs imparfait & direct quotes",
                    xpReward = 75,
                    plumeReward = 28,
                    studyCards = listOf(
                        StudyCard("Alors que tout semblait calme, un cri a retenti.", "While everything seemed calm, a shout rang out.", "/a.lɔʁ kə/", "Pair 'Alors que + imparfait' with sudden 'passé composé' for vivid TEF Section A!"),
                        StudyCard("Selon les témoins, le suspect portait un manteau sombre.", "According to witnesses, the suspect wore a dark coat.", "/sə.lɔ̃ le te.mwɛ̃/", "Journalistic hedging: Selon + source + conditionnel (aurait pris la fuite)."),
                        StudyCard("Plus de peur que de mal !", "More scared than hurt! (All's well)", "/ply də pœʁ kə də mal/", "Classic journalistic ending for an amusing or light fait divers."),
                        StudyCard("Contre toute attente, le chat avait retrouvé son chemin.", "Against all expectations, the cat had found its way back.", "/kɔ̃tʁ tut a.tɑ̃t/", "Use plus-que-parfait (avait retrouvé) for backstory twist!"),
                        StudyCard("« Je n'en croyais pas mes yeux », a confié la commerçante.", "'I couldn't believe my eyes,' the shopkeeper confided.", "/a kɔ̃.fje/", "Inserting 1 realistic witness quote elevates TEF Section A liveliness."),
                        StudyCard("Les sapeurs-pompiers sont intervenus en moins de dix minutes.", "Firefighters intervened in under ten minutes.", "/sɔ̃.t‿ɛ̃.tɛʁ.və.ny/", "Useful press vocabulary: les secours, les pompiers, les passants, le témoin."),
                        StudyCard("Une enquête a été ouverte afin d'élucider les faits.", "An investigation was opened to clarify the facts.", "/e.ly.si.de/", "Clean passive verb ending for mystery/theft articles."),
                        StudyCard("Cet incident insolite restera gravé dans les mémoires.", "This unusual incident will stay etched in memory.", "/ɛ̃.sɔ.lit/", "Insolite = unusual/quirky (very common TEF Section A theme!).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u2_l3_q1", QuestionKind.MULTIPLE_CHOICE, "Why do French journalists write « Le voleur aurait agi seul » (conditional past)?", null, listOf("To report an unconfirmed allegation ('reportedly acted')", "To express regret", "To describe a habit", "To give polite advice"), 0, "Conditionnel journalistique signals unverified press information."),
                        AssessmentQuestion("b2_u2_l3_q2", QuestionKind.FILL_BLANK, "Combine scene + twist: « Les passants ___ quand la statue ___. »", null, listOf("discutaient / est tombée", "ont discuté / tombait", "discutent / est tombé", "discutaient / tombait"), 0, "Ongoing scene (imparfait) interrupted by event (passé composé)."),
                        AssessmentQuestion("b2_u2_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the fait divers headline:", "Un perroquet égaré a retrouvé son maître grâce aux réseaux sociaux.", listOf("A lost parrot reunited with its owner thanks to social media.", "A parrot learned to use a smartphone.", "Social media banned pet photos.", "A zoo adopted an exotic bird."), 0, "Égaré = lost/strayed; retrouver = reunite."),
                        AssessmentQuestion("b2_u2_l3_q4", QuestionKind.MULTIPLE_CHOICE, "In TEF EE Section A, your main job is to:", null, listOf("Continue the unfinished news article plausibly in 80+ words", "Write a formal letter to the mayor", "Summarize two graphs", "List 10 vocabulary words"), 0, "TEF Section A is narrative continuation of a fait divers."),
                        AssessmentQuestion("b2_u2_l3_q5", QuestionKind.FILL_BLANK, "Surprise twist opener: « ___ toute attente, la valise contenait un tableau ancien ! »", null, listOf("Contre", "Malgré", "Selon", "Pour"), 0, "Contre toute attente = against all expectations."),
                        AssessmentQuestion("b2_u2_l3_q6", QuestionKind.MULTIPLE_CHOICE, "What does « un fait insolite » mean?", null, listOf("An unusual/quirky event", "A tragic disaster", "An economic law", "A weather forecast"), 0, "Insolite = unexpected, whimsical, unusual."),
                        AssessmentQuestion("b2_u2_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the witness quote:", "J'ai d'abord cru à une blague avant d'appeler les secours.", listOf("At first I thought it was a joke before calling emergency services.", "I laughed and walked away.", "Emergency services called me.", "It was a planned concert."), 0, "Croire à une blague = think it's a joke; les secours = emergency responders."),
                        AssessmentQuestion("b2_u2_l3_q8", QuestionKind.FILL_BLANK, "Complete the closing: « Aucun blessé n'est à déplorer : ___ ! »", null, listOf("plus de peur que de mal", "coup de foudre", "lettre morte", "à vrai dire"), 0, "Plus de peur que de mal fits zero-injury relief endings.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u2_l4",
                    unitId = "b2_u2",
                    cefr = CefrLevel.B2,
                    orderInUnit = 4,
                    title = "Urbanism, Ecology & Energy",
                    subtitle = "Végétalisation, ZFE, énergies renouvelables, sobriété",
                    xpReward = 75,
                    plumeReward = 28,
                    studyCards = listOf(
                        StudyCard("La végétalisation des rues combat les îlots de chaleur.", "Greening streets combats urban heat islands.", "/i.lo də ʃa.lœʁ/", "Îlots de chaleur = urban heat islands (huge topic in recent TCF/TEF prompts!)."),
                        StudyCard("Le tri sélectif et le recyclage doivent devenir systématiques.", "Sorting and recycling must become systematic.", "/tʁi se.lɛk.tif/", "Le tri sélectif = waste sorting."),
                        StudyCard("La sobriété énergétique complète les énergies renouvelables.", "Energy sufficiency complements renewable energy.", "/sɔ.bʁi.e.te/", "Sobriété = reducing unnecessary consumption, not just switching sources."),
                        StudyCard("L'étalement urbain empiète sur les terres agricoles.", "Urban sprawl encroaches on farmland.", "/e.tal.mɑ̃ yʁ.bɛ̃/", "Étalement urbain = urban sprawl; empiéter sur = encroach upon."),
                        StudyCard("La biodiversité marine souffre de la pollution plastique.", "Marine biodiversity suffers from plastic pollution.", "/bjɔ.di.vɛʁ.si.te/", "Use souffrir de / subir les conséquences de."),
                        StudyCard("La réhabilitation thermique des passoires réduit les factures.", "Thermal retrofitting of poorly insulated homes cuts bills.", "/pas.waʁ tɛʁ.mik/", "Passoire thermique = energy-leaking building."),
                        StudyCard("Les zones piétonnes dynamisent le commerce de proximité.", "Pedestrian zones boost local neighborhood shops.", "/kɔ.mɛʁs də pʁɔk.si.mi.te/", "Commerce de proximité = local neighborhood businesses."),
                        StudyCard("Le réchauffement climatique impose des mesures contraignantes.", "Global warming demands binding measures.", "/kɔ̃.tʁɛ.ɲɑ̃t/", "Mesures incitatives (incentives) vs mesures contraignantes (binding rules).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u2_l4_q1", QuestionKind.MULTIPLE_CHOICE, "What is « un îlot de chaleur »?", null, listOf("An urban heat island", "A tropical vacation island", "A solar power plant", "A ski resort"), 0, "Cities trapping heat in asphalt/concrete form îlots de chaleur."),
                        AssessmentQuestion("b2_u2_l4_q2", QuestionKind.FILL_BLANK, "Complete: « La lutte contre l'___ urbain protège les forêts voisines. » (sprawl)", null, listOf("étalement", "essor", "accord", "horaire"), 0, "L'étalement urbain = urban sprawl."),
                        AssessmentQuestion("b2_u2_l4_q3", QuestionKind.MULTIPLE_CHOICE, "Contrast « incitatif » vs « contraignant »:", null, listOf("Incitatif encourages voluntarily; contraignant enforces mandatory rules", "Both mean strictly illegal", "Both mean free of charge", "Contraignant applies only to cars"), 0, "Essential policy distinction for B2 essays!"),
                        AssessmentQuestion("b2_u2_l4_q4", QuestionKind.LISTENING_CHOICE, "Listen to the city council briefing:", "La piétonnisation du centre historique a fait baisser le bruit de quarante pour cent.", listOf("Pedestrianizing the historic center cut noise by 40 percent.", "Noise rose 40% after banning bikes.", "Historic monuments closed for winter.", "Cars returned to main square."), 0, "Piétonnisation = turning streets pedestrian-only."),
                        AssessmentQuestion("b2_u2_l4_q5", QuestionKind.FILL_BLANK, "Complete: « Ces aides visent à rénover les ___ thermiques. »", null, listOf("passoires", "pénuries", "voies", "factures"), 0, "Passoires thermiques = poorly insulated buildings."),
                        AssessmentQuestion("b2_u2_l4_q6", QuestionKind.MULTIPLE_CHOICE, "Meaning of « commerce de proximité »:", null, listOf("Local neighborhood shops", "Online mega-warehouses", "International shipping", "Luxury boutiques only"), 0, "De proximité = local, within walking reach."),
                        AssessmentQuestion("b2_u2_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the ecology debate:", "Sans sobriété énergétique, le seul déploiement des panneaux solaires ne suffira pas.", listOf("Without reducing energy demand, solar panels alone won't suffice.", "Solar panels are ineffective.", "We should double energy consumption.", "Only wind power matters."), 0, "Sobriété énergétique = cutting overall energy waste."),
                        AssessmentQuestion("b2_u2_l4_q8", QuestionKind.FILL_BLANK, "Verb preposition: « L'urbanisation rapide ___ sur les zones humides. » (encroaches)", null, listOf("empiète", "bénéficie", "pallie", "concilie"), 0, "Empiéter sur = encroach upon.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u2_l5",
                    unitId = "b2_u2",
                    cefr = CefrLevel.B2,
                    orderInUnit = 5,
                    title = "Science, AI & Bioethics",
                    subtitle = "Algorithmes, données personnelles, progrès & dérives",
                    xpReward = 75,
                    plumeReward = 28,
                    studyCards = listOf(
                        StudyCard("L'intelligence artificielle soulève des enjeux éthiques majeurs.", "AI raises major ethical stakes.", "/ɑ̃.ʒø e.tik/", "Soulever un enjeu = raise an issue/stake."),
                        StudyCard("La protection des données personnelles est un droit fondamental.", "Personal data protection is a fundamental right.", "/dɔ.ne pɛʁ.sɔ.nɛl/", "Use vie privée (privacy), consentement, transparence."),
                        StudyCard("Il faut prévenir les dérives des algorithmes opaques.", "We must prevent abuses of opaque algorithms.", "/de.ʁiv/", "Une dérive = an undesirable drift/abuse."),
                        StudyCard("La télémédecine facilite l'accès aux soins en zone rurale.", "Telemedicine eases access to care in rural areas.", "/te.le.med.sin/", "Combats 'les déserts médicaux' (areas lacking doctors)."),
                        StudyCard("Le progrès scientifique doit rester encadré par la loi.", "Scientific progress must remain regulated by law.", "/ɑ̃.ka.dʁe/", "Encadrer = regulate/supervise strictly."),
                        StudyCard("L'automatisation menace-t-elle l'emploi ou libère-t-elle du temps ?", "Does automation threaten jobs or free up time?", "/mɔ.nas/", "Balanced rhetorical question ideal for intro paragraphs!"),
                        StudyCard("La désinformation se propage vite via les réseaux sociaux.", "Misinformation spreads rapidly via social networks.", "/de.zɛ̃.fɔʁ.ma.sjɔ̃/", "Also: vérification des faits (fact-checking), esprit critique."),
                        StudyCard("Une percée médicale offre un espoir sans précédent.", "A medical breakthrough offers unprecedented hope.", "/pɛʁ.se/", "Une percée = a breakthrough.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u2_l5_q1", QuestionKind.MULTIPLE_CHOICE, "What does « une dérive » mean in tech/ethics articles?", null, listOf("An abuse / dangerous excess", "A software update", "A fast download", "A scientific award"), 0, "Les dérives de l'IA = abuses/excesses of AI."),
                        AssessmentQuestion("b2_u2_l5_q2", QuestionKind.FILL_BLANK, "Complete: « La télémédecine lutte contre les ___ médicaux. »", null, listOf("déserts", "élans", "essors", "biais"), 0, "Déserts médicaux = regions with doctor shortages."),
                        AssessmentQuestion("b2_u2_l5_q3", QuestionKind.MULTIPLE_CHOICE, "Translate « soulever des enjeux »:", null, listOf("To raise key issues / stakes", "To solve all doubts", "To delete files", "To boost speed"), 0, "Enjeu = stake/issue."),
                        AssessmentQuestion("b2_u2_l5_q4", QuestionKind.LISTENING_CHOICE, "Listen to the bioethics radio clip:", "Les chercheurs saluent une percée décisive, tout en appelant à encadrer strictement son usage.", listOf("Researchers hail a decisive breakthrough while urging strict regulation.", "Researchers banned the study completely.", "No rules are needed anymore.", "The experiment failed."), 0, "Percée = breakthrough; encadrer = regulate."),
                        AssessmentQuestion("b2_u2_l5_q5", QuestionKind.FILL_BLANK, "Complete: « Les jeunes doivent cultiver leur ___ critique face aux fausses nouvelles. »", null, listOf("esprit", "ouvrage", "écran", "bruit"), 0, "L'esprit critique = critical thinking."),
                        AssessmentQuestion("b2_u2_l5_q6", QuestionKind.MULTIPLE_CHOICE, "What does « encadrer une technologie » mean?", null, listOf("To regulate / put legal guardrails around it", "To print a photo of it", "To sell it abroad", "To switch it off"), 0, "Encadrer = provide a legal framework/oversight."),
                        AssessmentQuestion("b2_u2_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to the privacy segment:", "Nombre d'utilisateurs acceptent les conditions sans même vérifier comment leurs données seront exploitées.", listOf("Many users accept terms without checking how their data will be used.", "Users read every legal page carefully.", "Companies deleted all user data.", "Privacy laws banned smartphones."), 0, "Exploiter des données = harvest/use data."),
                        AssessmentQuestion("b2_u2_l5_q8", QuestionKind.FILL_BLANK, "Complete: « Le ___ des faits permet de freiner la désinformation. » (fact-checking)", null, listOf("contrôle / vérification", "essor", "bouchon", "étalement"), 0, "La vérification des faits = fact-checking.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b2_u2_rev_1", QuestionKind.MULTIPLE_CHOICE, "Which phrase signals an unconfirmed rumor in French media?", null, listOf("Le projet aurait coûté deux millions.", "Le projet coûte deux millions.", "Le projet coûtera deux millions.", "Le projet coûtait deux millions."), 0, "Conditional past (aurait coûté) = 'reportedly cost'."),
                AssessmentQuestion("b2_u2_rev_2", QuestionKind.FILL_BLANK, "Complete: « Ce secteur connaît un ___ sans précédent. » (rapid boom)", null, listOf("essor", "retard", "pénurie", "silence"), 0, "Un essor = a boom/expansion."),
                AssessmentQuestion("b2_u2_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the editorial:", "Si la mesure paraît séduisante sur le papier, son application demeure incertaine.", listOf("While attractive on paper, its implementation remains uncertain.", "It has already succeeded nationwide.", "Nobody liked the proposal on paper.", "It takes effect tomorrow morning."), 0, "Séduisante sur le papier... demeure incertaine."),
                AssessmentQuestion("b2_u2_rev_4", QuestionKind.MULTIPLE_CHOICE, "Accurate meaning of « mitigé »:", null, listOf("Mixed / uneven", "Unanimous", "Catastrophic", "Unnecessary"), 0, "Mitigé = mixed."),
                AssessmentQuestion("b2_u2_rev_5", QuestionKind.FILL_BLANK, "Complete: « ___ les riverains, le bruit a diminué depuis juin. » (According to)", null, listOf("Selon", "Malgré", "Grâce", "Voire"), 0, "Selon + noun = according to."),
                AssessmentQuestion("b2_u2_rev_6", QuestionKind.MULTIPLE_CHOICE, "What does « un îlot de chaleur » refer to?", null, listOf("Overheated urban zones of concrete/asphalt", "A warm ocean current", "A heated swimming pool", "A solar battery"), 0, "Îlot de chaleur = urban heat island."),
                AssessmentQuestion("b2_u2_rev_7", QuestionKind.FILL_BLANK, "Complete: « Cette innovation risque d'entraîner des ___ sur la vie privée. » (abuses)", null, listOf("dérives", "percées", "reprises", "pénuries"), 0, "Dérives = abuses/excesses."),
                AssessmentQuestion("b2_u2_rev_8", QuestionKind.LISTENING_CHOICE, "Listen to the journalist:", "Contre toute attente, l'objet précieux a été restitué intact à son propriétaire.", listOf("Against all odds, the valuable item was returned intact to its owner.", "The item was lost forever.", "Nobody looked for the owner.", "The item broke during transit."), 0, "Restitué intact = returned undamaged.")
            )
        )
    )
}
