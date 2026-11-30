package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.model.LiveChannel
import com.example.model.VideoNewsItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

class LiveMediaRepository {

    private val client = OkHttpClient.Builder()
        .connectTimeout(6, TimeUnit.SECONDS)
        .readTimeout(6, TimeUnit.SECONDS)
        .build()

    val defaultChannels: List<LiveChannel> = listOf(
        LiveChannel(
            id = "ch_dd_news",
            name = "DD News Live",
            shortBadge = "DD",
            currentProgram = "मुख्य समाचार · National Prime Bulletin",
            language = "Hindi",
            viewersCount = "48.2K watching",
            streamUrl = "https://d35j504z0x2vu2.cloudfront.net/v1/master/0bc8e8376bd8417a1b6761138aa41c26c7309312/dd-news/master.m3u8",
            fallbackMp4Url = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
            accentStart = Color(0xFFB91C1C),
            accentEnd = Color(0xFFEA580C)
        ),
        LiveChannel(
            id = "ch_dw",
            name = "DW News Global",
            shortBadge = "DW",
            currentProgram = "Global Business, AI & World Headlines",
            language = "English",
            viewersCount = "31.5K watching",
            streamUrl = "https://dwamdstream102.akamaized.net/hls/live/2015525/dwstream102/index.m3u8",
            fallbackMp4Url = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4",
            accentStart = Color(0xFF071E66),
            accentEnd = Color(0xFF0B48B8)
        ),
        LiveChannel(
            id = "ch_france24",
            name = "France 24 Live",
            shortBadge = "F24",
            currentProgram = "International Affairs & Tech Dispatch",
            language = "English",
            viewersCount = "22.9K watching",
            streamUrl = "https://static.france24.com/live/F24_EN_HI_HLS/live_tv.m3u8",
            fallbackMp4Url = "https://storage.googleapis.com/gtv-videos-bucket/sample/WeAreGoingOnBullrun.mp4",
            accentStart = Color(0xFF0284C7),
            accentEnd = Color(0xFF1D4ED8)
        ),
        LiveChannel(
            id = "ch_aljazeera",
            name = "Al Jazeera Live",
            shortBadge = "AJE",
            currentProgram = "Live World Coverage & Economy",
            language = "English",
            viewersCount = "29.4K watching",
            streamUrl = "https://live-hls-web-aje.getaj.net/AJE/01.m3u8",
            fallbackMp4Url = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4",
            accentStart = Color(0xFF92400E),
            accentEnd = Color(0xFFD97706)
        ),
        LiveChannel(
            id = "ch_sansad",
            name = "Sansad TV Wire",
            shortBadge = "STV",
            currentProgram = "संसद व राष्ट्रीय नीति विशेष बुलेटिन",
            language = "Hindi",
            viewersCount = "19.1K watching",
            streamUrl = "https://d35j504z0x2vu2.cloudfront.net/v1/master/0bc8e8376bd8417a1b6761138aa41c26c7309312/sansad-tv-1/master.m3u8",
            fallbackMp4Url = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoy.mp4",
            accentStart = Color(0xFF065F46),
            accentEnd = Color(0xFF059669)
        )
    )

