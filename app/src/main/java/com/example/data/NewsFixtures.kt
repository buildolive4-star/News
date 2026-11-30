package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.model.AlertSeverity
import com.example.model.BreakingAlert
import com.example.model.NewsArticle
import com.example.model.NewsCategory
import com.example.model.NotificationItem
import com.example.model.NotificationType
import com.example.model.OnboardingSlide

object NewsFixtures {

    val onboardingSlides = listOf(
        OnboardingSlide(
            badge = "AI NEWS · 01",
            title = "Trusted News.\nAlways Ahead.",
            subtitle = "Real-time headlines from Google News & verified Indian and global newsrooms in Hindi and English."
        ),
        OnboardingSlide(
            badge = "LISTEN & SUMMARIZE · 02",
            title = "Smart News.\nSmart Choice.",
            subtitle = "Listen to articles hands-free with सुनें खबर, switch text size with A-/A+, and read crisp AI briefs."
        ),
        OnboardingSlide(
            badge = "15 CATEGORIES · 03",
            title = "Pick Your\nFavourite Topics",
            subtitle = "Choose your preferred news categories to customize your Home feed.",
            isTopicPicker = true
        )
    )

    // Exact 15 categories shown in Reference Image 1 #4 (All Categories)
    val categories = listOf(
        NewsCategory(
            id = "national",
            name = "National",
            subtitle = "India headlines & policy",
            articleCount = 48,
            accentStart = Color(0xFFFF9933),
            accentEnd = Color(0xFF138808),
            iconKey = "national",
            googleTopicCode = "NATION"
        ),
        NewsCategory(
            id = "international",
            name = "International",
            subtitle = "World affairs & diplomacy",
            articleCount = 34,
            accentStart = Color(0xFF0B48B8),
            accentEnd = Color(0xFF38BDF8),
            iconKey = "international",
            googleTopicCode = "WORLD"
        ),
        NewsCategory(
            id = "politics",
            name = "Politics",
            subtitle = "Parliament, states & governance",
            articleCount = 29,
            accentStart = Color(0xFF92400E),
            accentEnd = Color(0xFFD97706),
            iconKey = "politics",
            googleTopicCode = "NATION"
        ),
        NewsCategory(
            id = "business",
            name = "Business",
            subtitle = "Sensex, Nifty & economy",
            articleCount = 31,
            accentStart = Color(0xFF1E3A8A),
            accentEnd = Color(0xFF2563EB),
            iconKey = "business",
            googleTopicCode = "BUSINESS"
        ),
        NewsCategory(
            id = "technology",
            name = "Technology",
            subtitle = "AI, gadgets & startups",
            articleCount = 36,
            accentStart = Color(0xFF0F172A),
            accentEnd = Color(0xFF0284C7),
            iconKey = "technology",
            googleTopicCode = "TECHNOLOGY"
        ),
        NewsCategory(
            id = "sports",
            name = "Sports",
            subtitle = "Cricket, IPL & global sports",
            articleCount = 42,
            accentStart = Color(0xFF991B1B),
            accentEnd = Color(0xFFDC2626),
            iconKey = "sports",
            googleTopicCode = "SPORTS"
        ),
        NewsCategory(
            id = "entertainment",
            name = "Entertainment",
            subtitle = "Bollywood, OTT & cinema",
            articleCount = 27,
            accentStart = Color(0xFF312E81),
            accentEnd = Color(0xFF7C3AED),
            iconKey = "entertainment",
            googleTopicCode = "ENTERTAINMENT"
        ),
        NewsCategory(
            id = "education",
            name = "Education",
            subtitle = "Exams, jobs & universities",
            articleCount = 19,
            accentStart = Color(0xFF1E293B),
            accentEnd = Color(0xFFF59E0B),
            iconKey = "education"
        ),
        NewsCategory(
            id = "health",
            name = "Health",
            subtitle = "Wellness, medical & alerts",
            articleCount = 22,
            accentStart = Color(0xFF991B1B),
            accentEnd = Color(0xFFEF4444),
            iconKey = "health",
            googleTopicCode = "HEALTH"
        ),
        NewsCategory(
            id = "science",
            name = "Science",
            subtitle = "ISRO, space & research",
            articleCount = 18,
            accentStart = Color(0xFF0C4A6E),
            accentEnd = Color(0xFF06B6D4),
            iconKey = "science",
            googleTopicCode = "SCIENCE"
        ),
        NewsCategory(
            id = "automobile",
            name = "Automobile",
            subtitle = "EVs, bikes & car launches",
            articleCount = 15,
            accentStart = Color(0xFF7F1D1D),
            accentEnd = Color(0xFFE11D48),
            iconKey = "automobile"
        ),
        NewsCategory(
            id = "lifestyle",
            name = "Lifestyle",
            subtitle = "Travel, food & wellness",
            articleCount = 21,
            accentStart = Color(0xFF831843),
            accentEnd = Color(0xFFEC4899),
            iconKey = "lifestyle"
        ),
        NewsCategory(
            id = "weather",
            name = "Weather",
            subtitle = "Monsoon, IMD & city forecasts",
            articleCount = 14,
            accentStart = Color(0xFF0284C7),
            accentEnd = Color(0xFFF59E0B),
            iconKey = "weather"
        ),
        NewsCategory(
            id = "government",
            name = "Government",
            subtitle = "Schemes, notifications & PIB",
            articleCount = 25,
            accentStart = Color(0xFF334155),
            accentEnd = Color(0xFF0F172A),
            iconKey = "government"
        ),
        NewsCategory(
            id = "more",
            name = "More",
            subtitle = "Opinion, viral & fact-check",
            articleCount = 16,
            accentStart = Color(0xFF475569),
            accentEnd = Color(0xFF1E293B),
            iconKey = "more"
        )
    )

