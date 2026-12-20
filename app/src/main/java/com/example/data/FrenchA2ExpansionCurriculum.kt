package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

/**
 * CEFR A2 Units 9–10 (a2_u3 & a2_u4): Questions, Housing/Rental Ads, Phone Etiquette,
 * COD/Stress Pronouns, Futur Simple, Everyday Admin/Bank/Post, Gastronomy, Ecology & Conditionnel de Politesse.
 */
object FrenchA2ExpansionCurriculum {

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "a2_u3",
            cefr = CefrLevel.A2,
            orderInLevel = 3,
            title = "Unit 9 • Housing, Phone Calls & Pronouns (NCLC 4)",
            description = "Navigate apartments & leases, master phone etiquette, use indirect questions & direct/stress pronouns (le/la/les, moi/lui/eux).",
            trophyTitle = "NCLC 4 Bridge Medal",
            lessons = listOf(
                CurriculumLesson(
                    id = "a2_u3_l1",
                    unitId = "a2_u3",
                    cefr = CefrLevel.A2,
                    orderInUnit = 1,
                    title = "Indirect & Formal Questions",
                    subtitle = "Savez-vous si..., Je me demande ce que/ce qui, Qui/Que/Quel",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Est-ce que le loyer inclut l'eau ? → Savez-vous si le loyer inclut l'eau ?", "Yes/No indirect questions always use SI (whether/if)!", "/sa.ve vu si/", "CRITICAL: Never invert verb+subject inside an indirect question!"),
                        StudyCard("Que cherchez-vous ? → Je voudrais savoir ce que vous cherchez.", "Indirect 'what' (object) = CE QUE; (subject) = CE QUI.", "/sə kə ... sə ki/", "Turn 'Qu'est-ce qui se passe ?' into 'Je demande ce qui se passe.'"),
                        StudyCard("Où visitez-vous ? → Dites-moi où vous visitez l'appartement.", "Où, quand, comment, pourquoi, combien stay identical in indirect questions!", "/dit mwa u/", "Notice how 'visitez-vous' snaps back to normal 'vous visitez' order."),
                        StudyCard("Quel jour est disponible ? Quelle surface fait le studio ?", "Quel agrees in gender/number even in indirect clauses.", "/kɛl syʁ.fas/", "La surface = square footage/floor area (e.g., 35 m²)."),
                        StudyCard("Avec qui signez-vous le bail ? Pour combien de mois ?", "Who are you signing the lease with? For how many months?", "/a.vɛk ki/", "Prepositions remain in front of 'qui' or 'quoi'."),
                        StudyCard("Lequel / Laquelle / Lesquels / Lesquelles préférez-vous ?", "Which one(s)? replaces quel + noun cleanly.", "/lə.kɛl la.kɛl/", "Tu aimes ces deux appartements ? Lequel préfères-tu ?"),
                        StudyCard("À quoi pensez-vous ? — Je me demande à quoi il sert.", "What are you thinking about? — I wonder what it's for.", "/a kwa/", "Preposition + quoi works for inanimate objects."),
                        StudyCard("Pourriez-vous me rappeler dès que possible ?", "Could you call me back as soon as possible?", "/dɛ kə pɔ.sibl/", "Essential TEF Section A phone-call opener.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u3_l1_q1", QuestionKind.FILL_BLANK, "Indirect yes/no question: « Je voudrais savoir ___ le chauffage est inclus. »", null, listOf("si", "que", "est-ce que", "qu'est-ce que"), 0, "Yes/No indirect questions always use si (never est-ce que!)."),
                        AssessmentQuestion("a2_u3_l1_q2", QuestionKind.FILL_BLANK, "Indirect 'what' (object): « Dis-moi ___ tu veux manger ce soir. »", null, listOf("ce que", "que", "qu'est-ce que", "ce qui"), 0, "Tu = subject, so 'what' is object → ce que."),
                        AssessmentQuestion("a2_u3_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the inquiry:", "Savez-vous à quelle heure passe le prochain tramway pour le centre ?", listOf("Asks if you know what time the next tram downtown comes.", "Asks how much tram tickets cost.", "Says the tram line is under repair.", "Offers a ride downtown."), 0, "Savez-vous à quelle heure... (no inversion after savoir!)."),
                        AssessmentQuestion("a2_u3_l1_q4", QuestionKind.FILL_BLANK, "Indirect 'what' (subject): « On ne sait pas ___ a causé la panne. »", null, listOf("ce qui", "ce que", "quoi", "si"), 0, "What caused the outage? ('what' is subject of a causé → ce qui!)."),
                        AssessmentQuestion("a2_u3_l1_q5", QuestionKind.FILL_BLANK, "Replace 'cette chambre': « Entre les deux chambres, ___ est plus calme ? »", null, listOf("laquelle", "lequel", "la quelle", "quelle"), 0, "Chambre is feminine singular → laquelle."),
                        AssessmentQuestion("a2_u3_l1_q6", QuestionKind.MULTIPLE_CHOICE, "Which indirect question has correct word order?", null, listOf("Savez-vous quand le bureau ouvre ?", "Savez-vous quand ouvre-t-il le bureau ?", "Savez-vous est-ce que le bureau ouvre ?", "Savez-vous qu'est-ce qu'il fait ?"), 0, "Drop est-ce que and inversion inside indirect questions."),
                        AssessmentQuestion("a2_u3_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the caller:", "Pourriez-vous me préciser si le parking est gratuit pour les visiteurs ?", listOf("Could you clarify whether visitor parking is free?", "Is there an elevator in the garage?", "Where can I rent a bicycle?", "Can I pay rent by cash?"), 0, "Préciser si = clarify whether."),
                        AssessmentQuestion("a2_u3_l1_q8", QuestionKind.FILL_BLANK, "Agree 'quel': « ___ pièces donnent sur la cour ? » (f.pl.)", null, listOf("Quelles", "Quels", "Quelle", "Quel"), 0, "Pièce (room) is feminine → Quelles pièces.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u3_l2",
                    unitId = "a2_u3",
                    cefr = CefrLevel.A2,
                    orderInUnit = 2,
                    title = "Housing, Rental Ads & Leases",
                    subtitle = "Meublé, charges comprises, bail, caution, état des lieux",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("T2 ou deux-pièces meublé, 42 m², charges comprises (CC).", "1-bedroom (2 main rooms) furnished, 42 sq m, utilities/fees included.", "/dø pjɛs mø.ble/", "French counts main living rooms + bedrooms: Studio/T1 (1 room), T2 (living + 1 BR), T3 (living + 2 BR)."),
                        StudyCard("Le loyer mensuel s'élève à 950 € hors charges.", "Monthly rent comes to €950 excluding utilities.", "/ɔʁ ʃaʁʒ/", "Charges comprises (CC) = fees/water often included; hors charges (HC) = extra."),
                        StudyCard("Le dépôt de garantie (la caution) équivaut à un mois de loyer.", "Security deposit equals one month's rent.", "/la ko.sjɔ̃/", "Also know: le garant (co-signer/guarantor) and le bail (lease)."),
                        StudyCard("Nous faisons l'état des lieux d'entrée avant de remettre les clés.", "We complete the move-in inspection before handing over keys.", "/le.ta de ljø/", "L'état des lieux protects your deposit when you move out!"),
                        StudyCard("L'immeuble dispose d'un digicode, d'un interphone et d'un local à vélos.", "Building has a keypad entry, intercom, and bike room.", "/di.ʒi.kɔd/", "Disposer de = to feature / have available."),
                        StudyCard("Y a-t-il une cave, un grenier ou une place de parking ?", "Is there a basement storage unit, attic, or parking spot?", "/ja.t‿il/", "Cave = cellar/storage; grenier = attic; balcon = balcony."),
                        StudyCard("Je cherche un logement clair, isolé et bien desservi par le métro.", "Looking for a bright, insulated home with good transit access.", "/bjɛ̃ de.sɛʁ.vi/", "Bien desservi = well connected by public transit!"),
                        StudyCard("Attention : j'ai une fuite d'eau / le chauffage est en panne.", "Wait: I have a water leak / the heating is broken.", "/yn fɥit do/", "En panne = out of order / broken down.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u3_l2_q1", QuestionKind.MULTIPLE_CHOICE, "A French ad reads « T3 au 2e étage sans ascenseur ». How many bedrooms does it have?", null, listOf("2 bedrooms + 1 living room (3 main rooms)", "3 bedrooms + 1 living room", "3 bathrooms", "A ground-floor studio"), 0, "T3 = 3 main rooms (living room + 2 bedrooms)."),
                        AssessmentQuestion("a2_u3_l2_q2", QuestionKind.MULTIPLE_CHOICE, "What is « l'état des lieux » when renting in France?", null, listOf("The move-in / move-out apartment condition report", "The tax bill", "The neighborhood noise map", "The real estate agent's commission"), 0, "État des lieux documents condition at entry & exit."),
                        AssessmentQuestion("a2_u3_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the landlord:", "Le studio est lumineux, refait à neuf, mais le loyer de sept cents euros est hors charges.", listOf("Bright and newly renovated studio, €700 excluding utilities.", "Utilities and Wi-Fi included in €700.", "Old apartment needing repairs.", "€700 deposit due today."), 0, "Refait à neuf = newly renovated; hors charges = excluding utilities."),
                        AssessmentQuestion("a2_u3_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Meaning of « bien desservi » in a housing ad:", null, listOf("Well served by metro/bus/transit", "Includes a full kitchen", "South-facing sunshine", "Recently painted"), 0, "Bien desservi par les transports = convenient transit access."),
                        AssessmentQuestion("a2_u3_l2_q5", QuestionKind.FILL_BLANK, "Report an issue: « Le radiateur ne marche pas, il est ___ ! »", null, listOf("en panne", "meublé", "compris", "desservi"), 0, "Être en panne = broken down / not working."),
                        AssessmentQuestion("a2_u3_l2_q6", QuestionKind.FILL_BLANK, "Complete formal 'is there': « ___ -il un ascenseur dans l'immeuble ? »", null, listOf("Y a-t", "Est-t", "Il y a", "A-t"), 0, "Inverted il y a → Y a-t-il."),
                        AssessmentQuestion("a2_u3_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the tenant's call:", "Allô ? Il y a une fuite d'eau sous l'évier de la cuisine, pouvez-vous envoyer un plombier ?", listOf("Reports a water leak under the kitchen sink and asks for a plumber.", "Requests a lower rent.", "Asks for the door keypad code.", "Wants to renew the lease."), 0, "Une fuite d'eau = water leak; évier = kitchen sink."),
                        AssessmentQuestion("a2_u3_l2_q8", QuestionKind.MULTIPLE_CHOICE, "What is « le préavis » when ending a French lease?", null, listOf("Mandatory advance notice (usually 1 or 3 months) before moving out", "The first electricity bill", "Building security code", "Subletting contract"), 0, "Donner son préavis = give notice to leave.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u3_l3",
                    unitId = "a2_u3",
                    cefr = CefrLevel.A2,
                    orderInUnit = 3,
                    title = "Invitations, Phone Calls & Excuses",
                    subtitle = "Allô, de la part de qui, empêchement, reporter & annuler",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Allô, bonjour ! C'est de la part de qui, s'il vous plaît ?", "Hello! Who is calling, please?", "/sɛ də la paʁ də ki/", "Never use *Qui est là ?* on a business call—always 'C'est de la part de qui ?'."),
                        StudyCard("Ne quittez pas, je vous passe le secrétariat.", "Please hold, I'll put you through to reception.", "/nə ki.te pa/", "Ne quittez pas = Stay on the line / Hold please."),
                        StudyCard("La ligne est occupée ; vous voulez laisser un message ?", "The line is busy; would you like to leave a message?", "/la liɲ ɛ.t‿ɔ.ky.pe/", "Also: Je suis tombé(e) sur sa messagerie (I got voicemail)."),
                        StudyCard("Avec grand plaisir ! On se retrouve à quelle heure ?", "With great pleasure! What time shall we meet up?", "/ɔ̃ sə ʁə.tʁuv/", "Accepting invitations warmly."),
                        StudyCard("C'est vraiment gentil, mais j'ai un empêchement de dernière minute.", "That's really kind, but something came up last minute.", "/œ̃.n‿ɑ̃.pɛʃ.mɑ̃/", "Polite refusal pattern: Compliment + mais + reason!"),
                        StudyCard("Serait-il possible de reporter notre rendez-vous à jeudi ?", "Would it be possible to reschedule our appointment to Thursday?", "/ʁə.pɔʁ.te/", "FALSE FRIEND: reporter = postpone/reschedule (NOT report!)."),
                        StudyCard("Désolé(e) de vous déranger, j'ai dû annuler ma réservation.", "Sorry to bother you, I had to cancel my reservation.", "/de.zɔ.le də vu de.ʁɑ̃.ʒe/", "Annuler = cancel; confirmer = confirm; décaler = shift slightly."),
                        StudyCard("Je vous remercie d'avance et vous souhaite une excellente journée.", "Thank you in advance and have a great day.", "/də vu su.ɛ.te/", "Polite closing line for both calls and emails.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u3_l3_q1", QuestionKind.MULTIPLE_CHOICE, "During a call you hear « Ne quittez pas ». What does it mean?", null, listOf("Please hold on the line", "Please hang up now", "Speak much louder", "Call a different number"), 0, "Ne quittez pas = stay on the line."),
                        AssessmentQuestion("a2_u3_l3_q2", QuestionKind.MULTIPLE_CHOICE, "False friend alert: what does « reporter une réunion » mean?", null, listOf("To postpone / reschedule a meeting", "To report someone to HR", "To summarize a meeting", "To host a meeting"), 0, "Reporter = postpone/reschedule."),
                        AssessmentQuestion("a2_u3_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the voicemail:", "Bonjour, c'est Nadia. J'ai un empêchement cet après-midi ; est-ce qu'on peut décaler à demain matin ?", listOf("Something came up today; asks to shift meeting to tomorrow morning.", "Confirms arriving in 10 minutes.", "Cancels permanently without rescheduling.", "Asks for the office address."), 0, "Empêchement = unexpected conflict; décaler = shift/reschedule."),
                        AssessmentQuestion("a2_u3_l3_q4", QuestionKind.FILL_BLANK, "Ask politely who is calling: « C'est de la ___ de qui ? »", null, listOf("part", "côté", "ligne", "place"), 0, "De la part de = calling from / on behalf of."),
                        AssessmentQuestion("a2_u3_l3_q5", QuestionKind.MULTIPLE_CHOICE, "How do you decline a colleague's invitation gracefully?", null, listOf("Merci pour l'invitation, malheureusement je ne suis pas libre ce soir.", "Non, je n'aime pas sortir avec toi.", "Impossible, oublie ça.", "Je pars maintenant."), 0, "Thank + regret/reason keeps the register polite."),
                        AssessmentQuestion("a2_u3_l3_q6", QuestionKind.FILL_BLANK, "Phone voicemail term: « Je suis tombé sur son ___ / sa ___. »", null, listOf("répondeur / messagerie", "numéro / carte", "bureau / porte", "horaire / facture"), 0, "Le répondeur / la messagerie = voicemail."),
                        AssessmentQuestion("a2_u3_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the confirmation:", "Je vous appelle afin de confirmer mon rendez-vous de vendredi à quatorze heures.", listOf("Calling to confirm Friday 2 PM appointment.", "Calling to cancel Tuesday morning.", "Looking for a pharmacy.", "Ordering lunch delivery."), 0, "14h = 2 PM; confirmer = confirm."),
                        AssessmentQuestion("a2_u3_l3_q8", QuestionKind.FILL_BLANK, "Warm acceptance: « Oui, ___ grand plaisir ! »", null, listOf("avec", "pour", "de", "en"), 0, "Avec grand plaisir.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u3_l4",
                    unitId = "a2_u3",
                    cefr = CefrLevel.A2,
                    orderInUnit = 4,
                    title = "Direct Object (COD) & Stress Pronouns",
                    subtitle = "Me, te, le, la, l', les + moi, toi, lui, elle, eux, elles",
                    xpReward = 50,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Tu regardes ce film ? — Oui, je le regarde / Non, je ne le regarde pas.", "Replacing a masculine noun with LE before the verb.", "/ʒə lə ʁə.ɡaʁd/", "COD pronouns: me, te, le (l'), la (l'), nous, vous, les."),
                        StudyCard("Elle attend Marie → Elle l'attend ; J'aime ces gâteaux → Je les adore !", "Elide le/la to l' before vowel/mute h; use les for plural.", "/ɛl la.tɑ̃/", "Pronouns ALWAYS go directly BEFORE the conjugated verb—or before an infinitive!"),
                        StudyCard("Tu veux voir ce musée ? — Oui, je veux le visiter demain.", "With two verbs (modal/futur proche), place the pronoun BEFORE the infinitive!", "/ʒə vø lə vi.zi.te/", "Think: right before the verb that owns the object (visiter LE musée → LE visiter)."),
                        StudyCard("Regarde-le ! Prenez-les ! Ne l'oublie pas !", "In affirmative commands, attach le/la/les after the verb with a hyphen.", "/ʁə.ɡaʁd lə/", "Negative commands move the pronoun back BEFORE the verb: Ne les prends pas !"),
                        StudyCard("Stress pronouns: moi, toi, lui, elle, soi, nous, vous, eux, elles.", "Use after prepositions (avec, pour, chez, sans, devant) and after c'est!", "/mwa twa lɥi ø/", "C'est moi ! Je viens chez eux (NOT *chez ils*!)."),
                        StudyCard("Moi, je préfère le thé ; et toi ? — Lui, il adore le café.", "Use stress pronouns for contrast or emphasis at the start.", "/mwa ʒə pʁe.fɛʁ/", "Notice LUI = him (singular) and EUX = them (masculine/mixed plural)!"),
                        StudyCard("Ce cadeau est pour elles ; je pars en vacances sans lui.", "Prepositions ALWAYS demand stress pronouns (not il/ils)!", "/puʁ ɛl/", "Sans eux = without them; avec lui = with him."),
                        StudyCard("Nous autres / Vous-même / Eux-mêmes.", "Add -même(s) for '-self / themselves' emphasis.", "/ø mɛm/", "Je l'ai préparé moi-même = I made it myself.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u3_l4_q1", QuestionKind.FILL_BLANK, "Stress pronoun after preposition (them, mixed): « Ce soir, nous dînons chez ___. »", null, listOf("eux", "ils", "les", "leur"), 0, "After prepositions (chez, pour, avec), masculine/mixed 'them' is eux!"),
                        AssessmentQuestion("a2_u3_l4_q2", QuestionKind.FILL_BLANK, "Pronoun before infinitive: « Ces valises sont lourdes ; je vais ___ porter. »", null, listOf("les", "leur", "elles", "eux"), 0, "Direct object before infinitive → je vais les porter."),
                        AssessmentQuestion("a2_u3_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the stress emphasis:", "Moi, je veux rester à Lyon, mais lui, il préfère déménager à Québec.", listOf("I want to stay in Lyon, while he prefers moving to Quebec.", "Both are moving to Quebec.", "She prefers Paris.", "Neither wants to leave Lyon."), 0, "Moi... lui... cleanly contrasts two people."),
                        AssessmentQuestion("a2_u3_l4_q4", QuestionKind.FILL_BLANK, "Elided COD in negation: « Cette série ? Je ___ regarde pas souvent. »", null, listOf("ne la", "la ne", "ne l'", "ne lui"), 0, "Série (f.) → la; negation wraps pronoun + verb: ne la regarde pas."),
                        AssessmentQuestion("a2_u3_l4_q5", QuestionKind.MULTIPLE_CHOICE, "Translate 'Wait for them!' (affirmative imperative, masc./mixed friends):", null, listOf("Attendez-les !", "Attendez-eux !", "Les attendez !", "Attendez-leur !"), 0, "Affirmative command attaches -les with hyphen."),
                        AssessmentQuestion("a2_u3_l4_q6", QuestionKind.FILL_BLANK, "After c'est: « Qui frappe à la porte ? — C'est ___ ! » (me / he)", null, listOf("moi / lui", "je / il", "me / le", "mon / son"), 0, "C'est moi, c'est toi, c'est lui, ce sont eux."),
                        AssessmentQuestion("a2_u3_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the host:", "Ne prends pas ces clés, je les ai préparées pour Paul et Sarah ; va avec eux !", listOf("Don't take those keys—prepared them for Paul & Sarah; go with them!", "Give the keys to Sarah tomorrow.", "Wait here without them.", "Put the keys in the drawer."), 0, "Les (keys) + avec eux (with Paul & Sarah)."),
                        AssessmentQuestion("a2_u3_l4_q8", QuestionKind.MULTIPLE_CHOICE, "Which pronoun belongs before 'faire' in « Je l'ai fait ___ » ('myself')?", null, listOf("moi-même", "me-même", "je-même", "lui-même"), 0, "Subject je → moi-même.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u3_l5",
                    unitId = "a2_u3",
                    cefr = CefrLevel.A2,
                    orderInUnit = 5,
                    title = "C'est vs Il est & Possessive Pronouns",
                    subtitle = "Le mien, la tienne, les nôtres & mastering c'est/il est rules",
                    xpReward = 50,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("C'est un grand appartement / C'est mon collègue Marc.", "Use C'EST (or ce sont) before ANY determiner + noun!", "/sɛ.t‿œ̃ ɡʁɑ̃/", "Even without adjectives, un/le/mon/ce + noun ALWAYS forces C'est!"),
                        StudyCard("Il est grand / Elle est brillante / Ils sont architectes.", "Use IL/ELLE EST before standalone adjectives or bare nationalities/jobs.", "/il ɛ ɡʁɑ̃/", "Compare: Il est médecin (no article) vs C'est un bon médecin (article!)."),
                        StudyCard("C'est vrai ! C'est incroyable ! C'est difficile à dire.", "General comments/reactions use C'EST + masculine adjective.", "/sɛ vʁɛ/", "Wait: Il est difficile DE comprendre (followed by de + infinitive!) vs C'est difficile À faire (referring back)!"),
                        StudyCard("Voici ton stylo ? — Non, le mien est bleu, c'est le tien !", "Possessive pronouns: le mien, le tien, le sien (mine, yours, his/hers).", "/lə mjɛ̃ lə tjɛ̃/", "Must match gender and number of the OWNED noun!"),
                        StudyCard("Ma voiture est en panne ; je peux emprunter la tienne ?", "My car broke down; can I borrow yours?", "/la tjɛn/", "Feminine forms double the n: la mienne, la tienne, la sienne."),
                        StudyCard("Nos billets sont ici ; les vôtres et les leurs sont sur la table.", "Our tickets are here; yours and theirs are on the table.", "/le votʁ e le lœʁ/", "Notice the circumflex accent on le nôtre / le vôtre (pronouns) vs plain notre / votre (adjectives)!"),
                        StudyCard("Ce sac est à toi ? — Oui, il est à moi !", "Spoken alternative for possession: être à + stress pronoun.", "/il ɛ.t‿a mwa/", "Super natural in daily dialogue: À qui est ce parapluie ? — Il est à lui."),
                        StudyCard("Ce sont mes parents qui arrivent demain.", "Plural nouns/people take CE SONT in formal French.", "/sə sɔ̃ me pa.ʁɑ̃/", "In casual speech people often say C'est, but exams test Ce sont!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u3_l5_q1", QuestionKind.FILL_BLANK, "C'est vs Il est: « Regarde Luc : ___ journaliste, mais ___ un collègue formidable ! »", null, listOf("il est / c'est", "c'est / il est", "il est / il est", "c'est / c'est"), 0, "Bare job takes il est; article + noun (un collègue) takes c'est."),
                        AssessmentQuestion("a2_u3_l5_q2", QuestionKind.FILL_BLANK, "Possessive pronoun for feminine 'clé': « J'ai perdu ma clé, prête-moi ___ ! » (yours)", null, listOf("la tienne", "le tien", "la tien", "ta tienne"), 0, "Clé is feminine singular → la tienne."),
                        AssessmentQuestion("a2_u3_l5_q3", QuestionKind.LISTENING_CHOICE, "Listen to the coat mix-up:", "Ce manteau n'est pas le mien, c'est sûrement le vôtre !", listOf("This coat isn't mine; it must be yours!", "My coat is torn.", "These gloves belong to them.", "I lost my scarf at work."), 0, "Le mien = mine; le vôtre = yours."),
                        AssessmentQuestion("a2_u3_l5_q4", QuestionKind.FILL_BLANK, "Impersonal 'it is + adj + de + inf': « ___ important de réviser chaque jour. »", null, listOf("Il est", "C'est", "Ce sont", "Elle est"), 0, "When followed by de + infinitive + complement, use Il est!"),
                        AssessmentQuestion("a2_u3_l5_q5", QuestionKind.FILL_BLANK, "Formal plural subject: « Voici mes voisins : ___ des artistes très sympathiques. »", null, listOf("ce sont", "ils sont", "c'est sont", "elles sont"), 0, "Determiner + plural noun (des artistes) → ce sont."),
                        AssessmentQuestion("a2_u3_l5_q6", QuestionKind.MULTIPLE_CHOICE, "How do you ask 'Whose bag is this?' naturally?", null, listOf("À qui est ce sac ?", "De qui est ce sac ?", "Quel est à sac ?", "Qui sac est-ce ?"), 0, "À qui est + noun = Whose is...?"),
                        AssessmentQuestion("a2_u3_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to the comparison:", "Notre chambre est spacieuse, mais la leur donne sur un joli jardin.", listOf("Our room is spacious, while theirs overlooks a pretty garden.", "Their room is noisy.", "We share the same balcony.", "Her luggage arrived late."), 0, "La leur = theirs (fem. sing. chambre)."),
                        AssessmentQuestion("a2_u3_l5_q8", QuestionKind.FILL_BLANK, "Masculine plural pronoun 'ours': « Nos amis ? ___ sont déjà arrivés ! » (Wait: 'ours' for billets → « Mes billets sont là, où sont ___ ? »)", null, listOf("les nôtres", "nos nôtres", "les notres", "la nôtre"), 0, "Les nôtres carries the circumflex ô.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a2_u3_rev_1", QuestionKind.FILL_BLANK, "Indirect question: « Pouvez-vous me dire ___ l'appartement est libre ? »", null, listOf("si", "est-ce que", "qu'est-ce que", "ce que"), 0, "Indirect yes/no takes si."),
                AssessmentQuestion("a2_u3_rev_2", QuestionKind.MULTIPLE_CHOICE, "Which phrase protects your French rental deposit before moving in?", null, listOf("Faire l'état des lieux d'entrée", "Payer hors charges", "Reporter le bail", "Ne quittez pas"), 0, "État des lieux documents existing condition."),
                AssessmentQuestion("a2_u3_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the receptionist:", "C'est de la part de qui ? Ne quittez pas, je vous passe Madame Moreau.", listOf("Asks who is calling and puts you on hold for Ms. Moreau.", "Says Ms. Moreau is on vacation.", "Asks you to cancel your booking.", "Gives the building keypad code."), 0, "De la part de qui + ne quittez pas."),
                AssessmentQuestion("a2_u3_rev_4", QuestionKind.FILL_BLANK, "Pronoun before infinitive + stress: « Tu vas ___ voir demain chez ___ ? » (Marie, / Paul & Marc)", null, listOf("la / eux", "elle / ils", "lui / leur", "la / ils"), 0, "Direct object before infinitive (la) + stress after chez (eux)."),
                AssessmentQuestion("a2_u3_rev_5", QuestionKind.FILL_BLANK, "C'est vs Il est: « ___ ingénieure, et ___ une collègue très fiable. »", null, listOf("Elle est / c'est", "C'est / elle est", "Elle est / elle est", "C'est / c'est"), 0, "Bare profession = elle est; article + noun = c'est."),
                AssessmentQuestion("a2_u3_rev_6", QuestionKind.FILL_BLANK, "Possessive pronoun (fem. voiture): « Mon auto est au garage, je prends ___. » (hers)", null, listOf("la sienne", "le sien", "sa sienne", "la leur"), 0, "Voiture is f.s. → la sienne."),
                AssessmentQuestion("a2_u3_rev_7", QuestionKind.MULTIPLE_CHOICE, "False friend check: « Nous devons reporter le dîner » means:", null, listOf("We have to postpone/reschedule the dinner.", "We have to report the restaurant.", "We paid for dinner twice.", "Dinner was cancelled permanently."), 0, "Reporter = reschedule/postpone."),
                AssessmentQuestion("a2_u3_rev_8", QuestionKind.FILL_BLANK, "Choose 'which one' for feminine noun 'rue': « ___ mène au musée ? »", null, listOf("Laquelle", "Lequel", "Lesquelles", "Quelle"), 0, "Standalone 'which one' for fem. sing. → Laquelle.")
            )
        ),

        CurriculumUnit(
            id = "a2_u4",
            cefr = CefrLevel.A2,
            orderInLevel = 4,
            title = "Unit 10 • Future, Services & A2 Capstone (NCLC 4)",
            description = "Master Futur Simple, banking & post-office errands, dining & recipes, everyday ecology & Conditionnel de Politesse.",
            trophyTitle = "Sceau A2 d'Autonomie",
            lessons = listOf(
                CurriculumLesson(
                    id = "a2_u4_l1",
                    unitId = "a2_u4",
                    cefr = CefrLevel.A2,
                    orderInUnit = 1,
                    title = "Le Futur Simple (Long-Term Plans)",
                    subtitle = "Infinitive + -ai/-as/-a/-ons/-ez/-ont & key irregular stems",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Demain, je parlerai français ; nous finirons ce projet.", "Tomorrow I'll speak French; we'll finish this project.", "/ʒə paʁ.lə.ʁe/", "Regular rule: take the FULL infinitive (drop final -e on -RE: prendre → prendr-) + avoir endings (-ai, -as, -a, -ons, -ez, -ont)."),
                        StudyCard("Être → je serai ; Avoir → j'aurai ; Aller → j'irai ; Faire → je ferai.", "The Big 4 irregular future stems!", "/sə.ʁe o.ʁe i.ʁe fə.ʁe/", "Always keep the 'r' sound right before the ending!"),
                        StudyCard("Pouvoir → je pourrai ; Savoir → je saurai ; Voir → je verrai ; Envoyer → j'enverrai.", "Double-R stems: pourr-, verr-, enverr-, courr-.", "/pu.ʁe ve.ʁe/", "Never omit the double 'r' on voir/pouvoir/envoyer in writing!"),
                        StudyCard("Venir → je viendrai ; Vouloir → je voudrai ; Devoir → je devrai ; Falloir → il faudra.", "D-insertion & root shifts.", "/vjɛ̃.dʁe il fo.dʁa/", "Il faudra beaucoup de patience = It will take a lot of patience."),
                        StudyCard("Quand je serai à Montréal, je chercherai un emploi.", "When I'm in Montreal, I'll look for a job.", "/kɑ̃ ʒə sə.ʁe/", "CRITICAL: Use FUTUR SIMPLE after 'quand / lorsque / dès que' when referring to the future (unlike English present!)!"),
                        StudyCard("Aussitôt qu'il arrivera, nous commencerons la réunion.", "As soon as he arrives, we'll start the meeting.", "/o.si.to kil a.ʁi.vʁa/", "Time conjunctions (quand, dès que, aussitôt que, tant que) all take future for future actions."),
                        StudyCard("D'ici cinq ans, les voitures électriques seront majoritaires.", "Within 5 years, electric cars will be the majority.", "/di.si sɛ̃k ɑ̃/", "D'ici + time = within / by X time from now."),
                        StudyCard("J'espère que tout se passera à merveille !", "I hope everything goes wonderfully!", "/ʒɛs.pɛʁ kə/", "Espérer que takes INDICATIVE (present or future), NEVER subjunctive!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u4_l1_q1", QuestionKind.FILL_BLANK, "Future after 'quand' rule: « Quand tu ___ prêt, nous partirons ! » (être)", null, listOf("seras", "es", "sois", "étais"), 0, "French uses future tense after quand/dès que when the action lies in the future!"),
                        AssessmentQuestion("a2_u4_l1_q2", QuestionKind.FILL_BLANK, "Irregular stem of aller (nous): « L'été prochain, nous ___ en Bretagne. »", null, listOf("irons", "allerons", "allons", "serons"), 0, "Aller future stem is ir- → nous irons."),
                        AssessmentQuestion("a2_u4_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the career plan:", "Dès que j'aurai mon diplôme, je ferai un stage à Bruxelles.", listOf("As soon as I get my degree, I'll do an internship in Brussels.", "I finished my degree in Brussels.", "I will not work abroad.", "I am applying tomorrow morning."), 0, "Dès que j'aurai + je ferai."),
                        AssessmentQuestion("a2_u4_l1_q4", QuestionKind.FILL_BLANK, "Double-R spelling trap: « Tu ___ que c'est très facile ! » (voir)", null, listOf("verras", "voiras", "veras", "vois"), 0, "Voir future stem has double r → verr- → tu verras."),
                        AssessmentQuestion("a2_u4_l1_q5", QuestionKind.FILL_BLANK, "Future of il faut: « Pour réussir, il ___ pratiquer régulièrement. »", null, listOf("faudra", "faut", "fallera", "foudra"), 0, "Falloir future → il faudra."),
                        AssessmentQuestion("a2_u4_l1_q6", QuestionKind.MULTIPLE_CHOICE, "Which mood follows « J'espère que... » in standard French?", null, listOf("Indicative (future or present): J'espère qu'il viendra.", "Subjunctive: J'espère qu'il vienne.", "Imperative", "Infinitive without que"), 0, "Espérer que expresses positive expectation → indicative!"),
                        AssessmentQuestion("a2_u4_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the promise:", "Ne t'inquiète pas, nous pourrons résoudre ce problème ensemble dès demain.", listOf("Don't worry, we'll be able to solve it together starting tomorrow.", "We failed to solve it yesterday.", "Nobody can help tomorrow.", "Wait until next month."), 0, "Nous pourrons = we will be able to."),
                        AssessmentQuestion("a2_u4_l1_q8", QuestionKind.FILL_BLANK, "Stem of venir (ils): « Nos amis ___ dîner samedi prochain. »", null, listOf("viendront", "veniront", "viennent", "viendont"), 0, "Venir future stem is viendr- → viendront.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u4_l2",
                    unitId = "a2_u4",
                    cefr = CefrLevel.A2,
                    orderInUnit = 2,
                    title = "Bank, Post Office & Everyday Admin",
                    subtitle = "Compte bancaire, virement, colis recommandé, guichet & justificatif",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Je souhaite ouvrir un compte courant avec une carte bancaire.", "I'd like to open a checking account with a bank card.", "/œ̃ kɔ̃t ku.ʁɑ̃/", "Souhaiter = polite synonym for vouloir."),
                        StudyCard("Il vous faut une pièce d'identité et un justificatif de domicile.", "You need an ID and proof of address.", "/ʒys.ti.fi.ka.tif/", "French admin ALWAYS asks for a 'justificatif de domicile' (utility bill/lease)!"),
                        StudyCard("Je voudrais faire un virement / retirer des espèces au distributeur.", "I'd like to make a bank transfer / withdraw cash at the ATM.", "/œ̃ viʁ.mɑ̃/", "RIB (Relevé d'Identité Bancaire) = your bank details sheet in France."),
                        StudyCard("À la poste, je voudrais envoyer ce colis en recommandé avec accusé de réception.", "At the post office, send this parcel registered with return receipt.", "/ɑ̃ ʁə.kɔ.mɑ̃.de/", "Lettre recommandée is standard for formal lease/contract notices!"),
                        StudyCard("Combien coûte un timbre pour l'étranger / tarif prioritaire ?", "How much is a stamp for abroad / priority rate?", "/œ̃ tɛ̃bʁ/", "Un timbre = postage stamp; la boîte aux lettres = mailbox."),
                        StudyCard("Prenez un ticket au guichet et attendez votre numéro.", "Take a number at the service window and wait for your turn.", "/o ɡi.ʃɛ/", "Le guichet = service counter."),
                        StudyCard("Mon code PIN est bloqué ; je dois faire opposition sur ma carte.", "My PIN is blocked; I must cancel/freeze my card.", "/fɛʁ ɔ.po.zi.sjɔ̃/", "Faire opposition = immediately freeze a lost/stolen bank card."),
                        StudyCard("Les frais de dossier sont gratuits pour les étudiants.", "Processing fees are free for students.", "/fʁɛ də do.sje/", "Un dossier = application file / paperwork bundle.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u4_l2_q1", QuestionKind.MULTIPLE_CHOICE, "To open a bank account or lease in France, what is « un justificatif de domicile »?", null, listOf("Official proof of current residential address (bill/lease)", "A work visa", "A credit score report", "A university transcript"), 0, "Justificatif de domicile = proof of address."),
                        AssessmentQuestion("a2_u4_l2_q2", QuestionKind.MULTIPLE_CHOICE, "Your bank card was stolen in Paris. What do you do right away?", null, listOf("Faire opposition sur la carte", "Envoyer un colis", "Demander un timbre", "Changer de guichet"), 0, "Faire opposition = freeze/block a lost or stolen card."),
                        AssessmentQuestion("a2_u4_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen at the post office:", "Pour envoyer ce contrat important, je vous conseille la lettre recommandée avec accusé de réception.", listOf("Advises sending the contract by registered mail with return receipt.", "Says stamps are unavailable today.", "Tells you to email it instead.", "Asks for a bank RIB."), 0, "Recommandée avec accusé de réception = certified with receipt."),
                        AssessmentQuestion("a2_u4_l2_q4", QuestionKind.FILL_BLANK, "Bank term for transferring money online: « Je fais un ___ vers ton compte. »", null, listOf("virement", "colis", "timbre", "guichet"), 0, "Un virement bancaire = bank transfer."),
                        AssessmentQuestion("a2_u4_l2_q5", QuestionKind.MULTIPLE_CHOICE, "What is « un distributeur (DAB) »?", null, listOf("An ATM / cash machine", "A post-office stamp slot", "A bank manager", "A mailbox"), 0, "DAB = Distributeur Automatique de Billets."),
                        AssessmentQuestion("a2_u4_l2_q6", QuestionKind.FILL_BLANK, "Wait for service: « Merci de patienter devant le ___ numéro 4. »", null, listOf("guichet", "timbre", "RIB", "colis"), 0, "Le guichet = service window/counter."),
                        AssessmentQuestion("a2_u4_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the clerk:", "Pour finaliser votre dossier, il manque uniquement votre relevé d'identité bancaire.", listOf("Only missing your bank account details (RIB) to finalize the file.", "Your file is completely rejected.", "You owe 50 euros in fees.", "Come back with a stamp."), 0, "Il manque = is missing; RIB = bank details."),
                        AssessmentQuestion("a2_u4_l2_q8", QuestionKind.MULTIPLE_CHOICE, "What does « à l'étranger » mean on a shipping label?", null, listOf("Abroad / international", "Express same-day", "Fragile glass", "Cash on delivery"), 0, "À l'étranger = abroad.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u4_l3",
                    unitId = "a2_u4",
                    cefr = CefrLevel.A2,
                    orderInUnit = 3,
                    title = "Gastronomy, Ordering & Recipes",
                    subtitle = "Entrée/plat/dessert, cuisson, fait maison & cooking verbs",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Je prends le menu du jour : entrée, plat principal et dessert.", "I'll have the daily prix-fixe: starter, main, and dessert.", "/ɑ̃.tʁe pla de.sɛʁ/", "False friend alert: en France, 'l'entrée' = the starter/appetizer (not main dish)!"),
                        StudyCard("Quelle cuisson pour votre steak ? — À point / saignant / bien cuit.", "How would you like your steak cooked? — Medium / rare / well-done.", "/a pwɛ̃ sɛ.ɲɑ̃/", "Bleu = extra rare; saignant = rare; à point = medium-rare/medium; bien cuit = well done."),
                        StudyCard("Tous nos plats sont faits maison avec des produits de saison.", "All our dishes are homemade with seasonal ingredients.", "/fɛ mɛ.zɔ̃/", "Fait maison = homemade from scratch (official French restaurant label!)."),
                        StudyCard("Préchauffez le four à 180 degrés ; mélangez la farine et les œufs.", "Preheat the oven to 180°C; mix flour and eggs.", "/pʁe.ʃo.fe lə fuʁ/", "Cooking verbs: couper (cut), éplucher (peel), cuire (cook), verser (pour)."),
                        StudyCard("Une cuillère à soupe d'huile d'olive et une pincée de sel.", "A tablespoon of olive oil and a pinch of salt.", "/kɥi.jɛʁ a sup/", "Cuillère à café = teaspoon; cuillère à soupe = tablespoon."),
                        StudyCard("Ce plat est savoureux, relevé / épicé, mais pas trop salé.", "This dish is flavorful, zesty/spiced, yet not too salty.", "/sa.vu.ʁø/", "Goûts: sucré (sweet), salé (savory/salty), acide (sour), amer (bitter)."),
                        StudyCard("Pouvez-vous nous conseiller un vin ou une boisson pour accompagner ?", "Can you recommend a wine or drink to pair with this?", "/kɔ̃.sɛ.je/", "Accompagner = go alongside / pair with."),
                        StudyCard("Bon appétit ! — Merci, à vous aussi !", "Enjoy your meal! — Thanks, you too!", "/bɔ.n‿a.pe.ti/", "Note liaison across n: bon_appétit!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u4_l3_q1", QuestionKind.MULTIPLE_CHOICE, "False friend alert: on a Parisian menu, « l'entrée » is:", null, listOf("The starter / appetizer before the main course", "The main steak dish", "The entrance fee", "The dessert tray"), 0, "Starter = entrée; main dish = plat principal!"),
                        AssessmentQuestion("a2_u4_l3_q2", QuestionKind.MULTIPLE_CHOICE, "How do you order steak cooked medium / medium-rare?", null, listOf("À point", "Saignant", "Bleu", "Bien cuit"), 0, "Bleu < saignant < à point < bien cuit."),
                        AssessmentQuestion("a2_u4_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the waiter:", "En plat du jour, nous avons un saumon grillé fait maison avec des haricots verts.", listOf("Today's special is homemade-style grilled salmon with green beans.", "Only soup and salad are left.", "Salmon is out of stock.", "Dessert comes with coffee."), 0, "Plat du jour = daily special; fait maison = made in-house."),
                        AssessmentQuestion("a2_u4_l3_q4", QuestionKind.FILL_BLANK, "Recipe verb: « ___ les pommes de terre avant de les couper ! » (peel)", null, listOf("Épluchez", "Versez", "Préchauffez", "Servez"), 0, "Éplucher = peel; verser = pour."),
                        AssessmentQuestion("a2_u4_l3_q5", QuestionKind.MULTIPLE_CHOICE, "Which measuring spoon is smaller?", null, listOf("Une cuillère à café (teaspoon)", "Une cuillère à soupe (tablespoon)", "Une louche (ladle)", "Un bol"), 0, "Cuillère à café = tsp; cuillère à soupe = tbsp."),
                        AssessmentQuestion("a2_u4_l3_q6", QuestionKind.FILL_BLANK, "Flavor adjective: « Ce dessert au citron est légèrement ___. » (sour/tangy)", null, listOf("acide", "salé", "saignant", "cuit"), 0, "Acide = sour/tart; sucré = sweet; amer = bitter."),
                        AssessmentQuestion("a2_u4_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the chef's tip:", "Laissez cuire vingt minutes à feu doux puis servez chaud avec du persil frais.", listOf("Simmer 20 min on low heat then serve hot with fresh parsley.", "Freeze overnight.", "Bake at high heat for an hour.", "Do not add salt."), 0, "À feu doux = over low heat."),
                        AssessmentQuestion("a2_u4_l3_q8", QuestionKind.MULTIPLE_CHOICE, "What does « compris » mean on 'Service compris'?", null, listOf("Tip/service is already included in menu prices", "Cash only", "Drinks extra", "Reservation mandatory"), 0, "French menu prices legally include tax & service!")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u4_l4",
                    unitId = "a2_u4",
                    cefr = CefrLevel.A2,
                    orderInUnit = 4,
                    title = "Environment, Recycling & Daily Ecology",
                    subtitle = "Trier les déchets, économiser l'énergie, covoiturage & tri sélectif",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Nous trions nos déchets : verre, papier, plastique dans la poubelle jaune.", "We sort our waste: glass, paper, plastic in the yellow bin.", "/tʁi.je le de.ʃɛ/", "Trier = to sort; le tri sélectif = recycling separation."),
                        StudyCard("J'éteins la lumière en sortant pour économiser l'électricité.", "I turn off the light when leaving to save electricity.", "/ʒe.tɛ̃ la ly.mjɛʁ/", "Éteindre (turn off) vs allumer (turn on)."),
                        StudyCard("Privilégions le covoiturage, les transports doux et les sacs réutilisables.", "Let's favor carpooling, green transit, and reusable bags.", "/kɔ.vwa.ty.ʁaʒ/", "Le covoiturage = carpooling (very popular via BlaBlaCar!)."),
                        StudyCard("Évitons le gaspillage alimentaire et achetons en vrac.", "Let's avoid food waste and buy bulk package-free.", "/ɡas.pi.jaʒ a.li.mɑ̃.tɛʁ/", "Acheter en vrac = buy without excess packaging."),
                        StudyCard("La pollution sonore et les gaz d'échappement nuisent à la ville.", "Noise pollution and exhaust fumes harm the city.", "/nɥiz a/", "Nuire à = to harm; protéger = to protect."),
                        StudyCard("Les énergies renouvelables : solaire, éolienne, hydraulique.", "Renewable energy: solar, wind, hydro.", "/ʁə.nuv.labl/", "Une éolienne = wind turbine."),
                        StudyCard("Chacun peut agir à son échelle pour réduire son empreinte carbone.", "Everyone can act at their own scale to cut their carbon footprint.", "/ɑ̃.pʁɛ̃t kaʁ.bɔn/", "Agir = to act; réduire = to reduce."),
                        StudyCard("Il faut recycler au lieu de jeter !", "We must recycle instead of throwing away!", "/o ljø də ʒə.te/", "Au lieu de + infinitive = instead of doing...")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u4_l4_q1", QuestionKind.MULTIPLE_CHOICE, "What does « trier ses déchets » mean?", null, listOf("Sort one's trash / separate recycling", "Drive faster", "Turn off the tap", "Plant flowers"), 0, "Trier = sort; les déchets = waste/garbage."),
                        AssessmentQuestion("a2_u4_l4_q2", QuestionKind.FILL_BLANK, "Opposite of allumer (turn on): « N'oublie pas d'___ la télé avant de dormir. »", null, listOf("éteindre", "jeter", "trier", "gaspiller"), 0, "Éteindre = turn off light/appliances."),
                        AssessmentQuestion("a2_u4_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the city campaign:", "Pour réduire les embouteillages et la pollution, essayez le covoiturage ou le vélo.", listOf("To reduce traffic jams and pollution, try carpooling or biking.", "Parking downtown is now free.", "Cars are banned on weekends.", "Recycle glass on Fridays."), 0, "Covoiturage = carpooling."),
                        AssessmentQuestion("a2_u4_l4_q4", QuestionKind.MULTIPLE_CHOICE, "Meaning of « acheter en vrac »:", null, listOf("Buying package-free / in bulk bins", "Buying on sale", "Ordering express delivery", "Paying by card"), 0, "En vrac = loose/unwrapped bulk."),
                        AssessmentQuestion("a2_u4_l4_q5", QuestionKind.FILL_BLANK, "Use 'instead of': « Marche ___ prendre la voiture pour deux rues ! »", null, listOf("au lieu de", "à cause de", "grâce à", "malgré"), 0, "Au lieu de + infinitive = instead of."),
                        AssessmentQuestion("a2_u4_l4_q6", QuestionKind.MULTIPLE_CHOICE, "What is « le gaspillage alimentaire »?", null, listOf("Food waste", "Organic farming", "Solar heating", "Water recycling"), 0, "Gaspiller = to waste."),
                        AssessmentQuestion("a2_u4_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to Camille:", "Dans mon quartier, tout le monde utilise des sacs en tissu plutôt que du plastique.", listOf("Everyone uses cloth bags instead of plastic.", "Plastic bags are mandatory.", "Trash collection moved to Thursdays.", "Solar panels were installed."), 0, "Plutôt que = rather than."),
                        AssessmentQuestion("a2_u4_l4_q8", QuestionKind.FILL_BLANK, "Environmental impact phrase: « réduire son ___ carbone »", null, listOf("empreinte", "facture", "voiture", "poubelle"), 0, "L'empreinte carbone = carbon footprint.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u4_l5",
                    unitId = "a2_u4",
                    cefr = CefrLevel.A2,
                    orderInUnit = 5,
                    title = "Conditionnel de Politesse & A2 Capstone",
                    subtitle = "Pourriez-vous, J'aimerais, On devrait + bridge to B1 (NCLC 5)",
                    xpReward = 55,
                    plumeReward = 22,
                    studyCards = listOf(
                        StudyCard("Formula: Future Stem + Imparfait Endings (-ais, -ais, -ait, -ions, -iez, -aient)!", "Every future stem turns straight into Conditionnel Présent!", "/fu.tyʁ + ɛ̃.paʁ.fɛ/", "Example: faire → fer- + -ais = je ferais; aller → ir- + -ions = nous irions!"),
                        StudyCard("Pourriez-vous m'aider ? Auriez-vous l'heure, s'il vous plaît ?", "Could you help me? Would you have the time, please?", "/pu.ʁje vu me.de/", "Conditionnel makes requests dramatically warmer and more professional than plain present!"),
                        StudyCard("Je voudrais / J'aimerais réserver une table pour deux.", "I would like to book a table for two.", "/ʒɛm.ʁɛ ʁe.zɛʁ.ve/", "J'aimerais (aimer) = I would like / love to."),
                        StudyCard("Tu devrais dormir davantage ; nous devrions partir tôt.", "You should sleep more; we ought to leave early.", "/ty də.vʁɛ/", "Devoir in conditionnel = 'should / ought to' (gentle advice!)."),
                        StudyCard("À ta place, j'accepterais cette offre sans hésiter !", "In your shoes, I would accept this offer without hesitation!", "/a ta plas/", "Classic A2→B1 advice formula: À ta/votre place + conditionnel."),
                        StudyCard("Ça me ferait vraiment plaisir de te revoir.", "It would really make me happy to see you again.", "/sa mə fə.ʁɛ plɛ.ziʁ/", "Polite warm invitation."),
                        StudyCard("Nous préférerions reporter le rendez-vous à mardi.", "We would prefer to move the appointment to Tuesday.", "/pʁe.fe.ʁə.ʁjɔ̃/", "Notice both é/è and -rions ending."),
                        StudyCard("Félicitations : vous maîtrisez le présent, le passé, le futur et la politesse A2 !", "Congratulations: you command present, past, future, and A2 politeness!", "/fe.li.si.ta.sjɔ̃/", "Pass Unit 10 Revision to unlock CEFR B1 / NCLC 5–6!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u4_l5_q1", QuestionKind.FILL_BLANK, "Build Conditionnel Présent (future stem + imparfait ending): « ___ -vous ouvrir la porte ? » (pouvoir)", null, listOf("Pourriez", "Pouvez", "Pourrez", "Pouviez"), 0, "Future stem pourr- + -iez = Pourriez-vous!"),
                        AssessmentQuestion("a2_u4_l5_q2", QuestionKind.FILL_BLANK, "Give gentle advice: « Vous ___ boire plus d'eau pendant le vol. » (should)", null, listOf("devriez", "devez", "devrez", "deviez"), 0, "Devoir in conditional (devr- + -iez) = should/ought to."),
                        AssessmentQuestion("a2_u4_l5_q3", QuestionKind.LISTENING_CHOICE, "Listen to the polite hotel call:", "Auriez-vous une chambre calme donnant sur le jardin pour ce week-end ?", listOf("Would you happen to have a quiet garden-view room this weekend?", "I demand a refund right now.", "Breakfast starts at 7.", "My room key isn't working."), 0, "Auriez-vous = Would you have (polite avoir conditional)."),
                        AssessmentQuestion("a2_u4_l5_q4", QuestionKind.FILL_BLANK, "Hypothetical advice formula: « À ta place, je ___ ce cours de français ! » (suivre)", null, listOf("suivrais", "suis", "suivrai", "suivais"), 0, "À ta place + conditionnel (suivr- + -ais)."),
                        AssessmentQuestion("a2_u4_l5_q5", QuestionKind.FILL_BLANK, "Polite wish (nous): « Nous ___ goûter les spécialités locales. » (aimer)", null, listOf("aimerions", "aimions", "aimerons", "aimons"), 0, "Aimer conditional nous = aimerions."),
                        AssessmentQuestion("a2_u4_l5_q6", QuestionKind.MULTIPLE_CHOICE, "Which sentence politely offers a warm suggestion?", null, listOf("On pourrait aller au théâtre vendredi ?", "On allait au théâtre vendredi.", "Allez au théâtre !", "Vous devez au théâtre."), 0, "On pourrait... = Could we / How about we...?"),
                        AssessmentQuestion("a2_u4_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to Claire:", "Ça me ferait plaisir de t'aider à préparer ton entretien demain.", listOf("She'd be happy to help you prepare for tomorrow's interview.", "She cancelled tomorrow's interview.", "She wants to borrow your notes.", "She passed her exam last week."), 0, "Ça me ferait plaisir = It would please me."),
                        AssessmentQuestion("a2_u4_l5_q8", QuestionKind.MULTIPLE_CHOICE, "How is Conditionnel Présent ALWAYS formed?", null, listOf("Future stem + imparfait endings (-ais, -ais, -ait, -ions, -iez, -aient)", "Present nous stem + future endings", "Avoir + past participle", "Infinitive + -é"), 0, "Future stem + Imparfait ending builds Conditionnel for 100% of verbs!")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a2_u4_rev_1", QuestionKind.FILL_BLANK, "Future after quand: « Dès que je ___ à Paris, je t'appellerai. » (arriver)", null, listOf("arriverai", "arrive", "arrivais", "suis arrivé"), 0, "Dès que + future action uses futur simple."),
                AssessmentQuestion("a2_u4_rev_2", QuestionKind.MULTIPLE_CHOICE, "Admin doc needed for nearly every French contract or bank account:", null, listOf("Un justificatif de domicile", "Une entrée du jour", "Une cuisson à point", "Un covoiturage"), 0, "Justificatif de domicile = proof of address."),
                AssessmentQuestion("a2_u4_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the polite call:", "Pourriez-vous m'indiquer si votre restaurant propose des plats faits maison sans gluten ?", listOf("Politely asks if the restaurant offers homemade gluten-free dishes.", "Complains about cold food.", "Books a taxi to the station.", "Asks for steak cooked rare."), 0, "Pourriez-vous + faits maison."),
                AssessmentQuestion("a2_u4_rev_4", QuestionKind.FILL_BLANK, "Polite advice: « Tu ___ trier les bouteilles en verre, c'est meilleur pour la planète ! »", null, listOf("devrais", "dois à", "auras", "es"), 0, "Devoir in conditional = should."),
                AssessmentQuestion("a2_u4_rev_5", QuestionKind.FILL_BLANK, "Irregular future double-R: « Demain, nous ___ le directeur. » (voir)", null, listOf("verrons", "voirons", "voyions", "verons"), 0, "Voir future → verrons."),
                AssessmentQuestion("a2_u4_rev_6", QuestionKind.MULTIPLE_CHOICE, "On a French menu, « l'entrée » is:", null, listOf("The first-course appetizer / starter", "The main course", "The complimentary water", "The exit door"), 0, "Entrée = starter; plat = main."),
                AssessmentQuestion("a2_u4_rev_7", QuestionKind.FILL_BLANK, "Turn off lights to save power: « ___ la lumière en partant ! »", null, listOf("Éteignez", "Allumez", "Triez", "Virez"), 0, "Éteindre = switch off."),
                AssessmentQuestion("a2_u4_rev_8", QuestionKind.FILL_BLANK, "Formula: « À votre place, je ___ cette offre sans hésiter. » (accepter)", null, listOf("accepterais", "accepterai", "accepte", "ai accepté"), 0, "À votre place + conditionnel présent.")
            )
        )
    )
}
