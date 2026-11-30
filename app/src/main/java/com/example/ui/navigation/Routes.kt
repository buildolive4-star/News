package com.example.ui.navigation

object Routes {
    // 1. Splash Screen
    const val SPLASH = "splash"
    // 2. Onboarding
    const val ONBOARDING = "onboarding"
    // 3. Login
    const val LOGIN = "login"
    // 4. Signup
    const val SIGNUP = "signup"
    // 5. Home
    const val HOME = "home"
    // 6. Search News
    const val SEARCH_NEWS = "search_news"
    // 7. All Categories
    const val ALL_CATEGORIES = "all_categories"
    // 8. Category News
    const val CATEGORY_NEWS_PATTERN = "category_news/{categoryId}"
    fun categoryNews(categoryId: String): String = "category_news/$categoryId"
    // 9. News Details
    const val NEWS_DETAILS_PATTERN = "news_details/{articleId}"
    fun newsDetails(articleId: String): String = "news_details/$articleId"
    // 10. Breaking News
    const val BREAKING_NEWS = "breaking_news"
    // 11. Trending News
    const val TRENDING_NEWS = "trending_news"
    // 12. Bookmarks
    const val BOOKMARKS = "bookmarks"
    // 13. Notifications
    const val NOTIFICATIONS = "notifications"
    // 14. User Profile
    const val USER_PROFILE = "user_profile"
    // 15. Settings
    const val SETTINGS = "settings"
    // 16. Live TV & Video News
    const val LIVE_VIDEO = "live_video"

    val bottomNavRoutes = setOf(
        HOME,
        LIVE_VIDEO,
        SEARCH_NEWS,
        BOOKMARKS,
        USER_PROFILE
    )
}

data class PrototypeScreenEntry(
    val number: Int,
    val name: String,
    val route: String,
    val subtitle: String
)

val AllUserPanelScreens = listOf(
    PrototypeScreenEntry(1, "Splash Screen", Routes.SPLASH, "AI News globe & city skyline"),
    PrototypeScreenEntry(2, "Onboarding", Routes.ONBOARDING, "3-step tour & topic picker"),
    PrototypeScreenEntry(3, "Login", Routes.LOGIN, "Login / Sign Up segmented card"),
    PrototypeScreenEntry(4, "Signup", Routes.SIGNUP, "Create account & language"),
    PrototypeScreenEntry(5, "Home", Routes.HOME, "Breaking ticker, Videos & Google News"),
    PrototypeScreenEntry(6, "Search News", Routes.SEARCH_NEWS, "Trending & Recent Google Search"),
    PrototypeScreenEntry(7, "All Categories", Routes.ALL_CATEGORIES, "15-category 3-column grid"),
    PrototypeScreenEntry(8, "Category News", Routes.categoryNews("sports"), "Live Google News topic wire"),
    PrototypeScreenEntry(9, "News Details", Routes.newsDetails("art_2"), "Video, सुनें खबर TTS & A-/A+"),
    PrototypeScreenEntry(10, "Breaking News", Routes.BREAKING_NEWS, "Red LIVE header & Live TV link"),
    PrototypeScreenEntry(11, "Trending News", Routes.TRENDING_NEWS, "Numbered view-count leaderboard"),
    PrototypeScreenEntry(12, "Bookmarks", Routes.BOOKMARKS, "All / News filter & saved list"),
    PrototypeScreenEntry(13, "Notifications", Routes.NOTIFICATIONS, "All / News / Alerts inbox"),
    PrototypeScreenEntry(14, "User Profile", Routes.USER_PROFILE, "Blue header, Premium badge & menu"),
    PrototypeScreenEntry(15, "Settings", Routes.SETTINGS, "Light default, Language & Toggles"),
    PrototypeScreenEntry(16, "Live TV & Video", Routes.LIVE_VIDEO, "ExoPlayer Live News & Short Reels")
)
