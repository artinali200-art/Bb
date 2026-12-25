package com.example.data

import com.example.model.AlphabetLetter
import com.example.model.CefrLevel
import com.example.model.DialogueLine
import com.example.model.GrammarPoint
import com.example.model.Lesson
import com.example.model.QuizQuestion
import com.example.model.QuizType
import com.example.model.VocabItem

internal object CurriculumExtraContent {

    val alphabetLetters: List<AlphabetLetter> = listOf(
        AlphabetLetter('A', 'a', "ay /eɪ/", "ئەی — وەک ئە یان ئا", "Apple", "سێو"),
        AlphabetLetter('B', 'b', "bee /biː/", "بی — وەک ب", "Book", "کتێب"),
        AlphabetLetter('C', 'c', "see /siː/", "سی — وەک س یان ک", "Cat", "پشیلە"),
        AlphabetLetter('D', 'd', "dee /diː/", "دی — وەک د", "Door", "دەرگا"),
        AlphabetLetter('E', 'e', "ee /iː/", "ئی — وەک ێ یان ی", "Egg", "هێلکە"),
        AlphabetLetter('F', 'f', "ef /ef/", "ئێف — وەک ف", "Family", "خێزان"),
        AlphabetLetter('G', 'g', "jee /dʒiː/", "جی — وەک گ یان ج", "Garden", "باخچە"),
        AlphabetLetter('H', 'h', "aych /eɪtʃ/", "ئەیچ — وەک هـ", "House", "ماڵ"),
        AlphabetLetter('I', 'i', "eye /aɪ/", "ئای — وەک ی کورت", "Idea", "بیرۆکە"),
        AlphabetLetter('J', 'j', "jay /dʒeɪ/", "جەی — وەک ج", "Journey", "گەشت"),
        AlphabetLetter('K', 'k', "kay /keɪ/", "کەی — وەک ک", "Key", "کلیل"),
        AlphabetLetter('L', 'l', "el /el/", "ئێڵ — وەک ل", "Language", "زمان"),
        AlphabetLetter('M', 'm', "em /em/", "ئێم — وەک م", "Morning", "بەیانی"),
        AlphabetLetter('N', 'n', "en /en/", "ئێن — وەک ن", "Name", "ناو"),
        AlphabetLetter('O', 'o', "oh /oʊ/", "ئۆ — وەک ۆ", "Orange", "پرتەقاڵ"),
        AlphabetLetter('P', 'p', "pee /piː/", "پی — وەک پ بە هەوا", "Pen", "قەڵەم"),
        AlphabetLetter('Q', 'q', "kyoo /kjuː/", "کیو — وەک کو", "Question", "پرسیار"),
        AlphabetLetter('R', 'r', "ar /ɑːr/", "ئار — وەک ر نەرم", "River", "ڕووبار"),
        AlphabetLetter('S', 's', "es /es/", "ئێس — وەک س", "Sun", "خۆر"),
        AlphabetLetter('T', 't', "tee /tiː/", "تی — وەک ت", "Tea", "چا"),
        AlphabetLetter('U', 'u', "yoo /juː/", "یوو — وەک ئە یان یوو", "Umbrella", "چەتر"),
        AlphabetLetter('V', 'v', "vee /viː/", "ڤی — وەک ڤ", "Voice", "دەنگ"),
        AlphabetLetter('W', 'w', "double-yoo", "دەبڵیو — وەک و خڕ", "Water", "ئاو"),
        AlphabetLetter('X', 'x', "eks /eks/", "ئێکس — وەک کس", "Example", "نموونە"),
        AlphabetLetter('Y', 'y', "why /waɪ/", "وای — وەک ی", "Yes", "بەڵێ"),
        AlphabetLetter('Z', 'z', "zee /ziː/", "زی — وەک ز", "Zero", "سفر")
    )