    // Curated default stories matching the Reference Images + real Wikimedia/public image URLs + local fallback art
    val articles = listOf(
        NewsArticle(
            id = "art_1",
            title = "देश के लिए बड़ी खुशखबरी, PM मोदी का बड़ा ऐलान — भारत 2047 तक बनेगा विकसित देश",
            subtitle = "प्रधानमंत्री नरेंद्र मोदी ने नए राष्ट्रीय विकास रोडमैप, इंफ्रास्ट्रक्चर और डिजिटल इंडिया मिशन के विस्तार की घोषणा की।",
            categoryId = "politics",
            categoryName = "Politics",
            source = "Times of India",
            author = "Rohit Sharma",
            authorRole = "AI News Desk",
            publishedAgo = "12m ago",
            publishedDisplayDate = "29 Nov 2026 • 08:45 AM",
            readTimeMinutes = 3,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c4/Official_Photograph_of_Prime_Minister_Narendra_Modi_Portrait.jpg/640px-Official_Photograph_of_Prime_Minister_Narendra_Modi_Portrait.jpg",
            imageRes = R.drawable.img_news_climate_city,
            coverGradientStart = Color(0xFF071E66),
            coverGradientEnd = Color(0xFF0B48B8),
            isBreaking = true,
            isTrending = true,
            trendingRank = 2,
            readVelocity = "1.8M views",
            readerCount = "1.8M views",
            aiConfidenceScore = 98,
            neutralityLabel = "Verified · National Desk",
            aiSummaryConcise = listOf(
                "प्रधानमंत्री नरेंद्र मोदी ने 2047 तक भारत को विकसित राष्ट्र बनाने के नए विकास प्लान का ऐलान किया।",
                "ग्रीन एनर्जी, हाई-स्पीड रेल कॉरिडोर और सेमीकंडक्टर हब पर विशेष निवेश की घोषणा।",
                "युवाओं और स्टार्टअप्स के लिए नई कौशल व इनोवेशन योजनाएं शुरू की जाएंगी।"
            ),
            aiSummaryAnalytical = listOf(
                "Capital expenditure acceleration targets manufacturing GDP share rising above 25% over the next decade.",
                "Digital public infrastructure and green hydrogen corridors anchor state-level investment incentives."
            ),
            aiSummarySimple = listOf(
                "पीएम मोदी ने देश के विकास के लिए बड़ा प्लान बताया है जिससे नई नौकरियां और बेहतर सुविधाएं मिलेंगी।"
            ),
            keyEntities = listOf("PM Modi", "Viksit Bharat 2047", "Infrastructure", "Digital India"),
            bodyParagraphs = listOf(
                "प्रधानमंत्री नरेंद्र मोदी ने कहा है कि भारत 2047 तक एक विकसित देश बनेगा और इसके लिए सरकार हर स्तर पर काम कर रही है। उन्होंने युवाओं से देश के विकास में योगदान देने की अपील की।",
                "राष्ट्रीय विकास सम्मेलन को संबोधित करते हुए पीएम मोदी ने बताया कि आने वाले वर्षों में सेमीकंडक्टर, क्लीन एनर्जी, एक्सप्रेसवे और AI आधारित स्मार्ट सिटी प्रोजेक्ट्स को तेज़ी से पूरा किया जाएगा।",
                "सरकार ने छोटे उद्योगों और स्टार्टअप्स के लिए आसान लोन और डिजिटल मार्केटप्लेस से जुड़ने के नए अवसर भी घोषित किए हैं।"
            )
        ),
        NewsArticle(
            id = "art_2",
            title = "IND vs AUS: भारत की शानदार जीत, सीरीज में 2-0 की अजेय बढ़त",
            subtitle = "भारत ने ऑस्ट्रेलिया के खिलाफ दूसरे वनडे में 6 विकेट से शानदार जीत दर्ज की। इसके साथ ही टीम इंडिया ने सीरीज में 2-0 की बढ़त बना ली है।",
            categoryId = "sports",
            categoryName = "Sports",
            source = "AI News Desk",
            author = "AI News Desk",
            authorRole = "Sports Bureau",
            publishedAgo = "5m ago",
            publishedDisplayDate = "29 Nov 2026 • 08:45 AM",
            readTimeMinutes = 2,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/15/Virat_Kohli_portrait.jpg/640px-Virat_Kohli_portrait.jpg",
            imageRes = R.drawable.img_news_ai_tech,
            coverGradientStart = Color(0xFF0B48B8),
            coverGradientEnd = Color(0xFF1459D9),
            isBreaking = true,
            isTrending = true,
            trendingRank = 1,
            readVelocity = "2.5M views",
            readerCount = "2.5M views",
            aiConfidenceScore = 99,
            neutralityLabel = "Live Match Report",
            aiSummaryConcise = listOf(
                "भारत ने ऑस्ट्रेलिया को दूसरे वनडे में 6 विकेट से हराकर 3 मैचों की सीरीज में 2-0 की अजेय बढ़त हासिल की।",
                "भारतीय टॉप ऑर्डर की तेज साझेदारी और डेथ ओवर्स की सटीक गेंदबाजी जीत की बड़ी वजह रही।",
                "रोहित शर्मा और शुभमन गिल ने शानदार अर्धशतकीय पारी खेली।"
            ),
            aiSummaryAnalytical = listOf(
                "India's middle-over spin control restricted Australia below par, setting up a clinical chase with 22 balls remaining."
            ),
            aiSummarySimple = listOf(
                "भारत ने ऑस्ट्रेलिया को दूसरे वनडे मैच में 6 विकेट से हराकर सीरीज अपने नाम कर ली है।"
            ),
            keyEntities = listOf("IND vs AUS", "Team India", "ODI Series", "Rohit Sharma"),
            bodyParagraphs = listOf(
                "भारत ने ऑस्ट्रेलिया के खिलाफ दूसरे वनडे में 6 विकेट से शानदार जीत दर्ज की है। इसके साथ ही भारत ने सीरीज में 2-0 की बढ़त बना ली है।",
                "लक्ष्य का पीछा करते हुए भारतीय बल्लेबाजों ने शुरुआत से ही आक्रामक रुख अपनाया। पावरप्ले में तेज रन गति ने ऑस्ट्रेलियाई गेंदबाजों पर दबाव बना दिया।",
                "इससे पहले भारतीय गेंदबाजों ने अंतिम 10 ओवरों में शानदार वापसी करते हुए ऑस्ट्रेलिया को बड़े स्कोर तक पहुंचने से रोका।"
            )
        ),
        NewsArticle(
            id = "art_3",
            title = "ISRO का नया मिशन सफल, अंतरिक्ष में बढ़ा भारत का मान",
            subtitle = "श्रीहरिकोटा से स्वदेशी रॉकेट ने अगली पीढ़ी के मौसम और कम्युनिकेशन सैटेलाइट को सटीक कक्षा में स्थापित किया।",
            categoryId = "science",
            categoryName = "Science",
            source = "ISRO Wire",
            author = "Dr. Vikram Nair",
            authorRole = "Space & Science Desk",
            publishedAgo = "32m ago",
            publishedDisplayDate = "28 Nov 2026 • 09:20 PM",
            readTimeMinutes = 4,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/b/bd/LVM3-M4_Chandrayaan-3_launch.jpg/640px-LVM3-M4_Chandrayaan-3_launch.jpg",
            imageRes = R.drawable.img_news_ai_tech,
            coverGradientStart = Color(0xFF0C4A6E),
            coverGradientEnd = Color(0xFF0284C7),
            isTrending = true,
            trendingRank = 3,
            readVelocity = "1.4M views",
            readerCount = "1.4M views",
            aiConfidenceScore = 97,
            neutralityLabel = "Verified · ISRO Telemetry",
            aiSummaryConcise = listOf(
                "ISRO ने श्रीहरिकोटा से अपने नए अर्थ-ऑब्जर्वेशन और नेविगेशन सैटेलाइट का सफल प्रक्षेपण किया।",
                "नया उपग्रह मानसून पूर्वानुमान और आपदा चेतावनी प्रणाली को और सटीक बनाएगा।",
                "स्वदेशी क्रायोजेनिक इंजन ने लगातार आठवीं सफल उड़ान पूरी की।"
            ),
            aiSummaryAnalytical = listOf(
                "Enhanced Ka-band payloads expand high-throughput rural broadband capacity across Himalayan and island territories."
            ),
            aiSummarySimple = listOf(
                "इसरो का नया रॉकेट लॉन्च पूरी तरह सफल रहा, जिससे मौसम की सही जानकारी और तेज इंटरनेट सेवाएं मिलेंगी।"
            ),
            keyEntities = listOf("ISRO", "Sriharikota", "Space Mission", "Cryogenic Engine"),
            bodyParagraphs = listOf(
                "भारतीय अंतरिक्ष अनुसंधान संगठन (ISRO) ने एक और ऐतिहासिक सफलता हासिल करते हुए श्रीहरिकोटा के सतीश धवन अंतरिक्ष केंद्र से नया सैटेलाइट मिशन सफलतापूर्वक लॉन्च किया।",
                "मिशन कंट्रोल के अनुसार, प्रक्षेपण के 18 मिनट बाद सैटेलाइट निर्धारित कक्षा में पहुंच गया और सभी सोलर पैनल सामान्य रूप से खुल गए।"
            )
        ),
        NewsArticle(
            id = "art_4",
            title = "शेयर बाजार में उतार-चढ़ाव, बैंकिंग और IT शेयरों में दिखी तेजी",
            subtitle = "वैश्विक संकेतों और मजबूत तिमाही नतीजों के चलते सेंसेक्स और निफ्टी में निवेशकों की मजबूत खरीदारी।",
            categoryId = "business",
            categoryName = "Business",
            source = "ET Markets",
            author = "Ananya Verma",
            authorRole = "Markets Editor",
            publishedAgo = "10m ago",
            publishedDisplayDate = "29 Nov 2026 • 08:15 AM",
            readTimeMinutes = 3,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/Bombay_Stock_Exchange_building.jpg/640px-Bombay_Stock_Exchange_building.jpg",
            imageRes = R.drawable.img_news_global_markets,
            coverGradientStart = Color(0xFF1E3A8A),
            coverGradientEnd = Color(0xFF2563EB),
            isBreaking = true,
            isTrending = true,
            trendingRank = 3,
            readVelocity = "1.2M views",
            readerCount = "1.2M views",
            aiConfidenceScore = 96,
            neutralityLabel = "Market Data · NSE/BSE",
            aiSummaryConcise = listOf(
                "सेंसेक्स शुरुआती उतार-चढ़ाव के बाद मजबूत बैंकिंग और टेक खरीदारी से हरे निशान में लौटा।",
                "विदेशी संस्थागत निवेशकों (FII) की वापसी से मिडकैप इंडेक्स में 1.4% की बढ़त।",
                "सोने की कीमतों में हल्की नरमी और रुपये में स्थिरता दर्ज की गई।"
            ),
            aiSummaryAnalytical = listOf(
                "Banking credit growth and IT order-book expansion supported benchmark resilience despite global bond volatility."
            ),
            aiSummarySimple = listOf(
                "आज शेयर बाजार में शुरुआत में उतार-चढ़ाव रहा, लेकिन बैंकिंग और IT कंपनियों के शेयर बढ़ने से बाजार मजबूत हुआ।"
            ),
            keyEntities = listOf("Sensex", "Nifty 50", "Banking Stocks", "IT Sector"),
            bodyParagraphs = listOf(
                "घरेलू शेयर बाजार में आज शुरुआती कारोबार के दौरान उतार-चढ़ाव देखा गया, लेकिन दिग्गज बैंकिंग और IT शेयरों में लिवाली से सेंसेक्स और निफ्टी ने मजबूती पकड़ ली।",
                "बाजार विशेषज्ञों का कहना है कि आगामी तिमाही नतीजों और मजबूत घरेलू मांग के कारण निवेशकों का भरोसा बना हुआ है।"
            )
        ),
        NewsArticle(
            id = "art_5",
            title = "देश के कई राज्यों में भारी बारिश का अलर्ट, मुंबई में स्कूल बंद",
            subtitle = "मौसम विभाग ने तटीय इलाकों के लिए ऑरेंज अलर्ट जारी किया, प्रशासन ने राहत टीमें तैनात कीं।",
            categoryId = "weather",
            categoryName = "Weather",
            source = "IMD Weather Wire",
            author = "Priya Nair",
            authorRole = "Weather & Civic Desk",
            publishedAgo = "1m ago",
            publishedDisplayDate = "29 Nov 2026 • 09:05 AM",
            readTimeMinutes = 2,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/14/Mumbai_skyline_Bandra_Worli_Sea_Link.jpg/640px-Mumbai_skyline_Bandra_Worli_Sea_Link.jpg",
            imageRes = R.drawable.img_news_climate_city,
            coverGradientStart = Color(0xFF0284C7),
            coverGradientEnd = Color(0xFF0F172A),
            isBreaking = true,
            isTrending = true,
            trendingRank = 4,
            readVelocity = "1.1M views",
            readerCount = "1.1M views",
            aiConfidenceScore = 97,
            neutralityLabel = "Official IMD Advisory",
            aiSummaryConcise = listOf(
                "मुंबई और कोंकण क्षेत्र में भारी बारिश के चलते आज सभी स्कूलों और कॉलेजों में अवकाश घोषित।",
                "लोकल ट्रेन सेवाएं कुछ रूट्स पर धीमी गति से चल रही हैं; यात्रियों को एडवाइजरी जारी।",
                "अगले 24 घंटों के लिए तटीय जिलों में तेज हवाओं और बारिश का अनुमान।"
            ),
            aiSummaryAnalytical = listOf(
                "Coastal low-pressure trough intensified overnight, prompting municipal storm-water pumping deployment."
            ),
            aiSummarySimple = listOf(
                "मुंबई में तेज बारिश के कारण आज स्कूल बंद हैं और मौसम विभाग ने लोगों को सतर्क रहने को कहा है।"
            ),
            keyEntities = listOf("IMD Alert", "Mumbai Rain", "School Holiday", "Weather"),
            bodyParagraphs = listOf(
                "भारतीय मौसम विभाग (IMD) द्वारा भारी बारिश की चेतावनी के बाद मुंबई और आसपास के उपनगरों में प्रशासन ने एहतियातन स्कूलों को बंद रखने का निर्णय लिया है।",
                "नागरिकों से अनावश्यक यात्रा से बचने और आधिकारिक ट्रैफिक अपडेट देखने की अपील की गई है।"
            )
        ),
        NewsArticle(
            id = "art_6",
            title = "नई AI टेक्नोलॉजी से बदलेगी दुनिया: स्मार्टफोन पर अब बिना इंटरनेट चलेगा स्मार्ट असिस्टेंट",
            subtitle = "नेक्स्ट-जेन ऑन-डिवाइस NPU चिप्स से रियल-टाइम अनुवाद और वॉइस न्यूज़ समरी सेकेंडों में उपलब्ध।",
            categoryId = "technology",
            categoryName = "Technology",
            source = "TechPulse India",
            author = "Siddharth Verma",
            authorRole = "Technology Editor",
            publishedAgo = "25m ago",
            publishedDisplayDate = "29 Nov 2026 • 07:50 AM",
            readTimeMinutes = 4,
            imageRes = R.drawable.img_news_ai_tech,
            coverGradientStart = Color(0xFF0F172A),
            coverGradientEnd = Color(0xFF0284C7),
            isTrending = true,
            trendingRank = 5,
            readVelocity = "980K views",
            readerCount = "980K views",
            aiConfidenceScore = 95,
            neutralityLabel = "Tech Review · Verified",
            aiSummaryConcise = listOf(
                "नए मोबाइल प्रोसेसर बिना क्लाउड के ही 12 भारतीय भाषाओं में तुरंत समाचार सारांश तैयार कर रहे हैं।",
                "डेटा पूरी तरह फोन के अंदर सुरक्षित रहने से प्राइवेसी कई गुना बढ़ गई है।",
                "बैटरी खपत में भी पिछले साल की तुलना में 40% कमी आई है।"
            ),
            aiSummaryAnalytical = listOf(
                "On-device NPU acceleration brings zero-latency multilingual synthesis to mid-range Android handsets."
            ),
            aiSummarySimple = listOf(
                "अब फोन में ही नया AI चिप बिना इंटरनेट के हिंदी और अन्य भाषाओं में खबरें समझा सकता है।"
            ),
            keyEntities = listOf("AI Technology", "On-Device AI", "Smartphones", "Privacy"),
            bodyParagraphs = listOf(
                "आर्टिफिशियल इंटेलिजेंस की दुनिया में एक बड़ा बदलाव आ रहा है। अब भारी AI मॉडल केवल बड़े डेटा सेंटर तक सीमित नहीं हैं, बल्कि आपके स्मार्टफोन के भीतर ही तेज़ी से काम कर रहे हैं।",
                "इस तकनीक से हिंदी, तमिल, मराठी और बंगाली जैसी भाषाओं में खबरें सुनना और समझना बेहद आसान हो गया है।"
            )
        ),
        NewsArticle(
            id = "art_7",
            title = "दिल्ली में बड़ी आग पर काबू, दमकल की 18 गाड़ियों ने बचाए कई लोग",
            subtitle = "तेज रेस्क्यू ऑपरेशन के बाद स्थिति नियंत्रण में, स्थानीय प्रशासन ने जांच के आदेश दिए।",
            categoryId = "national",
            categoryName = "National",
            source = "Delhi Live Wire",
            author = "Karan Malhotra",
            authorRole = "City Desk",
            publishedAgo = "2m ago",
            publishedDisplayDate = "29 Nov 2026 • 09:10 AM",
            readTimeMinutes = 2,
            imageRes = R.drawable.img_news_climate_city,
            coverGradientStart = Color(0xFFB80F0F),
            coverGradientEnd = Color(0xFF1E293B),
            isBreaking = true,
            readerCount = "890K views",
            aiConfidenceScore = 94,
            neutralityLabel = "Emergency Dispatch",
            aiSummaryConcise = listOf(
                "दिल्ली के इंडस्ट्रियल इलाके में लगी आग पर फायर ब्रिगेड की 18 गाड़ियों ने काबू पा लिया।",
                "समय रहते इमारत खाली कराए जाने से बड़ा हादसा टल गया।",
                "फायर सेफ्टी ऑडिट के लिए विशेष जांच समिति गठित की गई है।"
            ),
            aiSummaryAnalytical = listOf(
                "Rapid fire-service dispatch prevented spread to adjacent warehouses; safety compliance audit ordered."
            ),
            aiSummarySimple = listOf(
                "दिल्ली में लगी आग को दमकल विभाग ने समय रहते बुझा दिया और सभी लोग सुरक्षित हैं।"
            ),
            keyEntities = listOf("Delhi Fire Service", "Breaking News", "Safety Audit"),
            bodyParagraphs = listOf(
                "दिल्ली में सुबह तड़के एक व्यावसायिक इमारत में लगी आग पर दमकल विभाग की मुस्तैदी से समय रहते काबू पा लिया गया।",
                "अधिकारियों के मुताबिक कूलिंग का काम जारी है और किसी भी व्यक्ति के गंभीर रूप से घायल होने की सूचना नहीं है।"
            )
        ),
        NewsArticle(
            id = "art_8",
            title = "नई फिल्म का धमाकेदार ट्रेलर रिलीज, 24 घंटे में 3 करोड़ से ज्यादा व्यूज",
            subtitle = "फैंस के बीच जबरदस्त क्रेज, म्यूजिक और सिनेमैटोग्राफी की सोशल मीडिया पर जमकर तारीफ।",
            categoryId = "entertainment",
            categoryName = "Entertainment",
            source = "Cinema Wire",
            author = "Meera Kapoor",
            authorRole = "Entertainment Desk",
            publishedAgo = "1h ago",
            publishedDisplayDate = "26 Nov 2026 • 06:15 PM",
            readTimeMinutes = 3,
            imageRes = R.drawable.img_onboarding_ai,
            coverGradientStart = Color(0xFF312E81),
            coverGradientEnd = Color(0xFF7C3AED),
            isTrending = true,
            trendingRank = 5,
            readVelocity = "980K views",
            readerCount = "980K views",
            aiConfidenceScore = 92,
            neutralityLabel = "Entertainment Desk",
            aiSummaryConcise = listOf(
                "साल की सबसे बड़ी एक्शन-ड्रामा फिल्म का ट्रेलर रिलीज होते ही ट्रेंडिंग नंबर 1 पर पहुंच गया।",
                "फिल्म अगले महीने देशभर में हिंदी, तमिल और तेलुगु में रिलीज होगी।"
            ),
            aiSummaryAnalytical = listOf(
                "Pan-India multilingual release strategy drives record advance trailer engagement."
            ),
            aiSummarySimple = listOf(
                "नई बॉलीवुड फिल्म के ट्रेलर को दर्शकों ने खूब पसंद किया और यह सोशल मीडिया पर ट्रेंड कर रहा है।"
            ),
            keyEntities = listOf("Cinema", "Trailer Release", "Box Office"),
            bodyParagraphs = listOf(
                "सिनेमा प्रेमियों के लिए बड़ी खबर है। बहुप्रतीक्षित फिल्म का आधिकारिक ट्रेलर जारी कर दिया गया है, जिसे कुछ ही घंटों में करोड़ों लोगों ने देखा।"
            )
        )
    )

