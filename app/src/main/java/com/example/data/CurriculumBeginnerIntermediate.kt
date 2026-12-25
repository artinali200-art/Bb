package com.example.data

import com.example.model.CefrLevel
import com.example.model.GrammarPoint
import com.example.model.Lesson
import com.example.model.QuizQuestion
import com.example.model.QuizType
import com.example.model.VocabItem

internal object CurriculumBeginnerIntermediate {

    val lessons: List<Lesson> = listOf(
        // A1 - Lesson 1
        Lesson(
            id = "a1_greetings",
            level = CefrLevel.A1,
            order = 1,
            titleEn = "Greetings & Introductions",
            titleKu = "سڵاوکردن و خۆناساندن",
            subtitleEn = "Say hello, introduce yourself & be polite",
            subtitleKu = "سڵاو بکە، خۆت بناسێنە و بە ڕێزەوە قسە بکە",
            durationMinutes = 8,
            xpReward = 50,
            vocab = listOf(
                VocabItem(
                    id = "v_a1_1",
                    english = "Good morning",
                    sorani = "بەیانیت باش",
                    ipa = "/ɡʊd ˈmɔːrnɪŋ/",
                    soraniPhonetic = "گود مۆرنینگ",
                    pronunciationTipEn = "Drop the final 'g' softly; stress 'MOR'.",
                    pronunciationTipKu = "پەستان بخەرە سەر 'مۆر' و پیتی g ی کۆتایی بە نەرمی دەرببڕە.",
                    exampleEn = "Good morning! How are you today?",
                    exampleKu = "بەیانیت باش! ئەمڕۆ چۆنیت؟",
                    partOfSpeech = "Phrase"
                ),
                VocabItem(
                    id = "v_a1_2",
                    english = "Nice to meet you",
                    sorani = "خۆشحاڵ بووم بە ناسینت",
                    ipa = "/naɪs tuː miːt juː/",
                    soraniPhonetic = "نایس توو میت یوو",
                    pronunciationTipEn = "Blend 'meet you' smoothly like 'mee-choo' in fast speech.",
                    pronunciationTipKu = "لە قسەکردنی خێرادا 'meet you' پێکەوە دەلکێن وەک 'میت یوو'.",
                    exampleEn = "I am Sara. Nice to meet you!",
                    exampleKu = "من سارام. خۆشحاڵ بووم بە ناسینت!",
                    partOfSpeech = "Phrase"
                ),
                VocabItem(
                    id = "v_a1_3",
                    english = "Thank you very much",
                    sorani = "زۆر سوپاس",
                    ipa = "/θæŋk juː ˈveri mʌtʃ/",
                    soraniPhonetic = "ثانک یوو ڤێری مەچ",
                    pronunciationTipEn = "Place tongue lightly between teeth for 'th', not 's' or 't'.",
                    pronunciationTipKu = "بۆ دەنگی 'th' سەری زمانت بخەرە نێوان ددانەکانت، نەک 'س' یان 'ت'.",
                    exampleEn = "Thank you very much for your help.",
                    exampleKu = "زۆر سوپاس بۆ یارمەتیت.",
                    partOfSpeech = "Phrase"
                ),
                VocabItem(
                    id = "v_a1_4",
                    english = "Where are you from?",
                    sorani = "تۆ خەڵکی کوێیت؟",
                    ipa = "/weər ɑːr juː frʌm/",
                    soraniPhonetic = "وێر ئار یوو فرەم",
                    pronunciationTipEn = "Round your lips for 'W' — never pronounce it as 'V'.",
                    pronunciationTipKu = "بۆ پیتی W لێوەکانت خڕ بکەرەوە — وەک V (ڤ) مەیخوێنەرەوە.",
                    exampleEn = "Where are you from? I am from Erbil.",
                    exampleKu = "تۆ خەڵکی کوێیت؟ من خەڵکی هەولێرم.",
                    partOfSpeech = "Question"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Verb 'To Be' (am / is / are)",
                    titleKu = "کرداری بوون (am / is / are)",
                    explanationEn = "English always needs a linking verb in present statements: I am, You/We/They are, He/She/It is.",
                    explanationKu = "لە ئینگلیزیدا هەمیشە پێویستت بە کرداری بوون هەیە: بۆ I (am)، بۆ He/She/It (is)، و بۆ You/We/They (are).",
                    pattern = "Subject + am/is/are + Name / Origin",
                    examples = listOf(
                        "I am a student." to "من خوێندکارم.",
                        "She is from Sulaymaniyah." to "ئەو خەڵکی سلێمانییە."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_a1_1_1",
                    type = QuizType.MEANING_EN_TO_KU,
                    promptEn = "Choose the Sorani meaning of: \"Nice to meet you\"",
                    promptKu = "واتای کوردی سۆرانی بۆ \"Nice to meet you\" هەڵبژێرە",
                    audioText = "Nice to meet you",
                    options = listOf("خۆشحاڵ بووم بە ناسینت", "تۆ خەڵکی کوێیت؟", "بەیانیت باش", "ببوورە"),
                    correctIndex = 0,
                    explanationEn = "'Nice to meet you' is used when meeting someone for the first time.",
                    explanationKu = "'Nice to meet you' کاتێک بەکاردێت بۆ یەکەم جار کەسێک دەناسیت."
                ),
                QuizQuestion(
                    id = "q_a1_1_2",
                    type = QuizType.AUDIO_LISTEN,
                    promptEn = "Listen to the audio and select the matching phrase",
                    promptKu = "گوێ لە دەنگەکە بگرە و دەستەواژە گونجاوەکە هەڵبژێرە",
                    audioText = "Where are you from?",
                    options = listOf("Thank you very much", "Where are you from?", "Good morning", "See you tomorrow"),
                    correctIndex = 1,
                    explanationEn = "Notice the rounded 'W' sound at the start of 'Where'.",
                    explanationKu = "سەرنج بدە دەنگی خڕی W لە سەرەتای وشەی Where."
                ),
                QuizQuestion(
                    id = "q_a1_1_3",
                    type = QuizType.FILL_BLANK,
                    promptEn = "Complete: \"She ___ from Duhok.\"",
                    promptKu = "ڕستەکە تەواو بکە: \"ئەو خەڵکی دهۆکە\"",
                    audioText = "She is from Duhok.",
                    options = listOf("am", "are", "is", "be"),
                    correctIndex = 2,
                    explanationEn = "Use 'is' with singular third-person subjects (he, she, it).",
                    explanationKu = "لەگەڵ he, she, it هەمیشە کرداری 'is' بەکاردێت."
                )
            )
        ),

        // A1 - Lesson 2
        Lesson(
            id = "a1_numbers_time",
            level = CefrLevel.A1,
            order = 2,
            titleEn = "Numbers, Time & Days",
            titleKu = "ژمارەکان، کات و ڕۆژەکان",
            subtitleEn = "Tell the time, count & schedule your week",
            subtitleKu = "کات بڵێ، بژمێرە و هەفتەکەت ڕێکبخە",
            durationMinutes = 9,
            xpReward = 55,
            vocab = listOf(
                VocabItem(
                    id = "v_a1_5",
                    english = "Quarter past three",
                    sorani = "کاتژمێر سێ و چارەک",
                    ipa = "/ˈkwɔːrtər pæst θriː/",
                    soraniPhonetic = "کوۆرتەر پاست ثری",
                    pronunciationTipEn = "'Quarter' starts with a 'kw' sound, like 'kwor-ter'.",
                    pronunciationTipKu = "سەرەتای 'Quarter' وەک 'کوۆ' دەخوێندرێتەوە، 'ثری' بە دەنگی ث دەبێت.",
                    exampleEn = "Our English class starts at quarter past three.",
                    exampleKu = "وانەی ئینگلیزیمان کاتژمێر سێ و چارەک دەست پێ دەکات.",
                    partOfSpeech = "Time"
                ),
                VocabItem(
                    id = "v_a1_6",
                    english = "Wednesday",
                    sorani = "چوارشەممە",
                    ipa = "/ˈwenzdeɪ/",
                    soraniPhonetic = "وێنز دەی",
                    pronunciationTipEn = "The first 'd' is completely silent! Say 'Wenz-day'.",
                    pronunciationTipKu = "پیتی 'd' ی یەکەم بێدەنگە و ناخوێندرێتەوە! بڵێ 'وێنز دەی'.",
                    exampleEn = "We practice speaking every Wednesday.",
                    exampleKu = "هەموو چوارشەممەیەک ڕاهێنانی قسەکردن دەکەین.",
                    partOfSpeech = "Noun"
                ),
                VocabItem(
                    id = "v_a1_7",
                    english = "Fifty",
                    sorani = "پەنجا",
                    ipa = "/ˈfɪfti/",
                    soraniPhonetic = "فیفتی",
                    pronunciationTipEn = "Stress the FIRST syllable (FIF-ty) to distinguish from fifteen (fif-TEEN).",
                    pronunciationTipKu = "پەستان بخەرە سەر بڕگەی یەکەم (فیف-تی) تا لەگەڵ پازدە (فیف-تین) تێکەڵ نەبێت.",
                    exampleEn = "This book has fifty pages.",
                    exampleKu = "ئەم کتێبە پەنجا لاپەڕەی هەیە.",
                    partOfSpeech = "Number"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Prepositions of Time: at / on / in",
                    titleKu = "ئامرازەکانی کات: at / on / in",
                    explanationEn = "Use 'at' for clock times, 'on' for days and dates, and 'in' for months, years, and seasons.",
                    explanationKu = "'at' بۆ کاتژمێر، 'on' بۆ ڕۆژەکانی هەفتە و بەروار، و 'in' بۆ مانگ و ساڵ و وەرز بەکاردێت.",
                    pattern = "at 7:00 | on Monday | in May",
                    examples = listOf(
                        "The meeting is at eight o'clock." to "کۆبوونەوەکە کاتژمێر هەشتە.",
                        "I rest on Friday." to "من ڕۆژی هەینی پشوو دەدەم."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_a1_2_1",
                    type = QuizType.AUDIO_LISTEN,
                    promptEn = "Listen carefully and choose the day you hear",
                    promptKu = "بە وردی گوێ بگرە و ئەو ڕۆژە هەڵبژێرە کە دەیبیستیت",
                    audioText = "Wednesday",
                    options = listOf("Monday", "Wednesday", "Thursday", "Saturday"),
                    correctIndex = 1,
                    explanationEn = "'Wednesday' sounds like 'Wenz-day' with a silent 'd'.",
                    explanationKu = "'Wednesday' وەک 'وێنز دەی' دەخوێندرێتەوە و پیتی d بێدەنگە."
                ),
                QuizQuestion(
                    id = "q_a1_2_2",
                    type = QuizType.FILL_BLANK,
                    promptEn = "Complete: \"The train arrives ___ six o'clock.\"",
                    promptKu = "تەواوی بکە: \"شەمەندەفەرەکە کاتژمێر شەش دەگات\"",
                    audioText = "The train arrives at six o'clock.",
                    options = listOf("in", "on", "at", "to"),
                    correctIndex = 2,
                    explanationEn = "Clock times always take the preposition 'at'.",
                    explanationKu = "بۆ کاتی دیاریکراوی کاتژمێر هەمیشە 'at' بەکاردێت."
                )
            )
        ),

        // A2 - Lesson 3
        Lesson(
            id = "a2_daily_routines",
            level = CefrLevel.A2,
            order = 3,
            titleEn = "Daily Routines & Habits",
            titleKu = "کارەکانی ڕۆژانە و خووەکان",
            subtitleEn = "Describe your morning, work & evening schedule",
            subtitleKu = "باسی بەیانی، کار و خشتەی ئێوارەت بکە",
            durationMinutes = 10,
            xpReward = 65,
            vocab = listOf(
                VocabItem(
                    id = "v_a2_1",
                    english = "Wake up early",
                    sorani = "زوو لە خەو هەستان",
                    ipa = "/weɪk ʌp ˈɜːrli/",
                    soraniPhonetic = "وێیک ئەپ ئێرڵی",
                    pronunciationTipEn = "Link 'wake' and 'up' smoothly: 'way-kup'.",
                    pronunciationTipKu = "وشەی 'wake' و 'up' پێکەوە ببەستەرەوە وەک 'وێی-کەپ'.",
                    exampleEn = "I usually wake up early at six.",
                    exampleKu = "من بە زۆری کاتژمێر شەش زوو لە خەو هەڵدەستم.",
                    partOfSpeech = "Verb Phrase"
                ),
                VocabItem(
                    id = "v_a2_2",
                    english = "Commute to work",
                    sorani = "هاتوچۆکردن بۆ سەر کار",
                    ipa = "/kəˈmjuːt tuː wɜːrk/",
                    soraniPhonetic = "کەمیووت توو وێرک",
                    pronunciationTipEn = "The first syllable is a soft schwa 'kuh', stress 'MYOOT'.",
                    pronunciationTipKu = "بڕگەی یەکەم سووكە (کە) و پەستان لەسەر 'میووت'ـە.",
                    exampleEn = "It takes twenty minutes to commute to work.",
                    exampleKu = "بیست خولەکی دەوێت بۆ هاتوچۆکردن بۆ سەر کار.",
                    partOfSpeech = "Verb Phrase"
                ),
                VocabItem(
                    id = "v_a2_3",
                    english = "Take a break",
                    sorani = "پشوویەک وەرگرتن",
                    ipa = "/teɪk ə breɪk/",
                    soraniPhonetic = "تێیک ئە برێیک",
                    pronunciationTipEn = "'Break' rhymes with 'cake', NOT 'beek'.",
                    pronunciationTipKu = "'Break' وەک 'برێیک' دەخوێندرێتەوە نەک 'بریک'.",
                    exampleEn = "Let's take a short break and drink tea.",
                    exampleKu = "با پشوویەکی کورت وەربگرین و چا بخۆینەوە.",
                    partOfSpeech = "Verb Phrase"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Adverbs of Frequency",
                    titleKu = "ئاوەڵکارەکانی دووبارەبوونەوە",
                    explanationEn = "Words like 'always', 'usually', 'often', and 'rarely' go BEFORE the main verb, but AFTER 'am/is/are'.",
                    explanationKu = "وشەکانی always، usually، often پێش کرداری سەرەکی دێن، بەڵام دوای am/is/are دێن.",
                    pattern = "Subject + always/usually + Verb",
                    examples = listOf(
                        "She usually drinks coffee." to "ئەو بە زۆری قاوە دەخواتەوە.",
                        "He is always on time." to "ئەو هەمیشە لە کاتی خۆیدایە."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_a2_1_1",
                    type = QuizType.MEANING_KU_TO_EN,
                    promptEn = "Which English phrase means \"هاتوچۆکردن بۆ سەر کار\"?",
                    promptKu = "کام دەستەواژەی ئینگلیزی واتای \"هاتوچۆکردن بۆ سەر کار\" دەگەیەنێت؟",
                    audioText = "Commute to work",
                    options = listOf("Wake up early", "Take a break", "Commute to work", "Stay at home"),
                    correctIndex = 2,
                    explanationEn = "'Commute' specifically means traveling regularly between home and work or school.",
                    explanationKu = "'Commute' بە تایبەتی واتە هاتوچۆکردنی بەردەوام لە نێوان ماڵ و کاردا."
                ),
                QuizQuestion(
                    id = "q_a2_1_2",
                    type = QuizType.FILL_BLANK,
                    promptEn = "Complete: \"They ___ arrive before nine.\"",
                    promptKu = "تەواوی بکە: \"ئەوان بە زۆری پێش نۆ دەگەن\"",
                    audioText = "They usually arrive before nine.",
                    options = listOf("usually", "is usually", "yesterday", "tomorrow"),
                    correctIndex = 0,
                    explanationEn = "Adverbs of frequency go directly before main verbs like 'arrive'.",
                    explanationKu = "ئاوەڵکاری دووبارەبوونەوە ڕاستەوخۆ پێش کرداری سەرەکی دێت."
                )
            )
        ),

        // A2 - Lesson 4
        Lesson(
            id = "a2_food_shopping",
            level = CefrLevel.A2,
            order = 4,
            titleEn = "Food, Café & Shopping",
            titleKu = "خواردن، کافێ و بازاڕکردن",
            subtitleEn = "Order politely, ask prices & talk about quantities",
            subtitleKu = "بە ڕێزەوە داوا بکە، نرخی شتەکان بپرسە",
            durationMinutes = 10,
            xpReward = 70,
            vocab = listOf(
                VocabItem(
                    id = "v_a2_4",
                    english = "I would like...",
                    sorani = "حەزم لە... / تکایە ...ـم دەوێت",
                    ipa = "/aɪ wʊd laɪk/",
                    soraniPhonetic = "ئای ود لایک",
                    pronunciationTipEn = "The 'l' in 'would' is silent! Pronounce it 'wud'.",
                    pronunciationTipKu = "پیتی 'l' لە 'would' ناخوێندرێتەوە! بڵێ 'ود'.",
                    exampleEn = "I would like a cup of cardamom tea, please.",
                    exampleKu = "تکایە پیاڵەیەک چای هێلم دەوێت.",
                    partOfSpeech = "Polite Request"
                ),
                VocabItem(
                    id = "v_a2_5",
                    english = "Receipt",
                    sorani = "پسووڵە / وەسڵ",
                    ipa = "/rɪˈsiːt/",
                    soraniPhonetic = "ریسیت",
                    pronunciationTipEn = "The 'p' is silent! Never say 'ree-sept', say 'ri-SEET'.",
                    pronunciationTipKu = "پیتی 'p' بێدەنگە! هەرگیز مەڵێ 'ریسیپت'، بڵێ 'ریسیت'.",
                    exampleEn = "Could I have the receipt, please?",
                    exampleKu = "دەتوانم وەسڵەکەم وەربگرم، تکایە؟",
                    partOfSpeech = "Noun"
                ),
                VocabItem(
                    id = "v_a2_6",
                    english = "How much does this cost?",
                    sorani = "ئەمە نرخەکەی چەندە؟",
                    ipa = "/haʊ mʌtʃ dʌz ðɪs kɒst/",
                    soraniPhonetic = "هاو مەچ دەز ذیس کۆست",
                    pronunciationTipEn = "Use voiced 'th' /ð/ (like 'the') in 'this'.",
                    pronunciationTipKu = "لە 'this' دەنگی 'ذ' بەکاربهێنە بە لەرینەوەی قورگ.",
                    exampleEn = "Excuse me, how much does this jacket cost?",
                    exampleKu = "ببوورە، ئەم چاکەتە نرخەکەی چەندە؟",
                    partOfSpeech = "Question"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Countable vs. Uncountable (Many / Much)",
                    titleKu = "ناوە ژمێردراو و نەژمێردراوەکان",
                    explanationEn = "Use 'many' with countable plurals (apples, books) and 'much' with uncountable nouns (water, money, sugar).",
                    explanationKu = "'many' بۆ شتە ژمێردراوەکان و 'much' بۆ شتە نەژمێردراوەکانی وەک ئاو و پارە بەکاردێت.",
                    pattern = "How many apples? | How much water?",
                    examples = listOf(
                        "How much sugar do you want?" to "چەند شەکرت دەوێت؟",
                        "How many oranges are in the bag?" to "چەند پرتەقاڵ لە جانتاکەدایە؟"
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_a2_2_1",
                    type = QuizType.AUDIO_LISTEN,
                    promptEn = "Listen and pick the word with the silent 'p'",
                    promptKu = "گوێ بگرە و ئەو وشەیە هەڵبژێرە کە پیتی p تێیدا بێدەنگە",
                    audioText = "Receipt",
                    options = listOf("Recipe", "Receipt", "Repeat", "Respect"),
                    correctIndex = 1,
                    explanationEn = "'Receipt' is pronounced /rɪˈsiːt/ — the 'p' is silent.",
                    explanationKu = "لە وشەی 'Receipt' پیتی p بێدەنگە و وەک 'ریسیت' دەخوێندرێتەوە."
                ),
                QuizQuestion(
                    id = "q_a2_2_2",
                    type = QuizType.MEANING_EN_TO_KU,
                    promptEn = "What does \"I would like a table for two\" mean?",
                    promptKu = "واتای \"I would like a table for two\" چییە؟",
                    audioText = "I would like a table for two",
                    options = listOf("دوو پسووڵەم دەوێت", "مێزێکم بۆ دوو کەس دەوێت", "ئەمە نرخەکەی دوو دۆلارە", "دوو پیاڵە چام دەوێت"),
                    correctIndex = 1,
                    explanationEn = "'I would like...' is the polite way to order or request something.",
                    explanationKu = "'I would like...' شێوازێکی ڕێزدارانەیە بۆ داواکردنی شتێک."
                )
            )
        ),

        // B1 - Lesson 5
        Lesson(
            id = "b1_past_experiences",
            level = CefrLevel.B1,
            order = 5,
            titleEn = "Stories & Life Experiences",
            titleKu = "چیرۆک و ئەزموونەکانی ژیان",
            subtitleEn = "Compare Past Simple and Present Perfect naturally",
            subtitleKu = "ڕابردووی سادە و ڕانەبردووی تەواو بە سروشتی بەکاربهێنە",
            durationMinutes = 12,
            xpReward = 85,
            vocab = listOf(
                VocabItem(
                    id = "v_b1_1",
                    english = "Unforgettable",
                    sorani = "لەبیرنەکراو",
                    ipa = "/ˌʌnfərˈɡetəbl/",
                    soraniPhonetic = "ئەنفەرگێتەبڵ",
                    pronunciationTipEn = "Main stress falls on 'GET': un-fer-GET-a-bl.",
                    pronunciationTipKu = "پەستانی سەرەکی لەسەر 'گێت'ـە.",
                    exampleEn = "Visiting Halabja in spring was an unforgettable trip.",
                    exampleKu = "سەردانیکردنی هەڵەبجە لە بەهاردا گەشتێکی لەبیرنەکراو بوو.",
                    partOfSpeech = "Adjective"
                ),
                VocabItem(
                    id = "v_b1_2",
                    english = "Overcome a challenge",
                    sorani = "سەرکەوتن بەسەر ئاستەنگێکدا",
                    ipa = "/ˌoʊvərˈkʌm ə ˈtʃælɪndʒ/",
                    soraniPhonetic = "ئۆڤەرکەم ئە چالنج",
                    pronunciationTipEn = "Notice 'ch' in challenge is crisp /tʃ/ (like چ in چا).",
                    pronunciationTipKu = "دەنگی ch لە challenge وەک پیتی 'چ' لە کوردیدا دەردەچێت.",
                    exampleEn = "She worked hard to overcome every challenge.",
                    exampleKu = "ئەو بە سەختی کاری کرد بۆ ئەوەی بەسەر هەموو ئاستەنگێکدا سەربکەوێت.",
                    partOfSpeech = "Collocation"
                ),
                VocabItem(
                    id = "v_b1_3",
                    english = "Ever since",
                    sorani = "لەو کاتەوە هەتا ئێستا",
                    ipa = "/ˈevər sɪns/",
                    soraniPhonetic = "ئێڤەر سینس",
                    pronunciationTipEn = "Make sure 'v' in 'ever' gently vibrates your bottom lip.",
                    pronunciationTipKu = "دەنگی 'ڤ' لە ever بە سووکی لە لێوی خوارەوەوە دەربکە.",
                    exampleEn = "I have loved reading ever since I was a child.",
                    exampleKu = "لەو کاتەوە منداڵ بووم خوێندنەوەم خۆشدەوێت.",
                    partOfSpeech = "Time Phrase"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Past Simple vs. Present Perfect",
                    titleKu = "ڕابردووی سادە بەرامبەر ڕانەبردووی تەواو",
                    explanationEn = "Use Past Simple (went, saw) for finished times (yesterday, in 2020). Use Present Perfect (have/has + V3) for life experiences without a specific time.",
                    explanationKu = "ڕابردووی سادە بۆ کاتێکی دیاریکراوی تەواوبوو بەکاردێت، بەڵام Present Perfect بۆ ئەزموونێک کە کاتەکەی دیاری نەکراوە.",
                    pattern = "I visited London in 2022. | I have visited London twice.",
                    examples = listOf(
                        "Have you ever tried Kurdish dolma?" to "ئایا هەرگیز یاپراخی کوردیت تاقیکردووەتەوە؟",
                        "I tried it last week." to "هەفتەی ڕابردوو تاقیم کردەوە."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_b1_1_1",
                    type = QuizType.FILL_BLANK,
                    promptEn = "Complete: \"___ you ever spoken English with a tourist?\"",
                    promptKu = "تەواوی بکە: \"ئایا هەرگیز بە ئینگلیزی قسەت لەگەڵ گەشتیارێک کردووە؟\"",
                    audioText = "Have you ever spoken English with a tourist?",
                    options = listOf("Did", "Have", "Are", "Were"),
                    correctIndex = 1,
                    explanationEn = "Use 'Have + subject + ever + V3' to ask about life experiences.",
                    explanationKu = "بۆ پرسیارکردن دەربارەی ئەزموونی ژیان بە 'ever' پێویستت بە Have/Has هەیە."
                ),
                QuizQuestion(
                    id = "q_b1_1_2",
                    type = QuizType.MEANING_EN_TO_KU,
                    promptEn = "Choose the Sorani meaning of \"Overcome a challenge\"",
                    promptKu = "واتای کوردی سۆرانی بۆ \"Overcome a challenge\" هەڵبژێرە",
                    audioText = "Overcome a challenge",
                    options = listOf("وازهێنان لە کار", "سەرکەوتن بەسەر ئاستەنگێکدا", "دەستپێکردنی گەشتێک", "تۆمارکردنی یادگاری"),
                    correctIndex = 1,
                    explanationEn = "'Overcome' means to successfully deal with or defeat a difficulty.",
                    explanationKu = "'Overcome' واتە زاڵبوون و سەرکەوتن بەسەر کێشە یان ئاستەنگێکدا."
                )
            )
        ),

        // B1 - Lesson 6
        Lesson(
            id = "b1_work_ambitions",
            level = CefrLevel.B1,
            order = 6,
            titleEn = "Work, Study & Ambitions",
            titleKu = "کار، خوێندن و ئامانجەکان",
            subtitleEn = "Talk about careers, interviews & future plans",
            subtitleKu = "باسی پیشە، چاوپێکەوتنی کار و پلانەکانی داهاتوو بکە",
            durationMinutes = 12,
            xpReward = 90,
            vocab = listOf(
                VocabItem(
                    id = "v_b1_4",
                    english = "Deadline",
                    sorani = "دوا وادە / کاتی کۆتایی",
                    ipa = "/ˈdedlaɪn/",
                    soraniPhonetic = "دێدلاین",
                    pronunciationTipEn = "Equal crispness on 'DED' and 'line'; the 'ea' sounds like 'e' in bed.",
                    pronunciationTipKu = "بڕگەی 'dead' وەک 'دێد' دەخوێندرێتەوە نەک 'دید'.",
                    exampleEn = "We must submit the project before Friday's deadline.",
                    exampleKu = "دەبێت پڕۆژەکە پێش دوا وادەی ڕۆژی هەینی پێشکەش بکەین.",
                    partOfSpeech = "Noun"
                ),
                VocabItem(
                    id = "v_b1_5",
                    english = "Qualified",
                    sorani = "لێهاتوو / خاوەن بڕوانامە و شیاو",
                    ipa = "/ˈkwɒlɪfaɪd/",
                    soraniPhonetic = "کوۆڵیفاید",
                    pronunciationTipEn = "Ends with a single '-d' sound: 'kwo-li-fyd', not 'fy-ed'.",
                    pronunciationTipKu = "کۆتاییەکەی بە یەک دەنگی 'د' کۆتایی دێت (کوۆڵیفاید)، نەک 'فایدد'.",
                    exampleEn = "She is well qualified for the engineering role.",
                    exampleKu = "ئەو زۆر شیاو و لێهاتووە بۆ کاری ئەندازیارییەکە.",
                    partOfSpeech = "Adjective"
                ),
                VocabItem(
                    id = "v_b1_6",
                    english = "Collaborate",
                    sorani = "هاوکاری کردن و پێکەوە کارکردن",
                    ipa = "/kəˈlæbəreɪt/",
                    soraniPhonetic = "کەلابەرەیت",
                    pronunciationTipEn = "Stress the second syllable 'LAB': kuh-LAB-uh-rayt.",
                    pronunciationTipKu = "پەستان بخەرە سەر بڕگەی دووەم (لاب).",
                    exampleEn = "Teams collaborate better when communication is clear.",
                    exampleKu = "تیمەکان باشتر پێکەوە کار دەکەن کاتێک پەیوەندی ڕوون بێت.",
                    partOfSpeech = "Verb"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Future Plans: 'going to' vs 'will'",
                    titleKu = "پلانی داهاتوو: going to بەرامبەر will",
                    explanationEn = "Use 'be going to' for plans decided earlier; use 'will' for spontaneous decisions or promises made right now.",
                    explanationKu = "'going to' بۆ پلانێک کە پێشتر بڕیارت لێداوە، و 'will' بۆ بڕیاری خێرا یان بەڵێن لەم ساتەدا.",
                    pattern = "I'm going to study tonight. | I'll help you now.",
                    examples = listOf(
                        "I'm going to apply for the scholarship." to "من پێشکەشی سکۆلارشیپەکە دەکەم (پلانی پێشتر).",
                        "I'll send you the file right away." to "هەر ئێستا فایلەکەت بۆ دەنێرم."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_b1_2_1",
                    type = QuizType.AUDIO_LISTEN,
                    promptEn = "Listen and select the word you hear",
                    promptKu = "گوێ بگرە و وشە دروستەکە هەڵبژێرە",
                    audioText = "Collaborate",
                    options = listOf("Celebrate", "Collaborate", "Calculate", "Concentrate"),
                    correctIndex = 1,
                    explanationEn = "'Collaborate' means to work jointly with others toward a shared goal.",
                    explanationKu = "'Collaborate' واتە هاوکاریکردن و پێکەوە کارکردن لەگەڵ ئەوانی تر."
                ),
                QuizQuestion(
                    id = "q_b1_2_2",
                    type = QuizType.MEANING_KU_TO_EN,
                    promptEn = "Which word means \"دوا وادە / کاتی کۆتایی\"?",
                    promptKu = "کام وشە واتای \"دوا وادە / کاتی کۆتایی\" دەدات؟",
                    audioText = "Deadline",
                    options = listOf("Schedule", "Deadline", "Overtime", "Interview"),
                    correctIndex = 1,
                    explanationEn = "A 'deadline' is the latest time or date by which something must be completed.",
                    explanationKu = "'Deadline' دوایین کات یان ڕۆژە کە دەبێت کارێکی تێدا تەواو بکرێت."
                )
            )
        )
    )
}
