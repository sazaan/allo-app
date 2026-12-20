package com.example.data

import com.example.model.CefrLevel
import com.example.model.CulturalNote
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit

object CulturalNotesCatalog {

    const val CAT_ETIQUETTE = "Etiquette & Daily Life"
    const val CAT_GASTRONOMY = "Gastronomy & Traditions"
    const val CAT_SOCIETY = "Society & Institutions"
    const val CAT_FRANCOPHONIE = "La Francophonie"

    val categories: List<String> = listOf(
        CAT_ETIQUETTE,
        CAT_GASTRONOMY,
        CAT_SOCIETY,
        CAT_FRANCOPHONIE
    )

    val allNotes: List<CulturalNote> = listOf(
        // A1 (Units 1–6)
        CulturalNote(
            id = "cult_a1_bonjour_vous",
            title = "The Golden Rule of « Bonjour » & Vous",
            cefr = CefrLevel.A1,
            category = CAT_ETIQUETTE,
            region = "France & Paris",
            summary = "In France, entering a small shop, café, or elevator without saying « Bonjour » feels abrupt—even rude. Shopkeepers expect « Bonjour, monsieur / madame » before any question, and « vous » remains standard with strangers.",
            etiquetteTip = "Do: Greet with « Bonjour » first, then ask. Avoid: Jumping straight to « Un café, s'il vous plaît » or using « tu » with staff.",
            frenchPhrase = "Bonjour madame, je voudrais un café crème, s'il vous plaît.",
            ipa = "/bɔ̃.ʒuʁ ma.dam ʒə vu.dʁɛ œ̃ ka.fe kʁɛm s‿il vu plɛ/",
            englishMeaning = "Hello ma'am, I would like a coffee with steamed milk, please.",
            linkedUnitIds = listOf("a1_u1")
        ),
        CulturalNote(
            id = "cult_a1_tutoiement_bise",
            title = "« Tu » vs « Vous » & La Bise",
            cefr = CefrLevel.A1,
            category = CAT_ETIQUETTE,
            region = "Monde Francophone",
            summary = "Navigating « tu » and « vous » marks social boundaries: « vous » signals respect with elders, officials, and new contacts, while « On se tutoie ? » invites closeness. Among friends, greetings often feature « la bise » (2 to 4 air kisses depending on the region).",
            etiquetteTip = "Do: Start with « vous » until invited to switch. Avoid: Guessing the number of cheek kisses—follow your host's lead!",
            frenchPhrase = "Enchanté de faire votre connaissance — on peut se tutoyer ?",
            ipa = "/ɑ̃.ʃɑ̃.te də fɛʁ vɔtʁ kɔ.nɛ.sɑ̃s — ɔ̃ pø sə ty.twa.je/",
            englishMeaning = "Delighted to meet you — may we use 'tu' with each other?",
            linkedUnitIds = listOf("a1_u2")
        ),
        CulturalNote(
            id = "cult_a1_boulangerie_table",
            title = "Boulangerie Etiquette & « L'addition »",
            cefr = CefrLevel.A1,
            category = CAT_GASTRONOMY,
            region = "France",
            summary = "A French « boulangerie » bakes bread fresh on-site under protected law—not every bread shop qualifies. At restaurants, servers never rush you with the check; you must signal politely and ask for « l'addition ». Service is already included (« service compris »).",
            etiquetteTip = "Do: Ask for « une baguette de tradition » for artisanal quality. Avoid: Leaving US-style 20% tips—a few euros for great service is appreciated.",
            frenchPhrase = "Excusez-moi, l'addition s'il vous plaît — c'était délicieux !",
            ipa = "/ɛk.sky.ze.mwa la.di.sjɔ̃ s‿il vu plɛ — se.tɛ de.li.sjø/",
            englishMeaning = "Excuse me, the bill please — it was delicious!",
            linkedUnitIds = listOf("a1_u3")
        ),
        CulturalNote(
            id = "cult_a1_commerces_fermeture",
            title = "Opening Hours & Local Market Culture",
            cefr = CefrLevel.A1,
            category = CAT_ETIQUETTE,
            region = "France & Belgique",
            summary = "Outside major tourist hubs, independent shops and pharmacies often close for a midday lunch break (12h30–14h) and remain closed on Sundays or Mondays. Neighborhood open-air markets (« le marché ») thrive on weekend mornings, and vendors choose ripe produce for you.",
            etiquetteTip = "Do: Bring your own tote bag (« un cabas ») and let the grocer pick fruit (« pour ce soir »). Avoid: Squeezing market produce directly without asking.",
            frenchPhrase = "Je prends deux tomates bien mûres pour ce soir, merci beaucoup.",
            ipa = "/ʒə pʁɑ̃ dø tɔ.mat bjɛ̃ myʁ puʁ sə swaʁ mɛʁ.si bo.ku/",
            englishMeaning = "I'll take two ripe tomatoes for tonight, thank you very much.",
            linkedUnitIds = listOf("a1_u4")
        ),
        CulturalNote(
            id = "cult_a1_transport_navigo",
            title = "Metro Etiquette & Polite Transit",
            cefr = CefrLevel.A1,
            category = CAT_ETIQUETTE,
            region = "Paris & Lyon",
            summary = "Public transit is deeply woven into daily life, from Paris metro lines to TGV high-speed trains. Folding jump seats (« les strapontins ») must stay folded up during rush hour, and speaking quietly on trains is an unwritten rule.",
            etiquetteTip = "Do: Say « Pardon ! » when squeezing past passengers and give up seats marked « Priorité ». Avoid: Eating hot smelly food or taking calls on speakerphone.",
            frenchPhrase = "Pardon, vous descendez à la prochaine station ?",
            ipa = "/paʁ.dɔ̃ vu de.sɑ̃.de a la pʁɔ.ʃɛn sta.sjɔ̃/",
            englishMeaning = "Excuse me, are you getting off at the next stop?",
            linkedUnitIds = listOf("a1_u5")
        ),
        CulturalNote(
            id = "cult_a1_pharmacie_sante",
            title = "The Green Cross Pharmacy & Carte Vitale",
            cefr = CefrLevel.A1,
            category = CAT_SOCIETY,
            region = "France",
            summary = "In France, the flashing green neon cross marks a « pharmacie »—licensed pharmacists diagnose minor ailments and prescribe over-the-counter remedies directly behind the counter. Residents swipe the green « Carte Vitale » for national health reimbursement.",
            etiquetteTip = "Do: Describe symptoms directly to the pharmacist for fast advice. Avoid: Looking for painkillers in supermarkets—medications are only sold in pharmacies.",
            frenchPhrase = "Bonjour, j'ai mal à la gorge depuis hier, que me conseillez-vous ?",
            ipa = "/bɔ̃.ʒuʁ ʒe mal a la ɡɔʁʒ də.pɥi jɛʁ kə mə kɔ̃.sɛ.je vu/",
            englishMeaning = "Hello, I have had a sore throat since yesterday; what do you recommend?",
            linkedUnitIds = listOf("a1_u6")
        ),

        // A2 (Units 7–10)
        CulturalNote(
            id = "cult_a2_apero_convivialite",
            title = "L'Apéro & French Hospitality",
            cefr = CefrLevel.A2,
            category = CAT_GASTRONOMY,
            region = "France",
            summary = "« Prendre l'apéro » before dinner is a cherished ritual combining light drinks, olives, or charcuterie with unhurried conversation. Guests invited to dinner usually arrive 10–15 minutes late (« le quart d'heure de politesse ») and bring wine, chocolates, or pastries.",
            etiquetteTip = "Do: Wait for « Santé ! » while making eye contact before sipping. Avoid: Crossing arms while clinking glasses or arriving 15 minutes early.",
            frenchPhrase = "À la vôtre ! Merci infiniment pour cette belle invitation.",
            ipa = "/a la votʁ mɛʁ.si ɛ̃.fi.ni.mɑ̃ puʁ sɛt bɛl ɛ̃.vi.ta.sjɔ̃/",
            englishMeaning = "Cheers! Thank you so much for this lovely invitation.",
            linkedUnitIds = listOf("a2_u1")
        ),
        CulturalNote(
            id = "cult_a2_quebec_francais",
            title = "Bonjour-Hi & Québécois Warmth",
            cefr = CefrLevel.A2,
            category = CAT_FRANCOPHONIE,
            region = "Québec & Canada",
            summary = "In Québec, « tu » is used far more warmly and quickly in cafés and shops than in Paris. Meals follow traditional names: « déjeuner » (breakfast), « dîner » (lunch), and « souper » (dinner)—one shift earlier than France!",
            etiquetteTip = "Do: Expect friendly « Bienvenue ! » instead of « De rien » after saying merci. Avoid: Confusing « déjeuner » (7 AM in Montréal vs 12 PM in Paris).",
            frenchPhrase = "Allô ! On se prend un café pour le déjeuner avant le travail ?",
            ipa = "/a.lo ɔ̃ sə pʁɑ̃ œ̃ ka.fe puʁ lə de.ʒœ.ne a.vɑ̃ lə tʁa.vaj/",
            englishMeaning = "Hi! Shall we grab a coffee for breakfast before work?",
            linkedUnitIds = listOf("a2_u2")
        ),
        CulturalNote(
            id = "cult_a2_logement_dossier",
            title = "Renting an Apartment & « Le Dossier »",
            cefr = CefrLevel.A2,
            category = CAT_SOCIETY,
            region = "France & Paris",
            summary = "Renting in French cities revolves around a complete paperwork bundle (« le dossier de location ») containing ID, tax notice, payslips, and a « garant » (guarantor). Note that French floor numbering starts at « rez-de-chaussée » (ground floor = 0) before « 1er étage ».",
            etiquetteTip = "Do: Prepare digital PDFs of your dossier before apartment viewings. Avoid: Going to the wrong floor—French « 1er étage » is the American second floor!",
            frenchPhrase = "Voici mon dossier complet ; l'appartement se situe bien au deuxième étage ?",
            ipa = "/vwa.si mɔ̃ do.sje kɔ̃.plɛ la.paʁ.tə.mɑ̃ sə si.ty bjɛ̃ o dø.zjɛm e.taʒ/",
            englishMeaning = "Here is my complete rental file; is the apartment indeed on the second floor (3rd US)?",
            linkedUnitIds = listOf("a2_u3")
        ),
        CulturalNote(
            id = "cult_a2_services_la_poste",
            title = "La Poste, Récépissé & Official Letters",
            cefr = CefrLevel.A2,
            category = CAT_SOCIETY,
            region = "France",
            summary = "French administration prizes written paper trails. Canceling a lease, telecom contract, or gym membership legally requires a « lettre recommandée avec accusé de réception » (LRAR)—certified mail with signed delivery proof.",
            etiquetteTip = "Do: Keep every « récépissé » (official receipt) safely filed. Avoid: Relying on a casual phone call or email to cancel official contracts.",
            frenchPhrase = "Je souhaite envoyer ce courrier en recommandé avec accusé de réception.",
            ipa = "/ʒə swɛt ɑ̃.vwa.je sə ku.ʁje ɑ̃ ʁə.kɔ.mɑ̃.de a.vɛk a.ky.ze də ʁe.sɛp.sjɔ̃/",
            englishMeaning = "I would like to send this letter by registered mail with return receipt.",
            linkedUnitIds = listOf("a2_u4")
        ),

        // B1 (Units 11–14)
        CulturalNote(
            id = "cult_b1_raler_conversation",
            title = "The Art of Debate & « Râler »",
            cefr = CefrLevel.B1,
            category = CAT_ETIQUETTE,
            region = "France",
            summary = "Friendly disagreement over dinner is considered intellectual engagement, not personal hostility! French speakers value weighing pros and cons (« d'un côté... de l'autre ») and enjoy playful complaining (« râler ») about weather, transit, or politics as social bonding.",
            etiquetteTip = "Do: Soften disagreements with « Certes, mais... » or « Il n'empêche que... ». Avoid: Taking sharp debate personally or relying only on vague compliments.",
            frenchPhrase = "Je comprends votre point de vue ; cela dit, il faudrait nuancer ce constat.",
            ipa = "/ʒə kɔ̃.pʁɑ̃ vɔtʁ pwɛ̃ də vy sə.la di il fo.dʁɛ nɥɑ̃.se sə kɔ̃s.ta/",
            englishMeaning = "I understand your viewpoint; that said, we should add nuance to that observation.",
            linkedUnitIds = listOf("b1_u1")
        ),
        CulturalNote(
            id = "cult_b1_suisse_belgique",
            title = "Belgian & Swiss French: Septante, Nonante & Savoir",
            cefr = CefrLevel.B1,
            category = CAT_FRANCOPHONIE,
            region = "Belgique & Suisse",
            summary = "Belgium and Switzerland simplify French numbers cleanly: « septante » (70), « huitante » in western Switzerland (80), and « nonante » (90). In Belgium, « savoir » often replaces « pouvoir » (« Tu sais m'aider ? ») and « s'il vous plaît » accompanies handing something to someone.",
            etiquetteTip = "Do: Recognize « septante/nonante » effortlessly in TEF/TCF audio tracks. Avoid: Correcting Swiss or Belgian speakers—their forms are standard and logical!",
            frenchPhrase = "S'il vous plaît, vous savez me prêter septante francs jusqu'à demain ?",
            ipa = "/s‿il vu plɛ vu sa.ve mə pʁɛ.te sɛp.tɑ̃t fʁɑ̃ ʒys.k‿a də.mɛ̃/",
            englishMeaning = "Here you go / Please, could you lend me seventy francs until tomorrow?",
            linkedUnitIds = listOf("b1_u2")
        ),
        CulturalNote(
            id = "cult_b1_travail_cdi_rtt",
            title = "French Workplace Culture: CDI, Pause Déjeuner & RTT",
            cefr = CefrLevel.B1,
            category = CAT_SOCIETY,
            region = "France",
            summary = "Work life centers on the coveted « CDI » (permanent contract), statutory 35-hour workweeks with compensatory days off (« RTT »), and a protected lunch hour away from screens. Emails begin formally with « Bonjour Madame/Monsieur » and end with « Bien cordialement ».",
            etiquetteTip = "Do: Respect the « droit à la déconnexion » after office hours. Avoid: Eating lunch alone at your keyboard or skipping greetings in emails.",
            frenchPhrase = "Bonjour Claire, je vous transmets le compte-rendu. Bien cordialement.",
            ipa = "/bɔ̃.ʒuʁ klɛʁ ʒə vu tʁɑ̃s.mɛ lə kɔ̃t.ʁɑ̃.dy bjɛ̃ kɔʁ.djal.mɑ̃/",
            englishMeaning = "Hello Claire, I am sending you the meeting minutes. Kind regards.",
            linkedUnitIds = listOf("b1_u3")
        ),
        CulturalNote(
            id = "cult_b1_patrimoine_festival",
            title = "Patrimoine, Fête de la Musique & Cinema",
            cefr = CefrLevel.B1,
            category = CAT_GASTRONOMY,
            region = "France & Francophonie",
            summary = "Culture is treated as a public right: every June 21 brings free street concerts for « la Fête de la Musique », while September's « Journées du Patrimoine » open presidential palaces and historic monuments for free. Cinema (« le septième art ») enjoys strong public support.",
            etiquetteTip = "Do: Explore free museum Sundays (first Sunday of the month in many cities). Avoid: Assuming cultural outings are luxury-only—municipal discounts abound.",
            frenchPhrase = "Nous profitons des Journées du Patrimoine pour visiter l'Hôtel de Ville.",
            ipa = "/nu pʁɔ.fi.tɔ̃ de ʒuʁ.ne dy pa.tʁi.mwan puʁ vi.zi.te lo.tɛl də vil/",
            englishMeaning = "We are taking advantage of Heritage Days to tour City Hall.",
            linkedUnitIds = listOf("b1_u4")
        ),

        // B2 (Units 15–18)
        CulturalNote(
            id = "cult_b2_epistolaire_formules",
            title = "The Sacred Rules of French Formal Letters",
            cefr = CefrLevel.B2,
            category = CAT_ETIQUETTE,
            region = "France & Administration",
            summary = "Writing to a mayor, landlord, or university dean (TEF Section A/B) follows ritualized brackets: open with « Madame la Maire, » or « Monsieur le Directeur, », state facts calmly with « Je me permets de solliciter... », and close with « Veuillez agréer, Madame, mes salutations distinguées. »",
            etiquetteTip = "Do: Match your closing salutation exactly to your opening (« Madame » / « Monsieur »). Avoid: Closing formal letters with « Merci d'avance » or « Cordialement ».",
            frenchPhrase = "Je vous prie d'agréer, Madame la Directrice, l'expression de mes salutations distinguées.",
            ipa = "/ʒə vu pʁi da.ɡʁe.e ma.dam la di.ʁɛk.tʁis lɛk.spʁe.sjɔ̃ də me sa.ly.ta.sjɔ̃ dis.tɛ̃.ɡe/",
            englishMeaning = "Please accept, Madam Director, the expression of my distinguished regards.",
            linkedUnitIds = listOf("b2_u1")
        ),
        CulturalNote(
            id = "cult_b2_presse_medias",
            title = "Reading the French Press & Editorial Neutrality",
            cefr = CefrLevel.B2,
            category = CAT_SOCIETY,
            region = "France & Francophonie",
            summary = "Quality dailies like « Le Monde », « Le Figaro », « Libération », or « La Presse » (Montréal) use the « conditionnel journalistique » (« le ministre aurait annoncé... ») whenever information is unverified. « Faits divers » cover local human-interest and crime stories.",
            etiquetteTip = "Do: Spot the conditional tense to distinguish rumor from confirmed fact on TCF/TEF reading passages. Avoid: Translating « un fait divers » literally.",
            frenchPhrase = "D'après le quotidien régional, la mairie envisagerait de piétonniser le centre.",
            ipa = "/da.pʁɛ lə kɔ.ti.djɛ̃ ʁe.ʒjɔ.nal la mɛ.ʁi ɑ̃.vi.zaʒ.ʁɛ də pje.tɔ.ni.ze lə sɑ̃tʁ/",
            englishMeaning = "According to the regional daily, the city hall is reportedly considering pedestrianizing downtown.",
            linkedUnitIds = listOf("b2_u2")
        ),
        CulturalNote(
            id = "cult_b2_laicite_republique",
            title = "Laïcité & Republican Values",
            cefr = CefrLevel.B2,
            category = CAT_SOCIETY,
            region = "France",
            summary = "Essential for French naturalization interviews and B2–C1 debates, « la laïcité » (1905 law) guarantees freedom of conscience while keeping public schools and state institutions strictly neutral toward all religions. It sits alongside « Liberté, Égalité, Fraternité ».",
            etiquetteTip = "Do: Frame « laïcité » positively as state neutrality protecting equal freedom of belief. Avoid: Confusing it with hostility toward personal faith.",
            frenchPhrase = "La laïcité garantit la neutralité de l'État tout en protégeant la liberté de conscience.",
            ipa = "/la la.i.si.te ɡa.ʁɑ̃.ti la nø.tʁa.li.te də le.ta tu.t‿ɑ̃ pʁɔ.te.ʒɑ̃ la li.bɛʁ.te də kɔ̃.sjɑ̃s/",
            englishMeaning = "Secularism guarantees the neutrality of the State while protecting freedom of conscience.",
            linkedUnitIds = listOf("b2_u3")
        ),
        CulturalNote(
            id = "cult_b2_gastronomie_unesco",
            title = "Le Repas Gastronomique & Terroir",
            cefr = CefrLevel.B2,
            category = CAT_GASTRONOMY,
            region = "France",
            summary = "Inscribed by UNESCO as intangible cultural heritage, the French festive meal follows a deliberate arc: aperitif, starter (« entrée »), main course (« plat »), cheese course *before* dessert, and coffee *after* dessert (never during!). Labels like « AOP » protect regional terroir.",
            etiquetteTip = "Do: Keep hands visible (wrists resting lightly on the table edge) and slice cheese along the grain rather than cutting off the tip.",
            frenchPhrase = "Ce fromage bénéficie d'une appellation d'origine protégée, reflet de son terroir.",
            ipa = "/sə fʁɔ.maʒ be.ne.fi.si dyn a.pɛ.la.sjɔ̃ dɔ.ʁi.ʒin pʁɔ.te.ʒe ʁə.flɛ də sɔ̃ tɛ.ʁwaʁ/",
            englishMeaning = "This cheese carries a Protected Designation of Origin label, reflecting its local terroir.",
            linkedUnitIds = listOf("b2_u4")
        ),

        // C1 (Units 19–22)
        CulturalNote(
            id = "cult_c1_dissertation_dialectique",
            title = "The Sacred Three-Part French Structure (Thèse–Antithèse–Synthèse)",
            cefr = CefrLevel.C1,
            category = CAT_SOCIETY,
            region = "Monde Académique Francophone",
            summary = "From lycée essays to DALF C1 synthesis and École Nationale reports, French analytical thought avoids blunt one-sided claims. Instead, it follows a disciplined dialectic: state the apparent thesis, examine counter-arguments, and resolve tension in a nuanced synthesis.",
            etiquetteTip = "Do: Announce your progression clearly (« Dans un premier temps... Toutefois... In fine... »). Avoid: Dropping your strongest point right into the intro without framing.",
            frenchPhrase = "Toutefois, dépasser cette opposition binaire permet d'esquisser une synthèse plus féconde.",
            ipa = "/tut.fwa de.pa.se sɛt ɔ.pɔ.zi.sjɔ̃ bi.nɛʁ pɛʁ.mɛ dɛs.ki.se yn sɛ̃.tɛz ply fe.kɔ̃d/",
            englishMeaning = "However, moving beyond this binary opposition lets us sketch a more fruitful synthesis.",
            linkedUnitIds = listOf("c1_u1")
        ),
        CulturalNote(
            id = "cult_c1_litote_diplomatie",
            title = "Understatement, Litote & Diplomatic Politeness",
            cefr = CefrLevel.C1,
            category = CAT_ETIQUETTE,
            region = "France & Genève",
            summary = "Educated French thrives on « la litote »—saying less to mean more, famously exemplified by « Ce n'est pas mal » (quite good!) or « Ce projet n'est pas sans susciter quelques réserves » (there is serious opposition). Mastering understatement signals C1–C2 cultural fluency.",
            etiquetteTip = "Do: Read diplomatic negatives attentively in C1/C2 listening exams—« peu convaincant » often means deeply flawed. Avoid: Overusing hyperbolic superlatives.",
            frenchPhrase = "Cette proposition ne manque pas d'intérêt, bien qu'elle appelle quelques réserves.",
            ipa = "/sɛt pʁɔ.pɔ.zi.sjɔ̃ nə mɑ̃k pɑ dɛ̃.te.ʁɛ bjɛ̃ kɛl a.pɛl kɛl.kə ʁe.zɛʁv/",
            englishMeaning = "This proposal is not without merit, though it invites several reservations.",
            linkedUnitIds = listOf("c1_u2")
        ),
        CulturalNote(
            id = "cult_c1_institutions_exception",
            title = "Droit Administratif, Grèves & Exception Culturelle",
            cefr = CefrLevel.C1,
            category = CAT_SOCIETY,
            region = "France & Union Européenne",
            summary = "French public life blends Roman-inspired codified law (« Code civil ») with fierce defense of public services (« les services publics ») and the « exception culturelle », which shields books (fixed book price law) and cinema from pure market forces. Strikes (« la grève ») are a constitutional right.",
            etiquetteTip = "Do: Distinguish « droit public » (state/administration) from « droit privé » in DALF C1 texts. Avoid: Treating civic protest solely as inconvenience—it carries historical legitimacy.",
            frenchPhrase = "La loi sur le prix unique du livre incarne l'exception culturelle à la française.",
            ipa = "/la lwa syʁ lə pʁi y.nik dy livʁ ɛ̃.kaʁn lɛk.sɛp.sjɔ̃ kyl.ty.ʁɛl a la fʁɑ̃.sɛz/",
            englishMeaning = "The fixed-book-price law embodies the French-style cultural exception.",
            linkedUnitIds = listOf("c1_u3")
        ),
        CulturalNote(
            id = "cult_c1_implicite_humour",
            title = "Second Degré, Irony & Reading Between the Lines",
            cefr = CefrLevel.C1,
            category = CAT_ETIQUETTE,
            region = "France & Belgique",
            summary = "« Le second degré »—deadpan irony delivered with a straight face—is central to French humor and media commentary. A speaker praising a bureaucratic maze as « d'une fluidité remarquable » is likely criticizing it sharply through antiphrasis.",
            etiquetteTip = "Do: Listen to intonation and modal adverbs (« certes », « évidemment », « soi-disant ») to catch irony in C1 listening passages.",
            frenchPhrase = "Prenez cette remarque au second degré : elle relève d'une fine ironie.",
            ipa = "/pʁə.ne sɛt ʁə.maʁk o sə.ɡɔ̃ də.ɡʁe ɛl ʁə.lɛv dyn fin i.ʁɔ.ni/",
            englishMeaning = "Take that remark tongue-in-cheek: it belongs to subtle irony.",
            linkedUnitIds = listOf("c1_u4")
        ),

        // C2 (Units 23–26)
        CulturalNote(
            id = "cult_c2_academie_ortographe",
            title = "L'Académie Française & Love of « La Belle Langue »",
            cefr = CefrLevel.C2,
            category = CAT_SOCIETY,
            region = "Paris & Francophonie",
            summary = "Founded in 1635 by Richelieu, « l'Académie française » guards linguistic norms, inspires public debates on neologisms (« courriel » vs « mail »), and coexists with Québec's dynamic OQLF. In France, impeccable spelling and « la dictée » remain markers of civic and literary pride.",
            etiquetteTip = "Do: Prefer French coinages like « courriel », « infox », and « télétravail » in DALF C2 essays while understanding Anglicisms in speech.",
            frenchPhrase = "Qu'il s'agisse de néologismes ou d'accords subtils, la précision lexicale demeure reine.",
            ipa = "/k‿il sa.ʒis də ne.ɔ.lɔ.ʒism u da.kɔʁ syp.til la pʁe.si.zjɔ̃ lɛk.si.kal də.mœʁ ʁɛn/",
            englishMeaning = "Whether dealing with neologisms or subtle agreements, lexical precision remains supreme.",
            linkedUnitIds = listOf("c2_u1")
        ),
        CulturalNote(
            id = "cult_c2_registres_verlan",
            title = "Code-Switching Registers: From Soutenu to Verlan",
            cefr = CefrLevel.C2,
            category = CAT_ETIQUETTE,
            region = "France Urbaine",
            summary = "Near-native C2 speakers glide effortlessly across three registers: « soutenu » (literary/ceremonial), « courant » (standard), and « familier »—including « le verlan », syllable-inversion street slang born in working-class suburbs (« fou » → « ouf », « femme » → « meuf », « bizarre » → « zarbi »).",
            etiquetteTip = "Do: Understand verlan in contemporary films and podcasts, while keeping it out of formal interviews or official writing!",
            frenchPhrase = "Ce film est complètement ouf, mais en soutenu on le dirait tout bonnement stupéfiant.",
            ipa = "/sə film ɛ kɔ̃.plɛt.mɑ̃ uf mɛ ɑ̃ sut.ny ɔ̃ lə di.ʁɛ tu bɔn.mɑ̃ sty.pe.fjɑ̃/",
            englishMeaning = "That film is totally wild ('ouf'), whereas in elevated register one would call it downright astonishing.",
            linkedUnitIds = listOf("c2_u2")
        ),
        CulturalNote(
            id = "cult_c2_afrique_maghreb",
            title = "Francophonie Vivante: West Africa & Maghreb",
            cefr = CefrLevel.C2,
            category = CAT_FRANCOPHONIE,
            region = "Sénégal, Côte d'Ivoire & Maghreb",
            summary = "Over half of the world's French speakers live in Africa—shaping French with vibrant proverbs, solidarity traditions like Senegalese « teranga » (sacred hospitality) and mutual « tontine » savings circles, and literary giants from Léopold Sédar Senghor to Tahar Ben Jelloun.",
            etiquetteTip = "Do: Celebrate lexical richness like « ambiancer », « cadeauter », and « goudron » alongside metropolitan equivalents.",
            frenchPhrase = "La teranga sénégalaise fait de l'accueil de l'hôte un devoir sacré et joyeux.",
            ipa = "/la te.ʁɑ̃.ɡa se.ne.ɡa.lɛz fɛ də la.kœj də lot œ̃ də.vwaʁ sa.kʁe e ʒwa.jø/",
            englishMeaning = "Senegalese teranga makes welcoming a guest a sacred and joyful duty.",
            linkedUnitIds = listOf("c2_u3")
        ),
        CulturalNote(
            id = "cult_c2_eloquence_oral",
            title = "Concours d'Éloquence & Bilingual Intellectual Poise",
            cefr = CefrLevel.C2,
            category = CAT_SOCIETY,
            region = "Monde Francophone",
            summary = "At the summit of DALF C2, French values « l'art oratoire »: rhythm, historical resonance, measured silence, and intellectual generosity toward opposing views. Universities and bar associations host celebrated « concours d'éloquence » celebrating style married to substance.",
            etiquetteTip = "Do: Pause briefly before key conclusions, vary cadence, and anchor abstract ideas with a concrete cultural reference.",
            frenchPhrase = "Au terme de cette réflexion, gardons-nous des certitudes hâtives pour privilégier la nuance.",
            ipa = "/o tɛʁm də sɛt ʁe.flɛk.sjɔ̃ ɡaʁ.dɔ̃.nu de sɛʁ.ti.tyd a.tiv puʁ pʁi.vi.le.ʒje la nɥɑ̃s/",
            englishMeaning = "At the close of this reflection, let us guard against hasty certainties in favor of nuance.",
            linkedUnitIds = listOf("c2_u4")
        )
    )

