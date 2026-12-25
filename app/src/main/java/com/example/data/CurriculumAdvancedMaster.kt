package com.example.data

import com.example.model.CefrLevel
import com.example.model.GrammarPoint
import com.example.model.Lesson
import com.example.model.QuizQuestion
import com.example.model.QuizType
import com.example.model.SoundGuide
import com.example.model.VocabItem

internal object CurriculumAdvancedMaster {

    val lessons: List<Lesson> = listOf(
        // B2 - Lesson 7
        Lesson(
            id = "b2_phrasal_verbs",
            level = CefrLevel.B2,
            order = 7,
            titleEn = "Phrasal Verbs in Action",
            titleKu = "کردارە لێکدراوەکان لە ژیانی ڕۆژانەدا",
            subtitleEn = "Sound natural with everyday multi-word verbs",
            subtitleKu = "بە شێوەیەکی سروشتی قسە بکە بە بەکارهێنانی کردارە لێکدراوەکان",
            durationMinutes = 14,
            xpReward = 100,
            vocab = listOf(
                VocabItem(
                    id = "v_b2_1",
                    english = "Figure out",
                    sorani = "تێگەیشتن لێی / چارەسەر دۆزینەوە",
                    ipa = "/ˈfɪɡjər aʊt/",
                    soraniPhonetic = "فیگیەر ئاوت",
                    pronunciationTipEn = "Link the 'r' into 'out': 'fig-yer-out'.",
                    pronunciationTipKu = "پیتی 'r' ی کۆتایی figure ببەستەوە بە out وەک 'فیگیەر-ئاوت'.",
                    exampleEn = "It took an hour, but we finally figured out the bug.",
                    exampleKu = "کاتژمێرێکی خایاند، بەڵام لە کۆتاییدا کێشەکەمان دۆزییەوە و چارەسەرمان کرد.",
                    partOfSpeech = "Phrasal Verb"
                ),
                VocabItem(
                    id = "v_b2_2",
                    english = "Put off",
                    sorani = "دواخستن",
                    ipa = "/pʊt ɒf/",
                    soraniPhonetic = "پوت ئۆف",
                    pronunciationTipEn = "Aspirate the 'p' with a small puff of air, then link smoothly into 'off'.",
                    pronunciationTipKu = "پیتی P بە هێز و هەوا دەرببڕە (نەک ب) و بیکە بە 'پو-تۆف'.",
                    exampleEn = "Never put off today's practice until tomorrow.",
                    exampleKu = "هەرگیز ڕاهێنانی ئەمڕۆ مەخەرە سبەینێ.",
                    partOfSpeech = "Phrasal Verb"
                ),
                VocabItem(
                    id = "v_b2_3",
                    english = "Carry on",
                    sorani = "بەردەوام بوون",
                    ipa = "/ˈkæri ɒn/",
                    soraniPhonetic = "کاری ئۆن",
                    pronunciationTipEn = "Use a light 'y' glide between 'carry' and 'on': 'ka-ree-yon'.",
                    pronunciationTipKu = "لە نێوان carry و on دەنگێکی سووكی ی دروست دەبێت.",
                    exampleEn = "Even when English feels tough, carry on practicing!",
                    exampleKu = "تەنانەت کاتێک ئینگلیزی قورس دێتە بەرچاو، بەردەوام بە لە ڕاهێنان!",
                    partOfSpeech = "Phrasal Verb"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Separable vs. Inseparable Phrasal Verbs",
                    titleKu = "کردارە لێکدراوە جیاکراوە و جیا-نەکراوەکان",
                    explanationEn = "With separable phrasal verbs like 'put off', pronouns (it, them) MUST go in the middle: 'put it off', never 'put off it'.",
                    explanationKu = "لە کردارە جیاکراوەکانی وەک put off، جێناوی وەک it دەبێت بچێتە ناوەڕاست: put it off.",
                    pattern = "put the meeting off = put it off",
                    examples = listOf(
                        "Don't put it off any longer." to "چیتر دوای مەخە.",
                        "Let's figure it out together." to "با پێکەوە چارەسەری بدۆزینەوە."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_b2_1_1",
                    type = QuizType.FILL_BLANK,
                    promptEn = "Choose the natural phrasing: \"The task was hard, so don't ___.\"",
                    promptKu = "شێوازە دروستەکە هەڵبژێرە: \"ئەرکەکە قورس بوو، بۆیە دوای مەخە\"",
                    audioText = "The task was hard, so don't put it off.",
                    options = listOf("put off it", "put it off", "off put it", "put them off"),
                    correctIndex = 1,
                    explanationEn = "Pronoun objects like 'it' always sit between the verb and particle.",
                    explanationKu = "جێناوی 'it' هەمیشە دەکەوێتە نێوان کردارەکە و بەشەکەی تری."
                ),
                QuizQuestion(
                    id = "q_b2_1_2",
                    type = QuizType.MEANING_EN_TO_KU,
                    promptEn = "What does \"Figure out\" mean?",
                    promptKu = "واتای \"Figure out\" چییە؟",
                    audioText = "Figure out",
                    options = listOf("واز لێهێنان", "چارەسەر دۆزینەوە و تێگەیشتن", "دواخستن", "ڕێککەوتن"),
                    correctIndex = 1,
                    explanationEn = "'Figure out' means to solve a problem or understand something after thinking.",
                    explanationKu = "'Figure out' واتە دۆزینەوەی چارەسەر یان تێگەیشتن لە بابەتێک دوای بیرکردنەوە."
                )
            )
        ),

        // B2 - Lesson 8
        Lesson(
            id = "b2_debate_persuasion",
            level = CefrLevel.B2,
            order = 8,
            titleEn = "Debate, Opinions & Persuasion",
            titleKu = "گفتوگۆ، بیروڕا و ڕازیکردن",
            subtitleEn = "Agree, disagree politely & defend your viewpoint",
            subtitleKu = "بە ڕێزەوە ڕازی بە یان ناڕازی بە و بەرگری لە بیروڕات بکە",
            durationMinutes = 14,
            xpReward = 110,
            vocab = listOf(
                VocabItem(
                    id = "v_b2_4",
                    english = "Nevertheless",
                    sorani = "سەرەڕای ئەوەش / لەگەڵ ئەوەشدا",
                    ipa = "/ˌnevərðəˈles/",
                    soraniPhonetic = "نێڤەرذەلێس",
                    pronunciationTipEn = "Main stress is on the final syllable '-LESS'.",
                    pronunciationTipKu = "پەستانی سەرەکی لەسەر بڕگەی کۆتایی 'لێس'ـە.",
                    exampleEn = "The exam was tough; nevertheless, she passed with honors.",
                    exampleKu = "تاقیکردنەوەکە سەخت بوو؛ لەگەڵ ئەوەشدا بە نمرەی باڵا دەرچوو.",
                    partOfSpeech = "Connector"
                ),
                VocabItem(
                    id = "v_b2_5",
                    english = "I see your point, however...",
                    sorani = "لە خاڵەکەت تێدەگەم، بەڵام...",
                    ipa = "/aɪ siː jɔːr pɔɪnt haʊˈevər/",
                    soraniPhonetic = "ئای سی یۆر پۆینت هاوئێڤەر",
                    pronunciationTipEn = "Pause slightly after 'point' to sound calm and persuasive.",
                    pronunciationTipKu = "وەستانێکی کورت دوای 'point' بکە تا قسەکەت ئارام و قەناعەتپێکەر بێت.",
                    exampleEn = "I see your point, however, the budget is limited.",
                    exampleKu = "لە بۆچوونەکەت تێدەگەم، بەڵام بودجەکە سنووردارە.",
                    partOfSpeech = "Discourse"
                ),
                VocabItem(
                    id = "v_b2_6",
                    english = "Compelling argument",
                    sorani = "بەڵگەیەکی بەهێز و قەناعەتپێکەر",
                    ipa = "/kəmˈpelɪŋ ˈɑːrɡjumənt/",
                    soraniPhonetic = "کەمپێلینگ ئارگیومێنت",
                    pronunciationTipEn = "Stress 'PEL' in compelling and 'AR' in argument.",
                    pronunciationTipKu = "لە compelling پەستان لەسەر 'پێل' و لە argument لەسەر 'ئار'ـە.",
                    exampleEn = "The speaker presented a compelling argument for bilingual education.",
                    exampleKu = "قسەکەرەکە بەڵگەیەکی بەهێزی پێشکەش کرد بۆ خوێندنی دووزمانە.",
                    partOfSpeech = "Collocation"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Concession Clauses: Although vs. Despite",
                    titleKu = "ڕستەی پێچەوانە: Although بەرامبەر Despite",
                    explanationEn = "'Although' is followed by a full clause (Subject + Verb). 'Despite' is followed by a noun or -ing verb.",
                    explanationKu = "دوای 'Although' ڕستەیەکی تەواو دێت، بەڵام دوای 'Despite' ناو یان کرداری -ing دێت.",
                    pattern = "Although it rained... | Despite the rain...",
                    examples = listOf(
                        "Although he was tired, he kept studying." to "هەرچەندە ماندوو بوو، بەڵام بەردەوام بوو لە خوێندن.",
                        "Despite the difficulty, we succeeded." to "سەرەڕای سەختییەکە، سەرکەوتین."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_b2_2_1",
                    type = QuizType.FILL_BLANK,
                    promptEn = "Complete: \"___ the heavy traffic, we arrived on time.\"",
                    promptKu = "تەواوی بکە: \"سەرەڕای قەرەباڵغیی هاتوچۆ، لە کاتی خۆیدا گەیشتین\"",
                    audioText = "Despite the heavy traffic, we arrived on time.",
                    options = listOf("Although", "Despite", "However", "Because"),
                    correctIndex = 1,
                    explanationEn = "'the heavy traffic' is a noun phrase, so use 'Despite'.",
                    explanationKu = "'the heavy traffic' ناوە نەک ڕستەی تەواو، بۆیە 'Despite' بەکاردێت."
                ),
                QuizQuestion(
                    id = "q_b2_2_2",
                    type = QuizType.AUDIO_LISTEN,
                    promptEn = "Listen and select the transition word",
                    promptKu = "گوێ بگرە و وشەی گواستنەوەکە هەڵبژێرە",
                    audioText = "Nevertheless",
                    options = listOf("Furthermore", "Nevertheless", "Consequently", "Meanwhile"),
                    correctIndex = 1,
                    explanationEn = "'Nevertheless' introduces a surprising contrast.",
                    explanationKu = "'Nevertheless' بۆ دەرخستنی پێچەوانەیەکی چاوەڕواننەکراو بەکاردێت."
                )
            )
        ),

        // C1 - Lesson 9
        Lesson(
            id = "c1_idioms_fluency",
            level = CefrLevel.C1,
            order = 9,
            titleEn = "Idioms & Natural Fluency",
            titleKu = "ئیدیۆم و ڕەوانبێژیی سروشتی",
            subtitleEn = "Understand figurative expressions native speakers use",
            subtitleKu = "لە دەستەواژە ئیدیۆمییەکانی خاوەن زمان تێبگە",
            durationMinutes = 15,
            xpReward = 130,
            vocab = listOf(
                VocabItem(
                    id = "v_c1_1",
                    english = "Hit the nail on the head",
                    sorani = "ڕێک دەستنیشانکردنی ڕاستییەکە / پێکان لە خاڵی مەبەست",
                    ipa = "/hɪt ðə neɪl ɒn ðə hed/",
                    soraniPhonetic = "هیت ذە نێیڵ ئۆن ذە هێد",
                    pronunciationTipEn = "Use a crisp short /ɪ/ in 'hit' (not 'heet') and long /eɪ/ in 'nail'.",
                    pronunciationTipKu = "وشەی 'hit' کورتە (هیت)، وەک 'heat' درێژی مەکەرەوە.",
                    exampleEn = "You hit the nail on the head with that diagnosis.",
                    exampleKu = "بەو دەستنیشانکردنەت ڕێک پێکت لە مەبەستەکە.",
                    partOfSpeech = "Idiom"
                ),
                VocabItem(
                    id = "v_c1_2",
                    english = "Read between the lines",
                    sorani = "تێگەیشتن لە مانا شاراوەکە",
                    ipa = "/riːd bɪˈtwiːn ðə laɪnz/",
                    soraniPhonetic = "رید بیتوین ذە لاینز",
                    pronunciationTipEn = "Notice the final 's' in 'lines' vibrates as /z/.",
                    pronunciationTipKu = "پیتی 's' ی کۆتایی lines وەک 'ز' دەلەرێتەوە.",
                    exampleEn = "If you read between the lines, she is actually hesitant.",
                    exampleKu = "ئەگەر لە نێوان دێڕەکان بخوێنیتەوە، لە ڕاستیدا ئەو دوودڵە.",
                    partOfSpeech = "Idiom"
                ),
                VocabItem(
                    id = "v_c1_3",
                    english = "Go the extra mile",
                    sorani = "هەوڵێکی زیادە و دڵسۆزانە دان",
                    ipa = "/ɡoʊ ði ˈekstrə maɪl/",
                    soraniPhonetic = "گۆ ذی ئێکسترا مایڵ",
                    pronunciationTipEn = "'The' changes to 'thee' before a vowel sound like 'extra'.",
                    pronunciationTipKu = "وشەی 'the' پێش وشەیەکی دەنگدار وەک extra دەبێتە 'ذی'.",
                    exampleEn = "Great teachers always go the extra mile for their students.",
                    exampleKu = "مامۆستا باشەکان هەمیشە هەوڵێکی زیاتر دەدەن بۆ خوێندکارەکانیان.",
                    partOfSpeech = "Idiom"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Cleft Sentences for Emphasis",
                    titleKu = "ڕستەی جیاکراوە بۆ جەختکردنەوە",
                    explanationEn = "Use 'What + clause + is...' or 'It is X that...' to spotlight the most important piece of information.",
                    explanationKu = "بۆ جەختکردنەوە لەسەر بەشێکی گرنگی ڕستەکە، پێکهاتەی 'What ... is' یان 'It is ... that' بەکاربهێنە.",
                    pattern = "What matters most is consistency.",
                    examples = listOf(
                        "What helped me most was daily listening." to "ئەوەی زۆرترین یارمەتیدام گوێگرتنی ڕۆژانە بوو.",
                        "It was her patience that inspired us." to "ئارامگرتنی ئەو بوو کە هانی داین."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_c1_1_1",
                    type = QuizType.MEANING_EN_TO_KU,
                    promptEn = "What does \"Read between the lines\" mean?",
                    promptKu = "واتای ئیدیۆمی \"Read between the lines\" چییە؟",
                    audioText = "Read between the lines",
                    options = listOf("خوێندنەوەی خێرا", "تێگەیشتن لە مانا شاراوە و نەوتراوەکە", "نووسینی دەقی ئەکادیمی", "هەڵە چاککردنەوە"),
                    correctIndex = 1,
                    explanationEn = "It means detecting an implicit meaning that isn't stated directly.",
                    explanationKu = "واتە تێگەیشتن لەو مەبەستە شاراوەیەی کە بە ئاشکرا نەوتراوە."
                ),
                QuizQuestion(
                    id = "q_c1_1_2",
                    type = QuizType.FILL_BLANK,
                    promptEn = "Complete for emphasis: \"___ motivates learners is real progress.\"",
                    promptKu = "تەواوی بکە: \"ئەوەی فێرخوازان هان دەدات پێشکەوتنی ڕاستەقینەیە\"",
                    audioText = "What motivates learners is real progress.",
                    options = listOf("Which", "What", "That", "Who"),
                    correctIndex = 1,
                    explanationEn = "A 'What'-cleft sentence begins with 'What' (= the thing that).",
                    explanationKu = "ڕستەی جەختکردنەوە لێرەدا بە 'What' دەست پێ دەکات."
                )
            )
        ),

        // C1 - Lesson 10
        Lesson(
            id = "c1_nuance_diplomacy",
            level = CefrLevel.C1,
            order = 10,
            titleEn = "Nuance, Tone & Diplomacy",
            titleKu = "وردەکاری، ئاواز و دیپلۆماسی",
            subtitleEn = "Soften criticism & write polished professional English",
            subtitleKu = "ڕەخنە بە نەرمی دەرببڕە و ئینگلیزییەکی پیشەیی بنووسە",
            durationMinutes = 15,
            xpReward = 140,
            vocab = listOf(
                VocabItem(
                    id = "v_c1_4",
                    english = "Mitigate",
                    sorani = "سووککردن / کەمکردنەوەی کاریگەریی خراپ",
                    ipa = "/ˈmɪtɪɡeɪt/",
                    soraniPhonetic = "میتیگەیت",
                    pronunciationTipEn = "Keep the first syllable short /ɪ/ and stress it: MIT-i-gayt.",
                    pronunciationTipKu = "بڕگەی یەکەم کورتە و پەستان لەسەر 'میت'ـە.",
                    exampleEn = "Clear guidelines help mitigate misunderstandings.",
                    exampleKu = "ڕێنمایی ڕوون یارمەتیدەرە بۆ کەمکردنەوەی لێکتێنەگەیشتن.",
                    partOfSpeech = "Verb"
                ),
                VocabItem(
                    id = "v_c1_5",
                    english = "Pragmatic",
                    sorani = "کرداری / واقیعبینانە",
                    ipa = "/præɡˈmætɪk/",
                    soraniPhonetic = "پراگماتیک",
                    pronunciationTipEn = "Stress the second syllable 'MAT': prag-MAT-ik.",
                    pronunciationTipKu = "پەستان لەسەر بڕگەی دووەم 'مات'ـە.",
                    exampleEn = "We need a pragmatic solution we can launch this week.",
                    exampleKu = "پێویستمان بە چارەسەرێکی واقیعبینانەیە کە ئەم هەفتەیە جێبەجێی بکەین.",
                    partOfSpeech = "Adjective"
                ),
                VocabItem(
                    id = "v_c1_6",
                    english = "With all due respect",
                    sorani = "لەگەڵ هەموو ڕێزێکمدا",
                    ipa = "/wɪð ɔːl djuː rɪˈspekt/",
                    soraniPhonetic = "ویذ ئۆڵ دیوو ریسپێکت",
                    pronunciationTipEn = "Keep tone steady and warm; rising sharply makes it sound sarcastic.",
                    pronunciationTipKu = "ئاوازی دەنگت ئارام ڕابگرە تا بە تەواوی بەڕێز دەربکەوێت.",
                    exampleEn = "With all due respect, I believe another timeline is safer.",
                    exampleKu = "لەگەڵ هەموو ڕێزێکمدا، پێم وایە خشتەیەکی تر سەلامەتترە.",
                    partOfSpeech = "Diplomatic Phrase"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Hedging & Diplomatic Modals",
                    titleKu = "نەرمکردنی دەربڕین بە کردارە مۆداڵەکان",
                    explanationEn = "Use 'tend to', 'might appear', or 'could potentially' to present claims thoughtfully without sounding blunt.",
                    explanationKu = "بۆ دەربڕینی بیروڕا بە شێوەیەکی دیپلۆماسی و نەرم، 'tend to' یان 'might' بەکاربهێنە.",
                    pattern = "It might be worth considering...",
                    examples = listOf(
                        "It might be worth revisiting the first draft." to "لەوانەیە شایەنی ئەوە بێت جارێکی تر سەیری ڕەشنووسی یەکەم بکەینەوە.",
                        "This approach tends to yield better accuracy." to "ئەم شێوازە بە گشتی وردییەکی باشتر دەدات بەدەستەوە."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_c1_2_1",
                    type = QuizType.MEANING_KU_TO_EN,
                    promptEn = "Which formal verb means \"کەمکردنەوە و سووککردنی زیان\"?",
                    promptKu = "کام کردارە فەرمییە واتای \"کەمکردنەوە و سووککردنی کاریگەریی خراپ\" دەدات؟",
                    audioText = "Mitigate",
                    options = listOf("Exaggerate", "Mitigate", "Complicate", "Provoke"),
                    correctIndex = 1,
                    explanationEn = "'Mitigate' means to make something less severe, harmful, or painful.",
                    explanationKu = "'Mitigate' واتە سووککردن یان کەمکردنەوەی توندی کێشە یان زیانێک."
                ),
                QuizQuestion(
                    id = "q_c1_2_2",
                    type = QuizType.AUDIO_LISTEN,
                    promptEn = "Listen and choose the adjective meaning 'practical and realistic'",
                    promptKu = "گوێ بگرە و ئاوەڵناوەکە هەڵبژێرە کە واتای واقیعبینانە دەدات",
                    audioText = "Pragmatic",
                    options = listOf("Dramatic", "Pragmatic", "Erratic", "Dogmatic"),
                    correctIndex = 1,
                    explanationEn = "'Pragmatic' focuses on practical results rather than abstract theory.",
                    explanationKu = "'Pragmatic' جەخت دەکاتە سەر ئەنجامی کرداری و واقیعبینی."
                )
            )
        ),

        // C2 - Lesson 11
        Lesson(
            id = "c2_inversion_rhetoric",
            level = CefrLevel.C2,
            order = 11,
            titleEn = "Inversion & Complex Conditionals",
            titleKu = "پێچەوانەکردنەوە و مەرجی ئاڵۆز",
            subtitleEn = "Master literary syntax and hypothetical nuance",
            subtitleKu = "فێری ڕێزمانی ئەدەبی و ڕستەی مەرجیی بەرز ببە",
            durationMinutes = 16,
            xpReward = 160,
            vocab = listOf(
                VocabItem(
                    id = "v_c2_1",
                    english = "Ubiquitous",
                    sorani = "لە هەموو شوێنێک بوونی هەیە / بڵاو و باو",
                    ipa = "/juːˈbɪkwɪtəs/",
                    soraniPhonetic = "یوبیکویتەس",
                    pronunciationTipEn = "Starts with 'yoo', stress 'BIK': yoo-BIK-wi-tus.",
                    pronunciationTipKu = "بە 'یو' دەست پێ دەکات و پەستان لەسەر 'بیک'ـە.",
                    exampleEn = "Smartphones have become ubiquitous in modern classrooms.",
                    exampleKu = "مۆبایلە زیرەکەکان لە پۆلە مۆدێرنەکاندا لە هەموو شوێنێک بوونەتە شتێکی باو.",
                    partOfSpeech = "Adjective"
                ),
                VocabItem(
                    id = "v_c2_2",
                    english = "Ephemeral",
                    sorani = "کاتی / تەمەن کورت و تێپەڕ",
                    ipa = "/ɪˈfemərəl/",
                    soraniPhonetic = "ئیفێمەرەڵ",
                    pronunciationTipEn = "The 'ph' is pronounced /f/, and stress lands on 'FEM'.",
                    pronunciationTipKu = "پیتەکانی ph وەک 'ف' دەخوێندرێنەوە و پەستان لەسەر 'فێم'ـە.",
                    exampleEn = "Viral trends are often ephemeral, fading within days.",
                    exampleKu = "ترێندە بڵاوبووەکان زۆرجار کاتین و لە ماوەی چەند ڕۆژێکدا نامێنن.",
                    partOfSpeech = "Adjective"
                ),
                VocabItem(
                    id = "v_c2_3",
                    english = "Not only... but also",
                    sorani = "نەک تەنها... بەڵکو هەروەها",
                    ipa = "/nɒt ˈoʊnli ... bʌt ˈɔːlsoʊ/",
                    soraniPhonetic = "نۆت ئۆنلی ... بەت ئۆڵسۆ",
                    pronunciationTipEn = "Keep rising intonation before 'but also' to signal continuation.",
                    pronunciationTipKu = "لە کۆتایی بەشی یەکەمدا دەنگت کەمێک بەرز بکەرەوە تا گوێگر بزانێت ڕستەکە تەواو نەبووە.",
                    exampleEn = "Not only did she master English, but she also taught others.",
                    exampleKu = "ئەو نەک تەنها شارەزای ئینگلیزی بوو، بەڵکو فێری ئەوانی تریشی کرد.",
                    partOfSpeech = "Correlative Structure"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Negative Inversion (Seldom / Not only / Never)",
                    titleKu = "پێچەوانەکردنەوەی نەرێنی (Inversion)",
                    explanationEn = "When a negative adverb opens a sentence for dramatic effect, invert the auxiliary verb before the subject—just like a question.",
                    explanationKu = "کاتێک ڕستە بە وشەیەکی وەک Seldom یان Not only دەست پێ دەکات، کرداری یاریدەدەر پێش بکەر دێت.",
                    pattern = "Never have I seen... | Had I known...",
                    examples = listOf(
                        "Seldom have I heard such clear pronunciation." to "بە دەگمەن گوێم لە گۆکردنێکی ئەوەندە ڕوون بووە.",
                        "Had we left earlier, we would have caught the flight." to "ئەگەر زووتر بەرێکەوتباین، بە گەشتەکە دەگەیشتین."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_c2_1_1",
                    type = QuizType.FILL_BLANK,
                    promptEn = "Master inversion: \"Not only ___ the essay, but he also presented it fluently.\"",
                    promptKu = "پێکهاتەی ئەدەبی تەواو بکە: \"نەک تەنها وتارەکەی نووسی، بەڵکو بە ڕەوانی پێشکەشی کرد\"",
                    audioText = "Not only did he write the essay, but he also presented it fluently.",
                    options = listOf("he wrote", "did he write", "wrote he", "was he write"),
                    correctIndex = 1,
                    explanationEn = "After 'Not only' at the start of a clause, invert auxiliary 'did' before 'he'.",
                    explanationKu = "دوای 'Not only' لە سەرەتای ڕستەدا، کرداری یاریدەدەر 'did' دێتە پێش 'he'."
                ),
                QuizQuestion(
                    id = "q_c2_1_2",
                    type = QuizType.MEANING_EN_TO_KU,
                    promptEn = "Choose the Sorani meaning of \"Ephemeral\"",
                    promptKu = "واتای کوردی سۆرانی بۆ \"Ephemeral\" هەڵبژێرە",
                    audioText = "Ephemeral",
                    options = listOf("هەمیشەیی", "کاتی و تێپەڕ", "بەربڵاو لە هەموو شوێنێک", "ئاڵۆز و تەمومژاوی"),
                    correctIndex = 1,
                    explanationEn = "'Ephemeral' describes things that last for only a very brief time.",
                    explanationKu = "'Ephemeral' واتە شتێک کە تەمەنی کورتە و تەنها بۆ ماوەیەکی کاتی دەمێنێتەوە."
                )
            )
        ),

        // C2 - Lesson 12
        Lesson(
            id = "c2_mastery_precision",
            level = CefrLevel.C2,
            order = 12,
            titleEn = "Native-Like Subtlety & Precision",
            titleKu = "وردبینی و سروشتی بوون وەک خاوەن زمان",
            subtitleEn = "Distinguish near-synonyms and master eloquent phrasing",
            subtitleKu = "جیاوازی نێوان هاوواتا وردەکان بکە و بە ڕەوانی بنووسە",
            durationMinutes = 16,
            xpReward = 180,
            vocab = listOf(
                VocabItem(
                    id = "v_c2_4",
                    english = "Eloquent",
                    sorani = "ڕەوانبێژ / خاوەن دەربڕینی جوان و کاریگەر",
                    ipa = "/ˈeləkwənt/",
                    soraniPhonetic = "ئێلەکوەنت",
                    pronunciationTipEn = "Three clean syllables: EL-uh-kwunt. Stress the first syllable.",
                    pronunciationTipKu = "سێ بڕگەی ڕوونە و پەستان لەسەر بڕگەی یەکەم 'ئێل'ـە.",
                    exampleEn = "Her eloquent speech moved the entire audience.",
                    exampleKu = "وتارە ڕەوانبێژانەکەی کاریگەری لەسەر هەموو ئامادەبووان دروست کرد.",
                    partOfSpeech = "Adjective"
                ),
                VocabItem(
                    id = "v_c2_5",
                    english = "Ambiguous",
                    sorani = "ناڕوون / دوو مانا هەڵگر",
                    ipa = "/æmˈbɪɡjuəs/",
                    soraniPhonetic = "ئەمبیگیوئەس",
                    pronunciationTipEn = "Stress 'BIG': am-BIG-yoo-us.",
                    pronunciationTipKu = "پەستان بخەرە سەر 'بیگ' لە ناوەڕاستدا.",
                    exampleEn = "The contract wording was dangerously ambiguous.",
                    exampleKu = "دەقی گرێبەستەکە بە شێوەیەکی مەترسیدار ناڕوون بوو.",
                    partOfSpeech = "Adjective"
                ),
                VocabItem(
                    id = "v_c2_6",
                    english = "Quintessential",
                    sorani = "نمونەی باڵا و تەواو",
                    ipa = "/ˌkwɪntɪˈsenʃəl/",
                    soraniPhonetic = "کوینتیسێنشەڵ",
                    pronunciationTipEn = "Notice '-tial' sounds like 'shul', with primary stress on 'SEN'.",
                    pronunciationTipKu = "کۆتایی '-tial' وەک 'شەڵ' دەخوێندرێتەوە و پەستان لەسەر 'سێن'ـە.",
                    exampleEn = "Hospitality is a quintessential part of Kurdish culture.",
                    exampleKu = "میواندۆستی بەشێکی بنەڕەتی و نموونەی باڵای کەلتووری کوردییە.",
                    partOfSpeech = "Adjective"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Participle Clauses for Concise Style",
                    titleKu = "بەکارهێنانی Participle Clauses بۆ کورتبڕی",
                    explanationEn = "Replace wordy 'After she had finished...' or 'Because he knew...' with '-ing' or 'Having + V3' participle clauses.",
                    explanationKu = "بۆ دەربڕینی ئاست بەرز و کورتبڕ، لە جیاتی ڕستەی درێژ دەتوانیت 'Having + V3' یان کرداری '-ing' بەکاربهێنیت.",
                    pattern = "Having mastered the basics, she moved to C2.",
                    examples = listOf(
                        "Having studied both languages, he noticed subtle parallels." to "دوای خوێندنی هەردوو زمانەکە، هەستی بە هاوشێوە وردەکان کرد.",
                        "Exhausted by the debate, they adjourned until morning." to "بەهۆی ماندووبوون لە گفتوگۆکە، تا بەیانی دانیشتنەکەیان دواخست."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_c2_2_1",
                    type = QuizType.AUDIO_LISTEN,
                    promptEn = "Listen and select the C2 word you hear",
                    promptKu = "گوێ بگرە و وشە ئاست بەرزەکە هەڵبژێرە",
                    audioText = "Quintessential",
                    options = listOf("Confidential", "Quintessential", "Consequential", "Substantial"),
                    correctIndex = 1,
                    explanationEn = "'Quintessential' represents the most perfect or typical example of a quality.",
                    explanationKu = "'Quintessential' واتە باشترین و تەواوترین نموونەی شتێک."
                ),
                QuizQuestion(
                    id = "q_c2_2_2",
                    type = QuizType.FILL_BLANK,
                    promptEn = "Refine style: \"___ the nuances of English, he spoke effortlessly.\"",
                    promptKu = "تەواوی بکە: \"دوای ئەوەی شارەزای وردەکارییەکانی ئینگلیزی بوو، بە ئاسانی قسەی دەکرد\"",
                    audioText = "Having mastered the nuances of English, he spoke effortlessly.",
                    options = listOf("Have mastered", "Having mastered", "Had mastered", "To mastering"),
                    correctIndex = 1,
                    explanationEn = "'Having + past participle' shows an action completed prior to the main clause.",
                    explanationKu = "'Having + V3' پیشانی دەدات کە کارێک پێش ڕستەی سەرەکی تەواو بووە."
                )
            )
        )
    )

    val soundGuides: List<SoundGuide> = listOf(
        SoundGuide(
            id = "sg_th_voiceless",
            symbol = "/θ/",
            titleEn = "Voiceless TH (think, thank)",
            titleKu = "دەنگی 'ث' بێدەنگ (think, thank)",
            soraniBridge = "لە کوردی سۆرانیدا نییە — وەک 'س' یان 'ت' مەیخوێنەرەوە!",
            mouthTipEn = "Place the tip of your tongue gently between your upper and lower front teeth and blow air softly without voice vibration.",
            mouthTipKu = "سەری زمانت بە نەرمی بخەرە نێوان ددانەکانی پێشەوە و هەوا بدە دەرەوە بێ لەرینەوەی قورگ.",
            practiceWords = listOf(
                "think" to "بیرکردنەوە (ثینک)",
                "thank you" to "سوپاس (ثانک یوو)",
                "three" to "سێ (ثری)"
            )
        ),
        SoundGuide(
            id = "sg_th_voiced",
            symbol = "/ð/",
            titleEn = "Voiced TH (this, that, the)",
            titleKu = "دەنگی 'ذ' بە لەرینەوە (this, that)",
            soraniBridge = "نزیکە لە دەنگی 'ذ' لە عەرەبیدا — وەک 'ز' یان 'د' نییە!",
            mouthTipEn = "Same tongue position between teeth as /θ/, but turn your vocal cords ON so your throat vibrates.",
            mouthTipKu = "هەمان شوێنی زمان وەک ث، بەڵام ئەمجارە قورگت بلەرێنەوە.",
            practiceWords = listOf(
                "this" to "ئەمە (ذیس)",
                "brother" to "برا (برەذەر)",
                "weather" to "کەشوهەوا (وێذەر)"
            )
        ),
        SoundGuide(
            id = "sg_w_v",
            symbol = "/w/ vs /v/",
            titleEn = "W vs. V Distinction (west / vest)",
            titleKu = "جیاوازی نێوان W و V",
            soraniBridge = "W وەک 'و' خڕ دەکرێتەوە، V وەک پیتی کوردی 'ڤ' وایە!",
            mouthTipEn = "For W, round both lips like kissing without touching teeth. For V, lightly touch your top teeth to your bottom lip.",
            mouthTipKu = "بۆ W هەردوو لێو خڕ بکەرەوە بێ بەرکەوتنی ددان. بۆ V ددانی سەرەوە بخەرە سەر لێوی خوارەوە (وەک ڤ).",
            practiceWords = listOf(
                "water / very" to "ئاو (وۆتەر) / زۆر (ڤێری)",
                "west / vest" to "ڕۆژئاوا (وێست) / چاکەتی بێقۆڵ (ڤێست)",
                "wine / vine" to "واین / ڤاین"
            )
        ),
        SoundGuide(
            id = "sg_p_b",
            symbol = "/pʰ/ vs /b/",
            titleEn = "Aspirated P vs. B (pen / ben)",
            titleKu = "جیاوازی P (پ بە هەوا) و B (ب)",
            soraniBridge = "P ی ئینگلیزی لە سەرەتای وشەدا بایەکی بەهێزی لەگەڵدایە!",
            mouthTipEn = "Hold a tissue in front of your mouth: saying 'pen' or 'park' should make the paper move from the burst of air!",
            mouthTipKu = "دەست لە بەردەم دەمت دابنێ: لە کاتی گوتنی pen دەبێت هەوایەکی گەرم بەر دەستت بکەوێت.",
            practiceWords = listOf(
                "paper" to "کاغەز (پێیپەر)",
                "practice" to "ڕاهێنان (پراکتیس)",
                "problem" to "کێشە (پرۆبلەم)"
            )
        ),
        SoundGuide(
            id = "sg_short_i_long_ee",
            symbol = "/ɪ/ vs /iː/",
            titleEn = "Short I vs. Long EE (ship / sheep)",
            titleKu = "جیاوازی i کورت و ee درێژ",
            soraniBridge = "زۆربەی فێرخوازان هەردووکیان وەک 'ی' دەڵێن — بەڵام جیاوازە!",
            mouthTipEn = "For /ɪ/ (sit, live, ship), relax your lips and keep it super short. For /iː/ (seat, leave, sheep), smile wide and stretch the sound.",
            mouthTipKu = "بۆ کورتەکە (sit) لێوت شل بکە و زۆر بە کورتی بیڵێ. بۆ درێژەکە (seat) زەردەخەنە بکە و بیبەستە.",
            practiceWords = listOf(
                "live / leave" to "ژیان (لیڤ کورت) / ڕۆیشتن (لییڤ درێژ)",
                "ship / sheep" to "کەشتی (شیپ) / مەڕ (شییپ)",
                "bit / beat" to "تۆزێک (بیت) / لێدان (بییت)"
            )
        ),
        SoundGuide(
            id = "sg_silent",
            symbol = "∅",
            titleEn = "Silent Letters (knight, receipt, doubt)",
            titleKu = "پیتە بێدەنگەکان لە ئینگلیزیدا",
            soraniBridge = "پێچەوانەی کوردی سۆرانی، هەموو پیتێکی ئینگلیزی ناخوێندرێتەوە!",
            mouthTipEn = "English spelling reflects history, not always sound: skip k before n (know), w before r (write), b after m (climb), and p in receipt.",
            mouthTipKu = "لە ئینگلیزیدا زۆر پیت دەنووسرێن بەڵام ناخوێندرێنەوە: k پێش n (know)، w پێش r (write)، b دوای m (climb).",
            practiceWords = listOf(
                "knowledge" to "زانیاری (نۆلیج)",
                "Wednesday" to "چوارشەممە (وێنزدەی)",
                "subtle" to "ورد و ناسک (سەتڵ)"
            )
        )
    )
}