    val breakingAlerts = listOf(
        BreakingAlert(
            id = "brk_1",
            articleId = "art_1",
            headline = "PM Modi Announces New Development Plan for India — 2047 Roadmap",
            region = "National",
            categoryName = "Politics",
            timeAgo = "1 min ago",
            imageUrl = articles[0].imageUrl,
            imageRes = R.drawable.img_news_climate_city,
            severity = AlertSeverity.CRITICAL,
            summary = "Major national infrastructure, green energy & youth skill push announced for Viksit Bharat."
        ),
        BreakingAlert(
            id = "brk_2",
            articleId = "art_7",
            headline = "दिल्ली में बड़ी आग पर काबू, रेस्क्यू टीम मौके पर तैनात",
            region = "Delhi",
            categoryName = "National",
            timeAgo = "2 min ago",
            imageRes = R.drawable.img_news_climate_city,
            severity = AlertSeverity.CRITICAL,
            summary = "18 fire tenders brought the industrial blaze under control with safe evacuation."
        ),
        BreakingAlert(
            id = "brk_3",
            articleId = "art_5",
            headline = "मुंबई में भारी बारिश, स्कूल बंद — मौसम विभाग का अलर्ट",
            region = "Mumbai",
            categoryName = "Weather",
            timeAgo = "5 min ago",
            imageUrl = articles[4].imageUrl,
            imageRes = R.drawable.img_news_climate_city,
            severity = AlertSeverity.DEVELOPING,
            summary = "IMD issues orange alert across Mumbai coastal belt; schools closed today."
        ),
        BreakingAlert(
            id = "brk_4",
            articleId = "art_2",
            headline = "भारत-ऑस्ट्रेलिया मैच में भारत की जीत, सीरीज में 2-0 की बढ़त",
            region = "Sports",
            categoryName = "Sports",
            timeAgo = "8 min ago",
            imageUrl = articles[1].imageUrl,
            imageRes = R.drawable.img_news_ai_tech,
            severity = AlertSeverity.UPDATE,
            summary = "Team India chased down the target with 6 wickets to spare."
        ),
        BreakingAlert(
            id = "brk_5",
            articleId = "art_4",
            headline = "शेयर बाजार में उतार-चढ़ाव, बैंकिंग शेयरों में मजबूत रिकवरी",
            region = "Markets",
            categoryName = "Business",
            timeAgo = "10 min ago",
            imageUrl = articles[3].imageUrl,
            imageRes = R.drawable.img_news_global_markets,
            severity = AlertSeverity.UPDATE,
            summary = "Sensex & Nifty rebound on strong institutional buying."
        )
    )