    fun noteForUnit(unitId: String): CulturalNote =
        allNotes.firstOrNull { unitId in it.linkedUnitIds }
            ?: allNotes.first()

    fun notesForLevel(cefr: CefrLevel?): List<CulturalNote> =
        if (cefr == null) allNotes else allNotes.filter { it.cefr == cefr }

    fun notesFiltered(cefr: CefrLevel?, category: String?): List<CulturalNote> =
        allNotes.filter { note ->
            (cefr == null || note.cefr == cefr) &&
                (category == null || note.category == category)
        }

    fun noteForLesson(lesson: CurriculumLesson, unit: CurriculumUnit?): CulturalNote {
        val sampleText = lesson.studyCards.take(3).joinToString(" ") { it.french }
        val text = "${lesson.title} ${lesson.subtitle} $sampleText".lowercase()
        val matched = when {
            "québec" in text || "cégep" in text || "magasinage" in text ->
                allNotes.find { it.id == "cult_a2_quebec_francais" }
            "suisse" in text || "belg" in text || "septante" in text ->
                allNotes.find { it.id == "cult_b1_suisse_belgique" }
            "afrique" in text || "maghreb" in text || "tontine" in text || "teranga" in text ->
                allNotes.find { it.id == "cult_c2_afrique_maghreb" }
            "verlan" in text || "argot" in text || "registre" in text ->
                allNotes.find { it.id == "cult_c2_registres_verlan" }
            "boulangerie" in text || "restaurant" in text || "commander" in text || "café" in text ->
                if (unit?.cefr == CefrLevel.A1) allNotes.find { it.id == "cult_a1_boulangerie_table" } else null
            "pharmacie" in text || "médecin" in text || "santé" in text ->
                allNotes.find { it.id == "cult_a1_pharmacie_sante" }
            "métro" in text || "direction" in text || "gare" in text || "itinéraire" in text ->
                allNotes.find { it.id == "cult_a1_transport_navigo" }
            "logement" in text || "appartement" in text || "bail" in text ->
                allNotes.find { it.id == "cult_a2_logement_dossier" }
            "travail" in text || "entretien" in text || "cv" in text || "télétravail" in text ->
                allNotes.find { it.id == "cult_b1_travail_cdi_rtt" }
            "presse" in text || "fait divers" in text || "média" in text ->
                allNotes.find { it.id == "cult_b2_presse_medias" }
            "laïcité" in text || "citoyen" in text || "droit" in text ->
                allNotes.find { it.id == "cult_b2_laicite_republique" }
            "gastronom" in text || "terroir" in text || "repas" in text ->
                allNotes.find { it.id == "cult_b2_gastronomie_unesco" }
            else -> null
        }
        return matched ?: unit?.let { noteForUnit(it.id) } ?: allNotes.first()
    }
}