    val defaultVideoBulletins: List<VideoNewsItem> = listOf(
        VideoNewsItem(
            id = "vid_1",
            title = "PM मोदी का 2047 विकास रोडमैप: इंफ्रास्ट्रक्चर और डिजिटल इंडिया पर बड़ी घोषणा",
            categoryName = "Politics",
            source = "AI News Video Desk",
            duration = "02:18",
            views = "1.4M views",
            publishedAgo = "15m ago",
            thumbnailUrl = NewsFixtures.articles[0].imageUrl,
            thumbnailRes = R.drawable.img_news_climate_city,
            videoUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
            fallbackUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4",
            linkedArticleId = "art_1"
        ),
        VideoNewsItem(
            id = "vid_2",
            title = "IND vs AUS हाइलाइट्स: टीम इंडिया की 6 विकेट से जीत, देखें विनिंग शॉट्स",
            categoryName = "Sports",
            source = "Sports Wire TV",
            duration = "03:45",
            views = "2.8M views",
            publishedAgo = "28m ago",
            thumbnailUrl = NewsFixtures.articles[1].imageUrl,
            thumbnailRes = R.drawable.img_news_ai_tech,
            videoUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4",
            fallbackUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
            linkedArticleId = "art_2"
        ),
        VideoNewsItem(
            id = "vid_3",
            title = "ISRO लॉन्चपैड एक्सक्लूसिव: श्रीहरिकोटा से रॉकेट लॉन्च का पूरा वीडियो",
            categoryName = "Science",
            source = "ISRO Live Feed",
            duration = "01:54",
            views = "1.1M views",
            publishedAgo = "1h ago",
            thumbnailUrl = NewsFixtures.articles[2].imageUrl,
            thumbnailRes = R.drawable.img_news_ai_tech,
            videoUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4",
            fallbackUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoy.mp4",
            linkedArticleId = "art_3"
        ),
        VideoNewsItem(
            id = "vid_4",
            title = "Sensex & Nifty Closing Bell: बैंकिंग और IT शेयरों की तेजी का पूरा विश्लेषण",
            categoryName = "Business",
            source = "ET Markets Live",
            duration = "02:40",
            views = "640K views",
            publishedAgo = "2h ago",
            thumbnailUrl = NewsFixtures.articles[3].imageUrl,
            thumbnailRes = R.drawable.img_news_global_markets,
            videoUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/WeAreGoingOnBullrun.mp4",
            fallbackUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
            linkedArticleId = "art_4"
        ),
        // Short News Reels (9:16 style quick video updates)
        VideoNewsItem(
            id = "short_1",
            title = "60 सेकेंड में जानें: मुंबई भारी बारिश अलर्ट और स्कूल छुट्टी अपडेट",
            categoryName = "Weather",
            source = "AI News Shorts",
            duration = "00:58",
            views = "920K",
            publishedAgo = "10m ago",
            thumbnailUrl = NewsFixtures.articles[4].imageUrl,
            thumbnailRes = R.drawable.img_news_climate_city,
            videoUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerMeltdowns.mp4",
            fallbackUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
            isShort = true,
            linkedArticleId = "art_5"
        ),
        VideoNewsItem(
            id = "short_2",
            title = "On-Device AI Chips: बिना इंटरनेट चलेगा स्मार्ट असिस्टेंट",
            categoryName = "Technology",
            source = "Tech Shorts",
            duration = "00:45",
            views = "780K",
            publishedAgo = "35m ago",
            thumbnailRes = R.drawable.img_news_ai_tech,
            videoUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoy.mp4",
            fallbackUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4",
            isShort = true,
            linkedArticleId = "art_6"
        ),
        VideoNewsItem(
            id = "short_3",
            title = "बॉलीवुड नई फिल्म ट्रेलर ने तोड़े सभी व्यूज रिकॉर्ड",
            categoryName = "Entertainment",
            source = "Cinema Shorts",
            duration = "00:52",
            views = "1.6M",
            publishedAgo = "1h ago",
            thumbnailRes = R.drawable.img_onboarding_ai,
            videoUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4",
            fallbackUrl = "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
            isShort = true,
            linkedArticleId = "art_8"
        )
    )

    /**
     * Fetches verified HTTPS .m3u8 live news streams from iptv-org's public news playlist
     * to enrich default channels with up-to-date live stream URLs when connected.
     */
    suspend fun fetchLiveNewsPlaylist(): List<LiveChannel> = withContext(Dispatchers.IO) {
        val m3uText = runCatching {
            val req = Request.Builder()
                .url("https://iptv-org.github.io/iptv/categories/news.m3u")
                .header("User-Agent", "AINewsAndroid/1.0")
                .build()
            client.newCall(req).execute().use { resp ->
                if (resp.isSuccessful) resp.body?.string() else null
            }
        }.getOrNull() ?: return@withContext defaultChannels

        val discovered = mutableMapOf<String, String>()
        val lines = m3uText.lines()
        var currentName = ""
        for (line in lines) {
            val trimmed = line.trim()
            if (trimmed.startsWith("#EXTINF", ignoreCase = true)) {
                currentName = trimmed.substringAfterLast(",").trim()
            } else if (trimmed.startsWith("https://") && trimmed.contains(".m3u8") && currentName.isNotBlank()) {
                val lower = currentName.lowercase()
                when {
                    lower.contains("dd news") && !discovered.containsKey("ch_dd_news") ->
                        discovered["ch_dd_news"] = trimmed
                    (lower.contains("dw english") || lower.contains("dw news")) && !discovered.containsKey("ch_dw") ->
                        discovered["ch_dw"] = trimmed
                    lower.contains("france 24 english") && !discovered.containsKey("ch_france24") ->
                        discovered["ch_france24"] = trimmed
                    lower.contains("al jazeera english") && !discovered.containsKey("ch_aljazeera") ->
                        discovered["ch_aljazeera"] = trimmed
                    lower.contains("sansad") && !discovered.containsKey("ch_sansad") ->
                        discovered["ch_sansad"] = trimmed
                }
                currentName = ""
            }
        }

        defaultChannels.map { channel ->
            val freshUrl = discovered[channel.id]
            if (freshUrl != null) channel.copy(streamUrl = freshUrl) else channel
        }
    }
}