    val extraLessons: List<Lesson> = listOf(
        // A1 - Absolute First Step (Order 0 -> sorted first!)
        Lesson(
            id = "a1_alphabet_phonics",
            level = CefrLevel.A1,
            order = 0,
            titleEn = "Alphabet, Vowels & First Sounds",
            titleKu = "ئەلفوبێ، بزوێنەکان و دەنگە سەرەتاییەکان",
            subtitleEn = "Start from zero: master the 26 letters, vowels & reading basics",
            subtitleKu = "لە سفرەوە دەستپێبکە: فێری ٢٦ پیتەکە و خوێندنەوەی سەرەتایی ببە",
            durationMinutes = 8,
            xpReward = 45,
            vocab = listOf(
                VocabItem(
                    id = "v_a1_0_1",
                    english = "Vowel (A, E, I, O, U)",
                    sorani = "پیتی بزوێن (دەنگدار)",
                    ipa = "/ˈvaʊəl/",
                    soraniPhonetic = "ڤاوەڵ",
                    pronunciationTipEn = "English has 5 main vowel letters (A, E, I, O, U) that give syllables their sound.",
                    pronunciationTipKu = "ئینگلیزی ٥ پیتی بزوێنی سەرەکی هەیە کە دەنگ دەدەن بە وشەکان.",
                    exampleEn = "Every English word needs a vowel sound.",
                    exampleKu = "هەموو وشەیەکی ئینگلیزی پێویستی بە دەنگێکی بزوێن هەیە.",
                    partOfSpeech = "Phonics"
                ),
                VocabItem(
                    id = "v_a1_0_2",
                    english = "Book",
                    sorani = "کتێب",
                    ipa = "/bʊk/",
                    soraniPhonetic = "بوک",
                    pronunciationTipEn = "Double 'oo' in 'book' is short, like a quick 'u' — not long like 'moon'.",
                    pronunciationTipKu = "دەنگی 'oo' لە book کورتە (بوک)، وەک 'moon' درێژ نییە.",
                    exampleEn = "I read an English book every day.",
                    exampleKu = "هەموو ڕۆژێک کتێبێکی ئینگلیزی دەخوێنمەوە.",
                    partOfSpeech = "Noun"
                ),
                VocabItem(
                    id = "v_a1_0_3",
                    english = "Water",
                    sorani = "ئاو",
                    ipa = "/ˈwɔːtər/",
                    soraniPhonetic = "وۆتەر",
                    pronunciationTipEn = "Round both lips for 'W' — never say 'Vater'.",
                    pronunciationTipKu = "بۆ پیتی W لێوەکانت خڕ بکەرەوە، وەک ڤ مەیخوێنەرەوە.",
                    exampleEn = "Please give me a glass of water.",
                    exampleKu = "تکایە پەرداخێک ئاوم بدەرێ.",
                    partOfSpeech = "Noun"
                ),
                VocabItem(
                    id = "v_a1_0_4",
                    english = "Phone",
                    sorani = "تەلەفۆن",
                    ipa = "/foʊn/",
                    soraniPhonetic = "فۆون",
                    pronunciationTipEn = "The letters 'ph' together always sound like 'F' (/f/).",
                    pronunciationTipKu = "پیتەکانی 'ph' پێکەوە هەمیشە دەنگی 'ف' دەدەن.",
                    exampleEn = "My phone is on the table.",
                    exampleKu = "تەلەفۆنەکەم لەسەر مێزەکەیە.",
                    partOfSpeech = "Noun"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Articles 'a' vs. 'an'",
                    titleKu = "ئامرازی نادیاری 'a' و 'an'",
                    explanationEn = "Use 'a' before consonant sounds (a book, a pen) and 'an' before vowel sounds (an apple, an egg).",
                    explanationKu = "'a' پێش دەنگی بێدەنگ دێت و 'an' پێش دەنگی بزوێن (a, e, i, o, u) دێت.",
                    pattern = "a book | an apple | an hour",
                    examples = listOf(
                        "I have a pen and an apple." to "من قەڵەمێک و سێوێکم هەیە.",
                        "She reads a book." to "ئەو کتێبێک دەخوێنێتەوە."
                    )
                )
            ),
            dialogue = listOf(
                DialogueLine("Azad", "Hello! What is this in English?", "سڵاو! ئەمە بە ئینگلیزی چییە؟"),
                DialogueLine("Lana", "It is a book. And this is a pen.", "ئەمە کتێبێکە. و ئەمەش قەڵەمێکە."),
                DialogueLine("Azad", "How do you pronounce 'phone'?", "وشەی 'phone' چۆن دەخوێندرێتەوە؟"),
                DialogueLine("Lana", "Say 'fone' — 'ph' sounds like F!", "بڵێ 'فۆون' — 'ph' دەنگی ف دەدات!")
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_a1_0_1",
                    type = QuizType.AUDIO_LISTEN,
                    promptEn = "Listen and pick the word starting with 'Ph' (/f/)",
                    promptKu = "گوێ بگرە و وشە دروستەکە هەڵبژێرە",
                    audioText = "Phone",
                    options = listOf("Bone", "Phone", "Home", "Stone"),
                    correctIndex = 1,
                    explanationEn = "'ph' sounds like /f/, so 'Phone' sounds like 'fone'.",
                    explanationKu = "'ph' دەنگی 'ف' دەدات، بۆیە Phone وەک فۆون دەخوێندرێتەوە."
                ),
                QuizQuestion(
                    id = "q_a1_0_2",
                    type = QuizType.FILL_BLANK,
                    promptEn = "Complete: \"I eat ___ apple every morning.\"",
                    promptKu = "تەواوی بکە: \"هەموو بەیانییەک سێوێک دەخۆم\"",
                    audioText = "I eat an apple every morning.",
                    options = listOf("a", "an", "are", "is"),
                    correctIndex = 1,
                    explanationEn = "'apple' begins with a vowel sound, so we use 'an'.",
                    explanationKu = "'apple' بە دەنگی بزوێن دەست پێ دەکات، بۆیە 'an' بەکاردێت."
                )
            )
        ),