    val initialNotifications = listOf(
        NotificationItem(
            id = "notif_1",
            title = "दिल्ली में बड़ी आग पर काबू, रेस्क्यू ऑपरेशन जारी",
            categoryLabel = "Breaking",
            body = "दमकल की 18 गाड़ियां मौके पर, स्थिति नियंत्रण में।",
            timeAgo = "5 min ago",
            group = "Today",
            type = NotificationType.BREAKING,
            isUnread = true,
            linkedArticleId = "art_7",
            opensBreaking = true
        ),
        NotificationItem(
            id = "notif_2",
            title = "IND vs AUS: भारत की शानदार जीत, 2-0 की बढ़त",
            categoryLabel = "Sports",
            body = "रोहित शर्मा और शुभमन गिल की शानदार बल्लेबाजी।",
            timeAgo = "18 min ago",
            group = "Today",
            type = NotificationType.TOPIC,
            isUnread = true,
            linkedArticleId = "art_2"
        ),
        NotificationItem(
            id = "notif_3",
            title = "नई AI टेक्नोलॉजी से बदलेगी दुनिया",
            categoryLabel = "Technology",
            body = "स्मार्टफोन पर अब बिना इंटरनेट चलेगा AI न्यूज़ असिस्टेंट।",
            timeAgo = "42 min ago",
            group = "Today",
            type = NotificationType.AI_DIGEST,
            isUnread = true,
            linkedArticleId = "art_6"
        ),
        NotificationItem(
            id = "notif_4",
            title = "ISRO का नया मिशन सफल, अंतरिक्ष में बढ़ा मान",
            categoryLabel = "Science",
            body = "श्रीहरिकोटा से सफल प्रक्षेपण की पूरी रिपोर्ट पढ़ें।",
            timeAgo = "Yesterday",
            group = "Earlier",
            type = NotificationType.AI_DIGEST,
            isUnread = false,
            linkedArticleId = "art_3"
        )
    )

    val aiSearchSuggestions = listOf(
        "IND vs AUS",
        "PM Modi",
        "Budget 2026",
        "Weather",
        "Stock Market",
        "ISRO"
    )

    val trendingSearchTopics = listOf(
        "India",
        "Sports",
        "Technology"
    )
}
