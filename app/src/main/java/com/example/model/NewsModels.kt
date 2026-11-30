package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

enum class ThemeMode(val label: String) {
    SYSTEM("System"),
    LIGHT("Light"),
    DARK("Dark")
}

enum class FontScaleOption(val label: String, val multiplier: Float) {
    COMPACT("Small", 0.90f),
    STANDARD("Medium", 1.0f),
    LARGE("Large", 1.18f)
}

enum class AiToneOption(val label: String, val description: String) {
    CONCISE("Concise", "3 crisp bullet takeaways"),
    ANALYTICAL("Analytical", "Market & policy implications"),
    ELI5("Simple", "Plain-language breakdown")
}

enum class AlertSeverity(val label: String) {
    CRITICAL("LIVE"),
    DEVELOPING("BREAKING"),
    UPDATE("UPDATE")
}

enum class NotificationType(val label: String) {
    BREAKING("Alerts"),
    AI_DIGEST("News"),
    TOPIC("Topics")
}

enum class CategorySortOption(val label: String) {
    LATEST("Latest"),
    TOP_AI("Top Pick"),
    MOST_READ("Most Read")
}

enum class TrendingWindow(val label: String) {
    ALL("All"),
    POLITICS("Politics"),
    SPORTS("Sports"),
    BUSINESS("Business")
}

enum class VideoFilterTab(val label: String) {
    ALL("All"),
    LIVE_TV("Live TV"),
    BULLETINS("Bulletins"),
    SHORTS("Short Reels")
}

data class LiveChannel(
    val id: String,
    val name: String,
    val shortBadge: String,
    val currentProgram: String,
    val language: String,
    val viewersCount: String,
    val streamUrl: String,
    val fallbackMp4Url: String,
    val accentStart: Color,
    val accentEnd: Color,
    val isLive: Boolean = true
)

data class VideoNewsItem(
    val id: String,
    val title: String,
    val categoryName: String,
    val source: String,
    val duration: String,
    val views: String,
    val publishedAgo: String,
    val thumbnailUrl: String? = null,
    @DrawableRes val thumbnailRes: Int? = null,
    val videoUrl: String,
    val fallbackUrl: String,
    val isShort: Boolean = false,
    val linkedArticleId: String = "art_1"
)

data class NewsCategory(
    val id: String,
    val name: String,
    val subtitle: String,
    val articleCount: Int,
    val accentStart: Color,
    val accentEnd: Color,
    val iconKey: String,
    val googleTopicCode: String? = null
)

data class NewsArticle(
    val id: String,
    val title: String,
    val subtitle: String,
    val categoryId: String,
    val categoryName: String,
    val source: String,
    val author: String,
    val authorRole: String,
    val publishedAgo: String,
    val publishedDisplayDate: String,
    val readTimeMinutes: Int,
    val imageUrl: String? = null,
    @DrawableRes val imageRes: Int? = null,
    val articleUrl: String? = null,
    val videoUrl: String? = null,
    val coverGradientStart: Color,
    val coverGradientEnd: Color,
    val isBreaking: Boolean = false,
    val isTrending: Boolean = false,
    val trendingRank: Int? = null,
    val readVelocity: String = "",
    val readerCount: String = "1.2M views",
    val aiConfidenceScore: Int = 96,
    val neutralityLabel: String = "Verified · Google News",
    val aiSummaryConcise: List<String>,
    val aiSummaryAnalytical: List<String>,
    val aiSummarySimple: List<String>,
    val keyEntities: List<String>,
    val bodyParagraphs: List<String>
)

data class BreakingAlert(
    val id: String,
    val articleId: String,
    val headline: String,
    val region: String,
    val categoryName: String,
    val timeAgo: String,
    val imageUrl: String? = null,
    @DrawableRes val imageRes: Int? = null,
    val severity: AlertSeverity,
    val summary: String
)

data class NotificationItem(
    val id: String,
    val title: String,
    val categoryLabel: String,
    val body: String,
    val timeAgo: String,
    val group: String,
    val type: NotificationType,
    val isUnread: Boolean,
    val linkedArticleId: String? = null,
    val opensBreaking: Boolean = false
)

data class OnboardingSlide(
    val title: String,
    val subtitle: String,
    val badge: String,
    val isTopicPicker: Boolean = false
)

data class UserProfile(
    val name: String = "Rohit Sharma",
    val handle: String = "@rohit.news",
    val email: String = "rohit@gmail.com",
    val preferredLanguage: String = "Hindi",
    val isGuest: Boolean = false,
    val isPremium: Boolean = true,
    val articlesRead: Int = 48,
    val dayStreak: Int = 9,
    val minutesSavedByAi: Int = 135
)

data class UserPreferences(
    val hasCompletedOnboarding: Boolean = true,
    val isLoggedIn: Boolean = false,
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val fontScale: FontScaleOption = FontScaleOption.STANDARD,
    val aiTone: AiToneOption = AiToneOption.CONCISE,
    val autoAiSummary: Boolean = true,
    val autoPlayAudio: Boolean = false,
    val breakingPushEnabled: Boolean = true,
    val morningDigestEnabled: Boolean = true,
    val topicUpdatesEnabled: Boolean = false,
    val followedCategoryIds: Set<String> = setOf("national", "sports", "business", "technology"),
    val bookmarkedArticleIds: Set<String> = setOf("art_1", "art_2", "art_3", "art_4", "art_5")
)