        // A2 - Directions & Travel
        Lesson(
            id = "a2_directions_travel",
            level = CefrLevel.A2,
            order = 45,
            titleEn = "Directions, City & Travel",
            titleKu = "ئاراستەکان، شار و گەشتکردن",
            subtitleEn = "Ask for directions, catch transport & navigate airports",
            subtitleKu = "ئاراستە بپرسە، سواری هۆکاری گواستنەوە ببە و لە فڕۆکەخانە قسە بکە",
            durationMinutes = 11,
            xpReward = 75,
            vocab = listOf(
                VocabItem(
                    id = "v_a2_7",
                    english = "Turn left at the corner",
                    sorani = "لە گۆشەکەدا پێچ بکەرەوە بۆ لای چەپ",
                    ipa = "/tɜːrn left æt ðə ˈkɔːrnər/",
                    soraniPhonetic = "تێرن لێفت ئات ذە کۆرنەر",
                    pronunciationTipEn = "Keep the 'r' in 'turn' smooth without rolling it harshly.",
                    pronunciationTipKu = "دەنگی 'r' لە turn بە نەرمی بڵێ و وەک ڕ ی توند مەیڵێ.",
                    exampleEn = "Go straight and turn left at the corner.",
                    exampleKu = "ڕاست بڕۆ و لە گۆشەکەدا پێچ بکەرەوە بۆ لای چەپ.",
                    partOfSpeech = "Direction"
                ),
                VocabItem(
                    id = "v_a2_8",
                    english = "Boarding pass",
                    sorani = "کارتی سەرکەوتنی فڕۆکە",
                    ipa = "/ˈbɔːrdɪŋ pæs/",
                    soraniPhonetic = "بۆردینگ پاس",
                    pronunciationTipEn = "Stress 'BOR' in boarding and give 'p' in pass a crisp puff of air.",
                    pronunciationTipKu = "پەستان لەسەر 'بۆر'ـە و پیتی P لە pass بە هەواوە دەردەچێت.",
                    exampleEn = "Please keep your passport and boarding pass ready.",
                    exampleKu = "تکایە پاسپۆرت و کارتی سەرکەوتنەکەت بە ئامادەیی ڕابگرە.",
                    partOfSpeech = "Noun"
                ),
                VocabItem(
                    id = "v_a2_9",
                    english = "Across from",
                    sorani = "لە بەرامبەر",
                    ipa = "/əˈkrɒs frʌm/",
                    soraniPhonetic = "ئەکرۆس فرەم",
                    pronunciationTipEn = "Start with a soft 'uh' sound, stress 'KROSS'.",
                    pronunciationTipKu = "بە دەنگی سووکی 'ئە' دەست پێ دەکات و پەستان لەسەر 'کرۆس'ـە.",
                    exampleEn = "The pharmacy is across from the hotel.",
                    exampleKu = "دەرمانخانەکە لە بەرامبەر هۆتێلەکەیە.",
                    partOfSpeech = "Preposition"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Polite Questions with 'Could you tell me...?'",
                    titleKu = "پرسیاری بەڕێز بە 'Could you tell me...?'",
                    explanationEn = "When embedding a question after 'Could you tell me', use normal statement word order (where the station is, NOT where is the station).",
                    explanationKu = "دوای 'Could you tell me'، بکەر دێتە پێش کردار (where the station is).",
                    pattern = "Could you tell me where the bank is?",
                    examples = listOf(
                        "Could you tell me where the bus stop is?" to "دەتوانیت پێم بڵێیت وێستگەی پاسەکە لە کوێیە؟",
                        "Do you know when the museum opens?" to "ئایا دەزانیت مۆزەخانەکە کەی دەکرێتەوە؟"
                    )
                )
            ),
            dialogue = listOf(
                DialogueLine("Traveler", "Excuse me, could you tell me where the train station is?", "ببوورە، دەتوانیت پێم بڵێیت وێستگەی شەمەندەفەر لە کوێیە؟"),
                DialogueLine("Local", "Sure! Go straight for two blocks, then turn left.", "بەڵێ! دوو بلۆک ڕاست بڕۆ، پاشان پێچ بکەرەوە بۆ لای چەپ."),
                DialogueLine("Traveler", "Is it far from here?", "ئایا لێرەوە دوورە؟"),
                DialogueLine("Local", "No, it is across from the big park — five minutes on foot.", "نەخێر، لە بەرامبەر پارکە گەورەکەیە — پێنج خولەک بە پێ.")
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_a2_3_1",
                    type = QuizType.MEANING_EN_TO_KU,
                    promptEn = "What does \"Across from\" mean?",
                    promptKu = "واتای \"Across from\" چییە؟",
                    audioText = "Across from",
                    options = listOf("لە پشتەوە", "لە بەرامبەر", "لە تەنیشت", "لە ناوەوە"),
                    correctIndex = 1,
                    explanationEn = "'Across from' means directly opposite on the other side of a street or room.",
                    explanationKu = "'Across from' واتە ڕێک لە بەرامبەر یاخود لەبەری ئەوبەری شەقامەکە."
                ),
                QuizQuestion(
                    id = "q_a2_3_2",
                    type = QuizType.FILL_BLANK,
                    promptEn = "Polite question: \"Could you tell me where ___?\"",
                    promptKu = "پرسیاری بەڕێز تەواو بکە: \"دەتوانیت پێم بڵێیت دەروازەکە لە کوێیە؟\"",
                    audioText = "Could you tell me where the gate is?",
                    options = listOf("is the gate", "the gate is", "gate is", "where is gate"),
                    correctIndex = 1,
                    explanationEn = "Indirect questions keep subject before verb: 'where the gate is'.",
                    explanationKu = "لە پرسیاری ناڕاستەوخۆدا بکەر پێش کردار دێت: where the gate is."
                )
            )
        ),

        // B1 - Health & Advice
        Lesson(
            id = "b1_health_advice",
            level = CefrLevel.B1,
            order = 65,
            titleEn = "Health, Feelings & Advice",
            titleKu = "تەندروستی، هەستەکان و ئامۆژگاری",
            subtitleEn = "Describe symptoms, express empathy & give helpful advice",
            subtitleKu = "باسی نیشانەکانی نەخۆشی بکە و ئامۆژگاری بدە",
            durationMinutes = 12,
            xpReward = 95,
            vocab = listOf(
                VocabItem(
                    id = "v_b1_7",
                    english = "Headache",
                    sorani = "سەرئێشە",
                    ipa = "/ˈhedeɪk/",
                    soraniPhonetic = "هێدئەیک",
                    pronunciationTipEn = "Pronounce '-ache' like 'ayk' (rhymes with cake), NEVER 'aych'.",
                    pronunciationTipKu = "بەشی 'ache' وەک 'ئەیک' دەخوێندرێتەوە، هەرگیز وەک چ مەیخوێنەرەوە.",
                    exampleEn = "I have had a mild headache since morning.",
                    exampleKu = "لە بەیانییەوە سەرئێشەیەکی سووکم هەیە.",
                    partOfSpeech = "Noun"
                ),
                VocabItem(
                    id = "v_b1_8",
                    english = "Exhausted",
                    sorani = "زۆر ماندوو / شەکەت",
                    ipa = "/ɪɡˈzɔːstɪd/",
                    soraniPhonetic = "ئیگزۆستد",
                    pronunciationTipEn = "The 'h' is silent! Pronounce 'ig-ZAW-stid'.",
                    pronunciationTipKu = "پیتی 'h' بێدەنگە! وەک 'ئیگزۆستد' بیخوێنەرەوە.",
                    exampleEn = "You look exhausted — you ought to get some rest.",
                    exampleKu = "زۆر ماندوو دیاریت — پێویستە کەمێک پشوو بدەیت.",
                    partOfSpeech = "Adjective"
                ),
                VocabItem(
                    id = "v_b1_9",
                    english = "Recover quickly",
                    sorani = "زوو چاکبوونەوە",
                    ipa = "/rɪˈkʌvər ˈkwɪkli/",
                    soraniPhonetic = "ریکەڤەر کویکلی",
                    pronunciationTipEn = "Stress 'KUV' in recover and keep 'v' softly voiced.",
                    pronunciationTipKu = "پەستان لەسەر 'کەڤ'ـە و پیتی v بە نەرمی وەک ڤ دەردەچێت.",
                    exampleEn = "Drink plenty of fluids to recover quickly.",
                    exampleKu = "شلەمەنی زۆر بخۆرەوە تا زوو چاک ببیتەوە.",
                    partOfSpeech = "Verb Phrase"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Giving Advice: should / ought to / had better",
                    titleKu = "ئامۆژگاریکردن: should / had better",
                    explanationEn = "'Should' gives friendly advice; 'had better' gives stronger urgent advice (always followed by base verb without 'to').",
                    explanationKu = "'should' بۆ ئامۆژگاری ئاسایی، بەڵام 'had better' بۆ ئامۆژگاری گرنگ و بەپەلە بەکاردێت.",
                    pattern = "You should rest. | You'd better see a doctor.",
                    examples = listOf(
                        "You should drink warm tea." to "باشترە چای گەرم بخۆیتەوە.",
                        "You had better take this medicine." to "زۆر باشترە ئەم دەرمانە بخۆیت."
                    )
                )
            ),
            dialogue = listOf(
                DialogueLine("Dara", "You look exhausted today. Are you feeling alright?", "ئەمڕۆ زۆر ماندوو دیاریت. هەست بە باشی دەکەیت؟"),
                DialogueLine("Narin", "Not really, I have a terrible headache and a sore throat.", "لە ڕاستیدا نا، سەرئێشەیەکی زۆرم هەیە و قورگم دێشێت."),
                DialogueLine("Dara", "You should go home early and drink warm lemon tea.", "دەبێت زوو بچیتەوە ماڵەوە و چای گەرمی لیمۆ بخۆیتەوە."),
                DialogueLine("Narin", "Thanks, I hope I recover quickly before Monday.", "سوپاس، هیوادارم پێش دووشەممە زوو چاک ببمەوە.")
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_b1_3_1",
                    type = QuizType.AUDIO_LISTEN,
                    promptEn = "Listen and choose the word with silent 'h'",
                    promptKu = "گوێ بگرە و وشەکە هەڵبژێرە",
                    audioText = "Exhausted",
                    options = listOf("Excited", "Exhausted", "Expected", "Expanded"),
                    correctIndex = 1,
                    explanationEn = "'Exhausted' means extremely tired, and its 'h' is silent.",
                    explanationKu = "'Exhausted' واتە زۆر شەکەت و ماندوو، پیتی h تێیدا بێدەنگە."
                ),
                QuizQuestion(
                    id = "q_b1_3_2",
                    type = QuizType.MEANING_KU_TO_EN,
                    promptEn = "Which word means \"سەرئێشە\"?",
                    promptKu = "کام وشە واتای \"سەرئێشە\" دەدات؟",
                    audioText = "Headache",
                    options = listOf("Toothache", "Backache", "Headache", "Stomachache"),
                    correctIndex = 2,
                    explanationEn = "'Head' + 'ache' = Headache (سەرئێشە).",
                    explanationKu = "وشەی Head (سەر) + ache (ئازار) = سەرئێشە."
                )
            )
        ),

        // B2 - Media & Technology
        Lesson(
            id = "b2_media_tech",
            level = CefrLevel.B2,
            order = 85,
            titleEn = "Technology, Media & Innovation",
            titleKu = "تەکنەلۆژیا، میدیا و داهێنان",
            subtitleEn = "Discuss digital trends, privacy & critical thinking",
            subtitleKu = "باسی تەکنەلۆژیای نوێ، پاراستنی زانیاری و بیرکردنەوەی ڕەخنەگرانە بکە",
            durationMinutes = 14,
            xpReward = 115,
            vocab = listOf(
                VocabItem(
                    id = "v_b2_7",
                    english = "Algorithm",
                    sorani = "ئەلگۆریزم (ڕێسا ژمێریارییەکان)",
                    ipa = "/ˈælɡərɪðəm/",
                    soraniPhonetic = "ئەلگەریذەم",
                    pronunciationTipEn = "Notice the voiced 'th' /ð/ in the final part: AL-guh-ri-thum.",
                    pronunciationTipKu = "لە کۆتاییدا دەنگی 'ذ' هەیە (ئەلگەریذەم).",
                    exampleEn = "Social media algorithms decide which posts appear first.",
                    exampleKu = "ئەلگۆریزمەکانی سۆشیال میدیا بڕیار دەدەن کام پۆستە یەکەم جار دەربکەوێت.",
                    partOfSpeech = "Noun"
                ),
                VocabItem(
                    id = "v_b2_8",
                    english = "Verify the source",
                    sorani = "دڵنیابوونەوە لە سەرچاوەکە",
                    ipa = "/ˈverɪfaɪ ðə sɔːrs/",
                    soraniPhonetic = "ڤێریفای ذە سۆرس",
                    pronunciationTipEn = "Start with clear 'V' vibration, stress 'VER'.",
                    pronunciationTipKu = "بە پیتی ڤ دەست پێ دەکات و پەستان لەسەر 'ڤێر'ـە.",
                    exampleEn = "Always verify the source before sharing breaking news.",
                    exampleKu = "هەمیشە پێش بڵاوکردنەوەی هەواڵی بەپەلە، لە سەرچاوەکەی دڵنیابەرەوە.",
                    partOfSpeech = "Collocation"
                ),
                VocabItem(
                    id = "v_b2_9",
                    english = "Breakthrough",
                    sorani = "داهێنان و پێشکەوتنێکی گەورە",
                    ipa = "/ˈbreɪkθruː/",
                    soraniPhonetic = "برێیکثروو",
                    pronunciationTipEn = "Combine 'break' + voiceless 'th' /θ/ + 'oo': BRAYK-throo.",
                    pronunciationTipKu = "پێکهاتووە لە برێیک + ثروو (بە دەنگی ث).",
                    exampleEn = "Clean solar storage was a major scientific breakthrough.",
                    exampleKu = "هەڵگرتنی وزەی خۆری پاک پێشکەوتنێکی گەورەی زانستی بوو.",
                    partOfSpeech = "Noun"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Passive Voice in News & Tech",
                    titleKu = "شێوازی بکەرنادیار (Passive) لە هەواڵ و تەکنەلۆژیادا",
                    explanationEn = "Use 'is/was/has been + V3' when the action matters more than who performed it.",
                    explanationKu = "کاتێک کارەکە گرنگترە لەوەی کێ کردوویەتی، شێوازی Passive بەکاردێت.",
                    pattern = "The update was released yesterday.",
                    examples = listOf(
                        "Millions of messages are sent every minute." to "هەموو خولەکێک ملیۆنان نامە دەنێردرێن.",
                        "A new vaccine has been developed." to "پێکوتەیەکی نوێ پەرەی پێ دراوە."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_b2_3_1",
                    type = QuizType.MEANING_EN_TO_KU,
                    promptEn = "What does \"Breakthrough\" mean?",
                    promptKu = "واتای \"Breakthrough\" چییە؟",
                    audioText = "Breakthrough",
                    options = listOf("کێشەی تەکنیکی", "پێشکەوتن و داهێنانێکی گەورە", "هەواڵی ناڕاست", "داخستنی پڕۆژە"),
                    correctIndex = 1,
                    explanationEn = "A 'breakthrough' is a sudden, dramatic, and important discovery or development.",
                    explanationKu = "'Breakthrough' واتە دۆزینەوە یان پێشکەوتنێکی زۆر گەورە و گرنگ."
                ),
                QuizQuestion(
                    id = "q_b2_3_2",
                    type = QuizType.FILL_BLANK,
                    promptEn = "Passive voice: \"The software update ___ last night.\"",
                    promptKu = "تەواوی بکە: \"نوێکردنەوەی بەرنامەکە دوێنێ شەو بڵاوکرایەوە\"",
                    audioText = "The software update was released last night.",
                    options = listOf("released", "was released", "is release", "releasing"),
                    correctIndex = 1,
                    explanationEn = "Past passive uses 'was/were + past participle (released)'.",
                    explanationKu = "لە بکەرنادیاری ڕابردوودا 'was + V3' بەکاردێت."
                )
            )
        ),

        // C1 - Academic & Professional Writing
        Lesson(
            id = "c1_academic_writing",
            level = CefrLevel.C1,
            order = 95,
            titleEn = "Academic & Professional Writing",
            titleKu = "نووسینی ئەکادیمی و پیشەیی",
            subtitleEn = "Structure persuasive essays, reports & formal emails",
            subtitleKu = "وتار، ڕاپۆرت و ئیمەیڵی فەرمی بە شێوەیەکی پێشکەوتوو بنووسە",
            durationMinutes = 15,
            xpReward = 135,
            vocab = listOf(
                VocabItem(
                    id = "v_c1_7",
                    english = "Substantiate",
                    sorani = "پشتڕاستکردنەوە بە بەڵگە",
                    ipa = "/səbˈstænʃieɪt/",
                    soraniPhonetic = "سەبستانشیەیت",
                    pronunciationTipEn = "Stress 'STAN' and pronounce '-tia-' as 'shee': sub-STAN-shee-ayt.",
                    pronunciationTipKu = "پەستان لەسەر 'ستان'ـە و بەشی کۆتایی وەک 'شیەیت' دەخوێندرێتەوە.",
                    exampleEn = "You must substantiate your claim with reliable data.",
                    exampleKu = "دەبێت قسەکەت بە داتای باوەڕپێکراو بسەلمێنیت.",
                    partOfSpeech = "Verb"
                ),
                VocabItem(
                    id = "v_c1_8",
                    english = "Consequently",
                    sorani = "لە ئەنجامدا / بەو هۆیەوە",
                    ipa = "/ˈkɒnsɪkwəntli/",
                    soraniPhonetic = "کۆنسیکوەنتلی",
                    pronunciationTipEn = "Stress the first syllable 'KON'; 'qu' sounds like 'kw'.",
                    pronunciationTipKu = "پەستان لەسەر بڕگەی یەکەم 'کۆن'ـە.",
                    exampleEn = "Funding decreased; consequently, the lab postponed trials.",
                    exampleKu = "بودجە کەم بووەوە؛ لە ئەنجامدا تاقیگەکە تاقیکردنەوەکانی دواخست.",
                    partOfSpeech = "Adverb"
                ),
                VocabItem(
                    id = "v_c1_9",
                    english = "Comprehensive",
                    sorani = "هەمەلایەنە / تێروتەسەل",
                    ipa = "/ˌkɒmprɪˈhensɪv/",
                    soraniPhonetic = "کۆمپریهێنسیڤ",
                    pronunciationTipEn = "Primary stress on 'HEN': kom-pri-HEN-siv.",
                    pronunciationTipKu = "پەستانی سەرەکی لەسەر 'هێن'ـە.",
                    exampleEn = "The report offers a comprehensive overview of climate policy.",
                    exampleKu = "ڕاپۆرتەکە تێڕوانینێکی هەمەلایەنەی سیاسەتی کەشوهەوا پێشکەش دەکات.",
                    partOfSpeech = "Adjective"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Nominalization for Formal Style",
                    titleKu = "گۆڕینی کردار بۆ ناو لە نووسینی فەرمیدا",
                    explanationEn = "Academic English often turns verbs/adjectives into noun phrases (e.g., 'analyze' -> 'conduct an analysis of') for concise authority.",
                    explanationKu = "لە ئینگلیزی ئەکادیمیدا زۆرجار کردار دەکرێتە ناو بۆ ئەوەی دەقەکە فەرمیتر بێت.",
                    pattern = "We analyzed the data -> An analysis of the data revealed...",
                    examples = listOf(
                        "The implementation of the policy improved safety." to "جێبەجێکردنی سیاسەتەکە سەلامەتی باشتر کرد.",
                        "A rapid expansion occurred in the tech sector." to "فراوانبوونێکی خێرا لە کەرتی تەکنەلۆژیادا ڕوویدا."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_c1_3_1",
                    type = QuizType.MEANING_KU_TO_EN,
                    promptEn = "Which formal verb means \"پشتڕاستکردنەوە و سەلماندن بە بەڵگە\"?",
                    promptKu = "کام کردارە فەرمییە واتای \"پشتڕاستکردنەوە بە بەڵگە\" دەدات؟",
                    audioText = "Substantiate",
                    options = listOf("Speculate", "Substantiate", "Underestimate", "Simplify"),
                    correctIndex = 1,
                    explanationEn = "'Substantiate' means to provide evidence to support or prove the truth of a claim.",
                    explanationKu = "'Substantiate' واتە پێشکەشکردنی بەڵگە بۆ سەلماندنی ڕاستیی وتەیەک."
                ),
                QuizQuestion(
                    id = "q_c1_3_2",
                    type = QuizType.AUDIO_LISTEN,
                    promptEn = "Listen and select the C1 adjective",
                    promptKu = "گوێ بگرە و ئاوەڵناوەکە هەڵبژێرە",
                    audioText = "Comprehensive",
                    options = listOf("Competitive", "Comprehensive", "Apprehensive", "Compulsive"),
                    correctIndex = 1,
                    explanationEn = "'Comprehensive' means thorough and including all or nearly all elements.",
                    explanationKu = "'Comprehensive' واتە گشتگیر و هەمەلایەنە."
                )
            )
        ),

        // C2 - Rhetoric, Metaphor & Literature
        Lesson(
            id = "c2_rhetoric_literature",
            level = CefrLevel.C2,
            order = 115,
            titleEn = "Rhetoric, Metaphor & Literature",
            titleKu = "ڕەوانبێژی، خوازە و ئەدەبیات",
            subtitleEn = "Analyze stylistic devices, cadence & persuasive prose",
            subtitleKu = "شیکردنەوە بۆ خوازە و جوانکاری و وتاری کاریگەر بکە",
            durationMinutes = 16,
            xpReward = 170,
            vocab = listOf(
                VocabItem(
                    id = "v_c2_7",
                    english = "Juxtaposition",
                    sorani = "دژبەیەکدانان / بەراوردکردنی دوو شتی جیاواز پێکەوە",
                    ipa = "/ˌdʒʌkstəpəˈzɪʃən/",
                    soraniPhonetic = "جەکستەپەزیشن",
                    pronunciationTipEn = "Primary stress on 'ZI': juk-stuh-puh-ZI-shun.",
                    pronunciationTipKu = "پەستانی سەرەکی لەسەر 'زی'ـە لە پێش کۆتایی.",
                    exampleEn = "The novel uses the juxtaposition of light and shadow powerfully.",
                    exampleKu = "ڕۆمانەکە بە شێوەیەکی کاریگەر ڕووناکی و تاریکی لە تەنیشت یەکەوە دادەنێت.",
                    partOfSpeech = "Noun"
                ),
                VocabItem(
                    id = "v_c2_8",
                    english = "Resonate deeply",
                    sorani = "دەنگدانەوەی قووڵ لە دڵ و هەستدا",
                    ipa = "/ˈrezəneɪt ˈdiːpli/",
                    soraniPhonetic = "رێزەنەیت دیپلی",
                    pronunciationTipEn = "Pronounce the 's' in resonate as /z/: REZ-uh-nayt.",
                    pronunciationTipKu = "پیتی 's' لە resonate وەک 'ز' دەخوێندرێتەوە.",
                    exampleEn = "Poetry that speaks to universal longing continues to resonate deeply.",
                    exampleKu = "ئەو شیعرەی باس لە ئارەزووی گشتی مرۆڤ دەکات بە قووڵی کاریگەر دەمێنێتەوە.",
                    partOfSpeech = "Verb Phrase"
                ),
                VocabItem(
                    id = "v_c2_9",
                    english = "Paradoxical",
                    sorani = "دژەواقیع / پارادۆکسی",
                    ipa = "/ˌpærəˈdɒksɪkəl/",
                    soraniPhonetic = "پارادۆکسیکەڵ",
                    pronunciationTipEn = "Stress 'DOK': pa-ruh-DOK-si-kul.",
                    pronunciationTipKu = "پەستان لەسەر 'دۆک'ـە.",
                    exampleEn = "It is paradoxical that silence can speak louder than words.",
                    exampleKu = "شتێکی سەرسوڕهێنەرە کە بێدەنگی دەتوانێت بەهێزتر لە وشە قسە بکات.",
                    partOfSpeech = "Adjective"
                )
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    titleEn = "Parallelism & Rhetorical Rhythm",
                    titleKu = "هاوتەریبی و ڕیتمی ڕەوانبێژی",
                    explanationEn = "Repeat identical grammatical structures (verbs, infinitives, or clauses) to give speeches memorable cadence and balance.",
                    explanationKu = "دووبارەکردنەوەی هەمان پێکهاتەی ڕێزمانی لە ڕستەدا جوانی و کاریگەریی وتار بەهێز دەکات.",
                    pattern = "to strive, to seek, to find, and not to yield",
                    examples = listOf(
                        "She spoke with clarity, with conviction, and with grace." to "ئەو بە ڕوونی، بە باوەڕبەخۆبوون و بە شکۆوە قسەی کرد.",
                        "Reading broadens the mind; writing sharpens the thought." to "خوێندنەوە هزر فراوان دەکات؛ نووسین بیر تیژ دەکات."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_c2_3_1",
                    type = QuizType.MEANING_EN_TO_KU,
                    promptEn = "What does \"Juxtaposition\" mean?",
                    promptKu = "واتای \"Juxtaposition\" چییە؟",
                    audioText = "Juxtaposition",
                    options = listOf("دووبارەکردنەوەی وشە", "دانانی دوو شتی جیاواز لە تەنیشت یەک بۆ بەراورد", "بێدەنگی تەواو", "گۆڕینی کات"),
                    correctIndex = 1,
                    explanationEn = "'Juxtaposition' places two contrasting ideas side-by-side to highlight their differences.",
                    explanationKu = "'Juxtaposition' واتە دانانی دوو بابەتی جیاواز یان دژ بەیەک لە تەنیشت یەک بۆ دەرخستنی جیاوازییان."
                ),
                QuizQuestion(
                    id = "q_c2_3_2",
                    type = QuizType.AUDIO_LISTEN,
                    promptEn = "Listen and pick the C2 adjective meaning 'seemingly contradictory yet true'",
                    promptKu = "گوێ بگرە و وشەکە هەڵبژێرە",
                    audioText = "Paradoxical",
                    options = listOf("Methodical", "Paradoxical", "Pedagogical", "Syntactical"),
                    correctIndex = 1,
                    explanationEn = "'Paradoxical' describes something that appears contradictory at first glance yet reveals a deeper truth.",
                    explanationKu = "'Paradoxical' شتێکە کە لە ڕواڵەتدا دژ بەیەک دیارە بەڵام ڕاستییەکی قووڵی تێدایە."
                )
            )
        )
    )

    val extraDialoguesByLessonId: Map<String, List<DialogueLine>> = mapOf(
        "a1_greetings" to listOf(
            DialogueLine("Haval", "Good morning! My name is Haval. Nice to meet you.", "بەیانیت باش! ناوم هەڤاڵە. خۆشحاڵ بووم بە ناسینت."),
            DialogueLine("Sara", "Nice to meet you too! Where are you from?", "منیش خۆشحاڵ بووم! تۆ خەڵکی کوێیت؟"),
            DialogueLine("Haval", "I am from Erbil. Thank you very much for asking!", "من خەڵکی هەولێرم. زۆر سوپاس بۆ پرسیارەکەت!")
        ),
        "a1_numbers_time" to listOf(
            DialogueLine("Rojin", "What time does the class start on Wednesday?", "وانەکە لە ڕۆژی چوارشەممە کاتژمێر چەند دەست پێ دەکات؟"),
            DialogueLine("Kawa", "It starts at quarter past three. Don't be late!", "کاتژمێر سێ و چارەک دەست پێ دەکات. دوانەکەویت!")
        ),
        "a2_daily_routines" to listOf(
            DialogueLine("Dana", "Do you wake up early every day?", "ئایا هەموو ڕۆژێک زوو لە خەو هەڵدەستیت؟"),
            DialogueLine("Zilan", "Yes, I commute to work at seven, and I take a break at noon.", "بەڵێ، کاتژمێر حەوت هاتوچۆ دەکەم بۆ کار و لە نیوەڕۆدا پشوو دەدەم.")
        ),
        "a2_food_shopping" to listOf(
            DialogueLine("Customer", "Excuse me, how much does this scarf cost?", "ببوورە، ئەم ملپێچە نرخەکەی چەندە؟"),
            DialogueLine("Clerk", "It is fifteen dollars. Would you like a bag and a receipt?", "پازدە دۆلارە. جانتا و پسووڵەت دەوێت؟")
        ),
        "b1_past_experiences" to listOf(
            DialogueLine("Rebin", "Have you ever visited London?", "ئایا هەرگیز سەردانی لەندەنت کردووە؟"),
            DialogueLine("Tara", "Yes! I went there in 2022. It was an unforgettable experience.", "بەڵێ! لە ٢٠٢٢ چووم بۆ ئەوێ. ئەزموونێکی لەبیرنەکراو بوو.")
        ),
        "b2_phrasal_verbs" to listOf(
            DialogueLine("Shwan", "I can't figure out this grammar rule.", "ناتوانم لەم یاسا ڕێزمانییە تێبگەم."),
            DialogueLine("Bayan", "Don't put it off — let's practice together and carry on!", "دوای مەخە — با پێکەوە ڕاهێنان بکەین و بەردەوام بین!")
        ),
        "c1_idioms_fluency" to listOf(
            DialogueLine("Alan", "You hit the nail on the head in today's meeting.", "لە کۆبوونەوەکەی ئەمڕۆدا ڕێک پێکت لە مەبەستەکە."),
            DialogueLine("Hevi", "Thanks! I had to read between the lines to see what they needed.", "سوپاس! پێویست بوو لە نێوان دێڕەکان بخوێنمەوە تا بزانم چییان دەوێت.")
        ),
        "c2_mastery_precision" to listOf(
            DialogueLine("Prof. Soran", "Her speech was remarkably eloquent yet never ambiguous.", "وتارەکەی بە شێوەیەکی سەرنجڕاکێش ڕەوانبێژ بوو و هەرگیز ناڕوون نەبوو."),
            DialogueLine("Dr. Lana", "Indeed — having mastered rhetoric, she elevated the whole debate.", "بەڕاستی — بە شارەزابوون لە ڕەوانبێژی، تەواوی گفتوگۆکەی بەرز کردەوە.")
        )
    )
}
