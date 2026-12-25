package com.example.data

import com.example.model.CefrLevel
import com.example.model.ShortStory
import com.example.model.StoryParagraph

object CurriculumStories {

    val allStories: List<ShortStory> = listOf(
        ShortStory(
            id = "story_a1_tea_citadel",
            level = CefrLevel.A1,
            titleEn = "Morning Tea at the Citadel",
            titleKu = "چای بەیانی لە قەڵا",
            summaryKu = "چیرۆکێکی سادە و خۆش دەربارەی ئارام و سارا لە بەیانییەکی خۆرەتاودا.",
            readMinutes = 2,
            xpReward = 45,
            paragraphs = listOf(
                StoryParagraph(
                    english = "Good morning! My name is Aram. I live in a warm house near the old citadel.",
                    sorani = "بەیانی باش! ناوم ئارامە. من لە خانوویەکی گەرم نزیک قەڵای کۆن دەژیم."
                ),
                StoryParagraph(
                    english = "Every Friday, I drink hot tea with my sister Sara. She loves sweet cake and green apples.",
                    sorani = "هەموو هەینییەک من چای گەرم لەگەڵ سارای خوشکم دەخۆمەوە. ئەو حەزی لە کێکی شیرین و سێوی سەوزە."
                ),
                StoryParagraph(
                    english = "Today the sun is bright. We smile and walk together to the big park.",
                    sorani = "ئەمڕۆ خۆر گەشە. ئێمە زەردەخەنە دەکەین و بەیەکەوە دەڕۆین بۆ پارکە گەورەکە."
                )
            ),
            questionEn = "Who does Aram drink tea with every Friday?",
            questionKu = "ئارام هەموو هەینییەک چای لەگەڵ کێ دەخواتەوە؟",
            options = listOf("His teacher", "His sister Sara", "His neighbor"),
            correctIndex = 1,
            explanationKu = "لە بڕگەی دووەمدا هاتووە: I drink hot tea with my sister Sara."
        ),
        ShortStory(
            id = "story_a2_lost_cat",
            level = CefrLevel.A2,
            titleEn = "The Little Blue Backpack",
            titleKu = "جانتا شینە بچووکەکە",
            summaryKu = "لاڤین لە بازاڕ شتێکی ونبوو دەدۆزێتەوە و بە دۆستایەتی دەیگەڕێنێتەوە.",
            readMinutes = 2,
            xpReward = 55,
            paragraphs = listOf(
                StoryParagraph(
                    english = "Yesterday afternoon, Lavin went shopping at the busy market to buy fresh bread and cheese.",
                    sorani = "دوێنێ دوانیوەڕۆ، لاڤین چوو بۆ بازاڕە قەرەباڵغەکە بۆ کڕینی نانی تازە و پەنیر."
                ),
                StoryParagraph(
                    english = "Next to a flower shop, she saw a small blue backpack sitting on a wooden bench. Inside, there was a green notebook and a bus ticket.",
                    sorani = "لە تەنیشت دووکانی گوڵفرۆشێک، جانتایەکی شینی بچووکی لەسەر تەختەیەک بینی. لە ناویدا دەفتەرێکی سەوز و بلیتێکی پاس هەبوو."
                ),
                StoryParagraph(
                    english = "Five minutes later, a worried boy ran back. Lavin gave him the bag, and he thanked her with a huge smile.",
                    sorani = "پێنج خولەک دواتر کوڕێکی نیگەران گەڕایەوە. لاڤین جانتاکەی دایەوە و ئەویش بە زەردەخەنەیەکی گەورە سوپاسی کرد."
                )
            ),
            questionEn = "Where did Lavin find the blue backpack?",
            questionKu = "لاڤین جانتا شینەکەی لە کوێ دۆزییەوە؟",
            options = listOf("Inside a bus", "At home", "On a bench next to a flower shop"),
            correctIndex = 2,
            explanationKu = "جانتاکە لەسەر تەختەیەک بوو لە تەنیشت دووکانی گوڵفرۆشەکە."
        ),
        ShortStory(
            id = "story_b1_rainy_cafe",
            level = CefrLevel.B1,
            titleEn = "A Friend in the Rain",
            titleKu = "هاوڕێیەک لە ژێر باراندا",
            summaryKu = "ئەزموونێکی لەناکاو لە کافێیەکدا کە متمانە بە قسەکردنی ئینگلیزی زیاد دەکات.",
            readMinutes = 3,
            xpReward = 70,
            paragraphs = listOf(
                StoryParagraph(
                    english = "When heavy rain suddenly started falling, Diyar hurried into a cozy corner café to stay dry.",
                    sorani = "کاتێک بارانێکی بەخوڕ لەناکاو دەستی پێ کرد، دیار بە پەلە چووە ناو کافێیەکی گەرمی سووچێکەوە تا تەڕ نەبێت."
                ),
                StoryParagraph(
                    english = "He was nervous about ordering in English, so he practiced the sentence quietly in his mind before speaking to the barista.",
                    sorani = "کەمێک شڵەژابوو لە داواکردن بە ئینگلیزی، بۆیە پێش ئەوەی قسە لەگەڵ کارمەندەکە بکات ڕستەکەی بە هێمنی لە مێشکیدا دووبارە کردەوە."
                ),
                StoryParagraph(
                    english = "To his surprise, a traveler beside him complimented his accent, and they talked about mountains, books, and music for an hour.",
                    sorani = "بۆ سەرسوڕمانی خۆی، گەشتیارێکی تەنیشتی ستایشی گۆکردنەکەی کرد و بۆ ماوەی کاتژمێرێک باسی شاخ، کتێب و مۆسیقایان کرد."
                )
            ),
            questionEn = "How did Diyar feel before ordering in English?",
            questionKu = "دیار پێش داواکردن بە ئینگلیزی هەستی چۆن بوو؟",
            options = listOf("Bored", "A bit nervous", "Angry"),
            correctIndex = 1,
            explanationKu = "دیار سەرەتا شڵەژابوو (nervous) بەڵام دواتر متمانەی پەیدا کرد."
        ),
        ShortStory(
            id = "story_b2_midnight_idea",
            level = CefrLevel.B2,
            titleEn = "The Workshop Breakthrough",
            titleKu = "بیرۆکە نوێیەکەی کارگە",
            summaryKu = "چیرۆکێک لەسەر چارەسەرکردنی کێشەیەکی تەکنیکی بە هاوکاری تیم.",
            readMinutes = 3,
            xpReward = 85,
            paragraphs = listOf(
                StoryParagraph(
                    english = "After weeks of testing, the small design team was about to give up on their solar-powered study lamp.",
                    sorani = "دوای چەندین هەفتە لە تاقیکردنەوە، تیمە بچووکەکەی دیزاین خەریک بوو واز لە چرای خوێندنی خۆرییەکەیان بهێنن."
                ),
                StoryParagraph(
                    english = "Whenever the battery ran low, the light flickered out. Instead of blaming each other, they stepped back and looked at the problem from a fresh angle.",
                    sorani = "هەرکاتێک پاترییەکە کەم دەبووەوە، ڕووناکییەکە دەکوژایەوە. لەبری ئەوەی لۆمەی یەکتر بکەن، پشوویەکیان دا و بە گۆشەنیگایەکی نوێ سەیری کێشەکەیان کرد."
                ),
                StoryParagraph(
                    english = "By replacing one tiny sensor, they doubled the battery life and proudly shared their invention with schools across the region.",
                    sorani = "بە گۆڕینی تەنها هەستەوەرێکی بچووک، تەمەنی پاترییەکەیان دوو هێندە کرد و بە شانازییەوە داهێنانەکەیان لەگەڵ قوتابخانەکاندا بەش کرد."
                )
            ),
            questionEn = "What helped the team solve the lamp problem?",
            questionKu = "چی یارمەتی تیمەکەی دا کێشەی چراکە چارەسەر بکەن؟",
            options = listOf("Giving up early", "Looking from a fresh angle and replacing a sensor", "Buying a bigger table"),
            correctIndex = 1,
            explanationKu = "بە بیرکردنەوە لە گۆشەنیگایەکی نوێ و گۆڕینی هەستەوەرێکی بچووک چارەسەریان کرد."
        ),
        ShortStory(
            id = "story_c1_diplomatic_bridge",
            level = CefrLevel.C1,
            titleEn = "Bridges of Translation",
            titleKu = "پردەکانی وەرگێڕان",
            summaryKu = "لەبارەی گرنگی زمانی دایک و وەرگێڕانی مانا نەک تەنها وشە.",
            readMinutes = 4,
            xpReward = 100,
            paragraphs = listOf(
                StoryParagraph(
                    english = "During an international conference, a young interpreter realized that literal translation rarely captures the warmth hidden inside a proverb.",
                    sorani = "لە کۆنفرانسێکی نێودەوڵەتیدا، وەرگێڕێکی گەنج هەستی کرد کە وەرگێڕانی وشەبەوشە دەگمەن دەتوانێت ئەو گەرمییە بگەیەنێت کە لەناو پەندێکدا هەیە."
                ),
                StoryParagraph(
                    english = "Rather than rushing through the speaker's remarks, she chose idioms that resonated authentically with both audiences.",
                    sorani = "لەبری ئەوەی بە پەلە قسەکانی وتاربێژەکە بگوازێتەوە، ئیدیۆمانێکی هەڵبژارد کە بە ڕاستی لەگەڵ هەردوو گوێگرەکەدا دەگونجان."
                ),
                StoryParagraph(
                    english = "By the end of the evening, delegates who had never met before were laughing together as if they had known each other for years.",
                    sorani = "تا کۆتایی ئێوارە، ئەو نوێنەرانەی پێشتر یەکتریان نەبینیبوو، وەک ئەوەی ساڵانێکە یەک بناسن بەیەکەوە پێدەکەنین."
                )
            ),
            questionEn = "Why did the interpreter avoid literal translation?",
            questionKu = "بۆچی وەرگێڕەکە خۆی لە وەرگێڕانی وشەبەوشە پاراست؟",
            options = listOf("She forgot the dictionary", "It rarely captures the warmth and authentic meaning of idioms", "She only had five seconds"),
            correctIndex = 1,
            explanationKu = "وەرگێڕانی وشەبەوشە دەگمەن دەتوانێت جوانی و گەرمی مانای پەند و ئیدیۆمەکان بگەیەنێت."
        ),
        ShortStory(
            id = "story_c2_lantern_library",
            level = CefrLevel.C2,
            titleEn = "The Keeper of Rare Words",
            titleKu = "پارێزەری وشە دەگمەنەکان",
            summaryKu = "چیرۆکێکی ئەدەبی بە زمانی پاراو و باڵای ئاستی ماستەر.",
            readMinutes = 4,
            xpReward = 120,
            paragraphs = listOf(
                StoryParagraph(
                    english = "In a hushed stone library overlooking the valley, an archivist collected words that risked fading from everyday speech.",
                    sorani = "لە کتێبخانەیەکی بەردینی هێمندا کە بەسەر دۆڵەکەدا دەڕوانێت، ئەرشیڤکارێک ئەو وشانەی کۆدەکردەوە کە مەترسی لەبیرچوونەوەیان هەبوو."
                ),
                StoryParagraph(
                    english = "Every language, he whispered, is an intricate tapestry woven from memory, humor, and unspoken longing; losing a single thread subtly dims the whole.",
                    sorani = "ئەو بە چرپەوە وتی: هەموو زمانێک وەک فەرشێکی ناسکە کە لە یادەوەری، گاڵتەوگەپ و ئاواتی نەوتراو چنراوە؛ لەدەستدانی تەنها تاڵێک ڕووناکی تەواوی دیمەنەکە کز دەکات."
                ),
                StoryParagraph(
                    english = "When students finally gathered beneath the amber lanterns to read aloud, the dormant phrases sprang back to life—vivid, resonant, and unmistakably timeless.",
                    sorani = "کاتێک خوێندکارەکان لە ژێر فانۆسە زێڕینەکاندا کۆبوونەوە و بە دەنگی بەرز دەیانخوێندەوە، دەستەواژە خەوتووەکان دیسان گیانیان بەبەردا هاتەوە — زیندوو، کاریگەر و نەمر."
                )
            ),
            questionEn = "What metaphor does the archivist use to describe language?",
            questionKu = "ئەرشیڤکارەکە چ خوازەیەک بۆ وەسفکردنی زمان بەکاردەهێنێت؟",
            options = listOf("A silent river", "An intricate tapestry woven from memory", "A steel bridge"),
            correctIndex = 1,
            explanationKu = "زمان وەک فەرشێکی ناسکی چنراو لە یادەوەری (an intricate tapestry) وەسف دەکات."
        )
    )
}
