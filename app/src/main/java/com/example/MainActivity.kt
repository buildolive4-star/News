package com.example

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LiveTv
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.model.NewsArticle
import com.example.ui.components.AiNewsCompactLogo
import com.example.ui.components.PrototypeScreenDirectorySheet
import com.example.ui.navigation.Routes
import com.example.ui.screens.AllCategoriesScreen
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.BreakingNewsScreen
import com.example.ui.screens.CategoryNewsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LiveVideoScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.NewsDetailsScreen
import com.example.ui.screens.NotificationsScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.SearchNewsScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SignupScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.TrendingNewsScreen
import com.example.ui.screens.UserProfileScreen
import com.example.ui.theme.BrandBreakingRed
import com.example.ui.theme.BrandCobaltBlue
import com.example.ui.theme.PulseWireTheme
import com.example.viewmodel.NewsViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: NewsViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            PulseWireTheme(themeMode = uiState.preferences.themeMode) {
                AiNewsApp(viewModel = viewModel)
            }
        }
    }
}

private data class BottomNavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val highlightRedWhenActive: Boolean = false
)

// 5-Tab Bottom Bar: Home, Live TV, Search, Bookmark, Profile
private val PrimaryTabs = listOf(
    BottomNavTab(Routes.HOME, "Home", Icons.Filled.Home, Icons.Outlined.Home),
    BottomNavTab(Routes.LIVE_VIDEO, "Live TV", Icons.Filled.LiveTv, Icons.Outlined.LiveTv, highlightRedWhenActive = true),
    BottomNavTab(Routes.SEARCH_NEWS, "Search", Icons.Filled.Search, Icons.Outlined.Search),
    BottomNavTab(Routes.BOOKMARKS, "Bookmark", Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder, highlightRedWhenActive = true),
    BottomNavTab(Routes.USER_PROFILE, "Profile", Icons.Filled.Person, Icons.Outlined.Person, highlightRedWhenActive = true)
)

@Composable
fun AiNewsApp(viewModel: NewsViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showPrimaryNav = currentRoute in Routes.bottomNavRoutes

    val snackbarHostState = remember { SnackbarHostState() }
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var showScreenDirectory by remember { mutableStateOf(false) }

    val handleBookmarkToggle: (String) -> Unit = { articleId ->
        val added = viewModel.toggleBookmark(articleId)
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            if (added) {
                snackbarHostState.showSnackbar("Saved to Bookmarks", duration = SnackbarDuration.Short)
            } else {
                val res = snackbarHostState.showSnackbar(
                    message = "Removed from Bookmarks",
                    actionLabel = "Undo",
                    duration = SnackbarDuration.Short
                )
                if (res == SnackbarResult.ActionPerformed) {
                    viewModel.undoRemoveBookmark()
                }
            }
        }
    }

    val navigateToTopTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = currentRoute == Routes.HOME,
        drawerContent = {
            ModalDrawerSheet(modifier = Modifier.width(280.dp)) {
                Spacer(modifier = Modifier.height(16.dp))
                AiNewsCompactLogo(modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp))
                Spacer(modifier = Modifier.height(8.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(8.dp))
                NavigationDrawerItem(
                    label = { Text("Live TV & Video News") },
                    selected = currentRoute == Routes.LIVE_VIDEO,
                    icon = { Icon(Icons.Filled.LiveTv, contentDescription = null, tint = BrandBreakingRed) },
                    onClick = {
                        scope.launch { drawerState.close() }
                        navigateToTopTab(Routes.LIVE_VIDEO)
                    }
                )
                NavigationDrawerItem(
                    label = { Text("Breaking News") },
                    selected = currentRoute == Routes.BREAKING_NEWS,
                    icon = { Icon(Icons.Filled.Bolt, contentDescription = null, tint = BrandBreakingRed) },
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate(Routes.BREAKING_NEWS)
                    }
                )
                NavigationDrawerItem(
                    label = { Text("Trending News") },
                    selected = currentRoute == Routes.TRENDING_NEWS,
                    icon = { Icon(Icons.Filled.Whatshot, contentDescription = null, tint = BrandBreakingRed) },
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate(Routes.TRENDING_NEWS)
                    }
                )
                NavigationDrawerItem(
                    label = { Text("All Categories (15)") },
                    selected = currentRoute == Routes.ALL_CATEGORIES,
                    icon = { Icon(Icons.Filled.GridView, contentDescription = null, tint = BrandCobaltBlue) },
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate(Routes.ALL_CATEGORIES)
                    }
                )
                NavigationDrawerItem(
                    label = { Text("Notifications (${uiState.unreadNotificationsCount})") },
                    selected = currentRoute == Routes.NOTIFICATIONS,
                    icon = { Icon(Icons.Filled.Notifications, contentDescription = null) },
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate(Routes.NOTIFICATIONS)
                    }
                )
                NavigationDrawerItem(
                    label = { Text("Settings") },
                    selected = currentRoute == Routes.SETTINGS,
                    icon = { Icon(Icons.Filled.Settings, contentDescription = null) },
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate(Routes.SETTINGS)
                    }
                )
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                NavigationDrawerItem(
                    label = { Text("All 16 User Screens") },
                    selected = false,
                    icon = { Icon(Icons.Filled.Explore, contentDescription = null, tint = BrandCobaltBlue) },
                    onClick = {
                        scope.launch { drawerState.close() }
                        showScreenDirectory = true
                    }
                )
            }
        }
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 600.dp

            Scaffold(
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                bottomBar = {
                    if (showPrimaryNav && !useNavRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 2.dp
                        ) {
                            PrimaryTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                val activeColor = if (tab.highlightRedWhenActive) BrandBreakingRed else BrandCobaltBlue
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateToTopTab(tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label, maxLines = 1) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = activeColor,
                                        selectedTextColor = activeColor,
                                        indicatorColor = Color.Transparent
                                    ),
                                    modifier = Modifier.testTag("nav_tab_${tab.route}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (showPrimaryNav && useNavRail) {
                        NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
                            PrimaryTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateToTopTab(tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label) },
                                    modifier = Modifier.testTag("rail_tab_${tab.route}")
                                )
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = Routes.SPLASH,
                        modifier = Modifier.weight(1f)
                    ) {
                        // 1. Splash Screen
                        composable(Routes.SPLASH) {
                            SplashScreen(
                                isHydrated = uiState.isHydrated,
                                hasCompletedOnboarding = uiState.preferences.hasCompletedOnboarding,
                                isLoggedIn = uiState.preferences.isLoggedIn,
                                onNavigateToOnboarding = {
                                    navController.navigate(Routes.ONBOARDING) {
                                        popUpTo(Routes.SPLASH) { inclusive = true }
                                    }
                                },
                                onNavigateToLogin = {
                                    navController.navigate(Routes.LOGIN) {
                                        popUpTo(Routes.SPLASH) { inclusive = true }
                                    }
                                },
                                onNavigateToHome = {
                                    navController.navigate(Routes.HOME) {
                                        popUpTo(Routes.SPLASH) { inclusive = true }
                                    }
                                }
                            )
                        }

                        // 2. Onboarding
                        composable(Routes.ONBOARDING) {
                            OnboardingScreen(
                                categories = uiState.categories,
                                followedCategoryIds = uiState.preferences.followedCategoryIds,
                                onToggleCategory = viewModel::toggleFollowCategory,
                                onFinishToLogin = {
                                    viewModel.completeOnboarding()
                                    navController.navigate(Routes.LOGIN) {
                                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                                    }
                                },
                                onSkipToGuestHome = {
                                    viewModel.continueAsGuest()
                                    navController.navigate(Routes.HOME) {
                                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                                    }
                                }
                            )
                        }

                        // 3. Login
                        composable(Routes.LOGIN) {
                            LoginScreen(
                                onSignIn = { email ->
                                    viewModel.signIn(email)
                                    navController.navigate(Routes.HOME) {
                                        popUpTo(Routes.LOGIN) { inclusive = true }
                                    }
                                },
                                onSignUp = { name, email, lang ->
                                    viewModel.signUp(name, email, lang)
                                    navController.navigate(Routes.HOME) {
                                        popUpTo(Routes.LOGIN) { inclusive = true }
                                    }
                                },
                                onContinueAsGuest = {
                                    viewModel.continueAsGuest()
                                    navController.navigate(Routes.HOME) {
                                        popUpTo(Routes.LOGIN) { inclusive = true }
                                    }
                                },
                                onNavigateToSignup = { navController.navigate(Routes.SIGNUP) }
                            )
                        }

                        // 4. Signup
                        composable(Routes.SIGNUP) {
                            SignupScreen(
                                onCreateAccount = { name, email, lang ->
                                    viewModel.signUp(name, email, lang)
                                    navController.navigate(Routes.HOME) {
                                        popUpTo(Routes.LOGIN) { inclusive = true }
                                    }
                                },
                                onBackToLogin = { navController.popBackStack() }
                            )
                        }

                        // 5. Home
                        composable(Routes.HOME) {
                            HomeScreen(
                                uiState = uiState,
                                onOpenDrawer = { scope.launch { drawerState.open() } },
                                onRefreshGoogleNews = {
                                    viewModel.refreshFromGoogleNews()
                                    viewModel.refreshLiveMediaChannels()
                                },
                                onOpenNotifications = { navController.navigate(Routes.NOTIFICATIONS) },
                                onOpenAllCategories = { navController.navigate(Routes.ALL_CATEGORIES) },
                                onOpenCategory = { catId -> navController.navigate(Routes.categoryNews(catId)) },
                                onOpenBreaking = { navController.navigate(Routes.BREAKING_NEWS) },
                                onOpenTrending = { navController.navigate(Routes.TRENDING_NEWS) },
                                onOpenLiveVideo = { navigateToTopTab(Routes.LIVE_VIDEO) },
                                onWatchVideoItem = { video ->
                                    viewModel.selectVideoBulletin(video)
                                    navigateToTopTab(Routes.LIVE_VIDEO)
                                },
                                onOpenArticle = { id -> navController.navigate(Routes.newsDetails(id)) },
                                onToggleBookmark = handleBookmarkToggle,
                                onShareArticle = { article -> shareArticleIntent(context, article) }
                            )
                        }

                        // 6. Search News
                        composable(Routes.SEARCH_NEWS) {
                            SearchNewsScreen(
                                uiState = uiState,
                                onBack = { navController.popBackStack() },
                                onQueryChange = viewModel::updateSearchQuery,
                                onSubmitQuery = viewModel::submitSearchQuery,
                                onClearRecent = viewModel::clearRecentSearches,
                                onOpenArticle = { id -> navController.navigate(Routes.newsDetails(id)) },
                                onToggleBookmark = handleBookmarkToggle
                            )
                        }

                        // 7. All Categories
                        composable(Routes.ALL_CATEGORIES) {
                            AllCategoriesScreen(
                                uiState = uiState,
                                onBack = { navController.popBackStack() },
                                onOpenSearch = { navigateToTopTab(Routes.SEARCH_NEWS) },
                                onOpenCategory = { catId -> navController.navigate(Routes.categoryNews(catId)) }
                            )
                        }

                        // 8. Category News
                        composable(
                            route = Routes.CATEGORY_NEWS_PATTERN,
                            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
                        ) { entry ->
                            val catId = entry.arguments?.getString("categoryId") ?: "national"
                            val category = viewModel.getCategoryById(catId)
                            CategoryNewsScreen(
                                category = category,
                                uiState = uiState,
                                onLoadTopicFeed = viewModel::loadCategoryFromGoogleNews,
                                onBack = { navController.popBackStack() },
                                onToggleFollow = { viewModel.toggleFollowCategory(category.id) },
                                onSelectSort = viewModel::setCategorySortOption,
                                onOpenArticle = { id -> navController.navigate(Routes.newsDetails(id)) },
                                onToggleBookmark = handleBookmarkToggle
                            )
                        }

                        // 9. News Details
                        composable(
                            route = Routes.NEWS_DETAILS_PATTERN,
                            arguments = listOf(navArgument("articleId") { type = NavType.StringType })
                        ) { entry ->
                            val articleId = entry.arguments?.getString("articleId") ?: "art_1"
                            val article = viewModel.getArticleById(articleId)
                            NewsDetailsScreen(
                                article = article,
                                linkedVideo = viewModel.getVideoForArticle(article.id),
                                uiState = uiState,
                                onRecordOpened = viewModel::recordArticleOpened,
                                onBack = {
                                    viewModel.stopAudio()
                                    navController.popBackStack()
                                },
                                onToggleBookmark = { handleBookmarkToggle(article.id) },
                                onShare = { shareArticleIntent(context, article) },
                                onSelectFontScale = viewModel::setFontScale,
                                onStepFontScale = viewModel::stepFontScale,
                                onSelectAiTone = viewModel::setAiTone,
                                onToggleAudio = { viewModel.toggleAudioBriefing(article.id) },
                                onOpenRelatedArticle = { relatedId ->
                                    viewModel.stopAudio()
                                    navController.navigate(Routes.newsDetails(relatedId))
                                }
                            )
                        }

                        // 10. Breaking News
                        composable(Routes.BREAKING_NEWS) {
                            BreakingNewsScreen(
                                uiState = uiState,
                                onRefresh = { viewModel.refreshFromGoogleNews() },
                                onOpenLiveTv = { navigateToTopTab(Routes.LIVE_VIDEO) },
                                onOpenNotifications = { navController.navigate(Routes.NOTIFICATIONS) },
                                onOpenTrending = { navController.navigate(Routes.TRENDING_NEWS) },
                                onOpenArticle = { id -> navController.navigate(Routes.newsDetails(id)) }
                            )
                        }

                        // 11. Trending News
                        composable(Routes.TRENDING_NEWS) {
                            TrendingNewsScreen(
                                uiState = uiState,
                                onSelectWindow = viewModel::setTrendingWindow,
                                onOpenArticle = { id -> navController.navigate(Routes.newsDetails(id)) }
                            )
                        }

                        // 12. Bookmarks
                        composable(Routes.BOOKMARKS) {
                            BookmarksScreen(
                                uiState = uiState,
                                onSelectFilter = viewModel::setBookmarkFilter,
                                onOpenArticle = { id -> navController.navigate(Routes.newsDetails(id)) },
                                onToggleBookmark = handleBookmarkToggle,
                                onClearAllBookmarks = viewModel::clearAllBookmarks,
                                onExploreHeadlines = { navigateToTopTab(Routes.HOME) }
                            )
                        }

                        // 13. Notifications
                        composable(Routes.NOTIFICATIONS) {
                            NotificationsScreen(
                                uiState = uiState,
                                onBack = { navController.popBackStack() },
                                onOpenSettings = { navController.navigate(Routes.SETTINGS) },
                                onSelectFilter = viewModel::setNotificationFilter,
                                onMarkAllRead = viewModel::markAllNotificationsRead,
                                onOpenNotification = { item ->
                                    viewModel.markNotificationRead(item.id)
                                    if (item.opensBreaking) {
                                        navController.navigate(Routes.BREAKING_NEWS)
                                    } else if (item.linkedArticleId != null) {
                                        navController.navigate(Routes.newsDetails(item.linkedArticleId))
                                    }
                                }
                            )
                        }

                        // 14. User Profile
                        composable(Routes.USER_PROFILE) {
                            UserProfileScreen(
                                uiState = uiState,
                                onOpenSettings = { navController.navigate(Routes.SETTINGS) },
                                onOpenBookmarks = { navigateToTopTab(Routes.BOOKMARKS) },
                                onOpenNotifications = { navController.navigate(Routes.NOTIFICATIONS) },
                                onOpenAllCategories = { navController.navigate(Routes.ALL_CATEGORIES) },
                                onOpenScreenDirectory = { showScreenDirectory = true },
                                onOpenArticle = { id -> navController.navigate(Routes.newsDetails(id)) },
                                onUpdateProfile = viewModel::updateProfile,
                                onSetLanguage = viewModel::setLanguage,
                                onSignOut = {
                                    viewModel.signOut()
                                    navController.navigate(Routes.LOGIN) {
                                        popUpTo(0) { inclusive = true }
                                    }
                                }
                            )
                        }

                        // 15. Settings
                        composable(Routes.SETTINGS) {
                            SettingsScreen(
                                uiState = uiState,
                                onBack = { navController.popBackStack() },
                                onSetLanguage = viewModel::setLanguage,
                                onSelectTheme = viewModel::setThemeMode,
                                onSelectFontScale = viewModel::setFontScale,
                                onToggleBreakingPush = viewModel::setBreakingPush,
                                onToggleMorningDigest = viewModel::setMorningDigest,
                                onToggleTopicUpdates = viewModel::setTopicUpdates,
                                onOpenScreenDirectory = { showScreenDirectory = true },
                                onSignOut = {
                                    viewModel.signOut()
                                    navController.navigate(Routes.LOGIN) {
                                        popUpTo(0) { inclusive = true }
                                    }
                                }
                            )
                        }

                        // 16. Live TV & Video News
                        composable(Routes.LIVE_VIDEO) {
                            LiveVideoScreen(
                                uiState = uiState,
                                onSelectChannel = viewModel::selectLiveChannel,
                                onSelectVideo = viewModel::selectVideoBulletin,
                                onSelectFilterTab = viewModel::setVideoFilterTab,
                                onRefreshChannels = viewModel::refreshLiveMediaChannels,
                                onOpenArticle = { id -> navController.navigate(Routes.newsDetails(id)) }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showScreenDirectory) {
        PrototypeScreenDirectorySheet(
            onDismiss = { showScreenDirectory = false },
            onNavigateToRoute = { targetRoute ->
                navController.navigate(targetRoute) {
                    launchSingleTop = true
                }
            }
        )
    }
}

private fun shareArticleIntent(context: Context, article: NewsArticle) {
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, article.title)
        putExtra(
            Intent.EXTRA_TEXT,
            "${article.title}\n\n${article.subtitle}\n\n— Read on AI News (${article.source})"
        )
    }
    context.startActivity(Intent.createChooser(shareIntent, "Share story"))
}
