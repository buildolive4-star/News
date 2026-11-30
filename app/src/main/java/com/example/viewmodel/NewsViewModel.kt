package com.example.viewmodel

import android.app.Application
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.GoogleNewsRepository
import com.example.data.LiveMediaRepository
import com.example.data.NewsFixtures
import com.example.data.UserPreferencesStore
import com.example.model.AiToneOption
import com.example.model.AlertSeverity
import com.example.model.BreakingAlert
import com.example.model.CategorySortOption
import com.example.model.FontScaleOption
import com.example.model.LiveChannel
import com.example.model.NewsArticle
import com.example.model.NewsCategory
import com.example.model.NotificationItem
import com.example.model.NotificationType
import com.example.model.ThemeMode
import com.example.model.TrendingWindow
import com.example.model.UserPreferences
import com.example.model.UserProfile
import com.example.model.VideoFilterTab
import com.example.model.VideoNewsItem
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

data class NewsUiState(
    val isHydrated: Boolean = false,
    val isSyncingGoogleNews: Boolean = false,
    val isLiveFeedConnected: Boolean = false,
    val preferences: UserPreferences = UserPreferences(),
    val profile: UserProfile = UserProfile(),
    val categories: List<NewsCategory> = NewsFixtures.categories,
    val articles: List<NewsArticle> = NewsFixtures.articles,
    val liveSearchResults: List<NewsArticle> = emptyList(),
    val breakingAlerts: List<BreakingAlert> = NewsFixtures.breakingAlerts,
    val notifications: List<NotificationItem> = NewsFixtures.initialNotifications,
    val readingHistoryIds: List<String> = listOf("art_1", "art_2"),
    val liveChannels: List<LiveChannel> = emptyList(),
    val videoItems: List<VideoNewsItem> = emptyList(),
    val selectedLiveChannelId: String = "ch_dd_news",
    val activeVideoId: String = "ch_dd_news",
    val activeVideoTitle: String = "DD News Live — मुख्य समाचार · National Prime Bulletin",
    val activeVideoSource: String = "DD News Live",
    val activeVideoStreamUrl: String = "",
    val activeVideoFallbackUrl: String = "",
    val activeVideoIsLive: Boolean = true,
    val videoFilterTab: VideoFilterTab = VideoFilterTab.ALL,
    val selectedHomeCategoryId: String = "all",
    val searchQuery: String = "",
    val recentSearches: List<String> = NewsFixtures.trendingSearchTopics,
    val selectedSearchCategoryId: String = "all",
    val breakingFilterRegion: String = "All",
    val trendingWindow: TrendingWindow = TrendingWindow.ALL,
    val categorySortOption: CategorySortOption = CategorySortOption.LATEST,
    val bookmarkFilter: String = "All",
    val notificationFilter: NotificationType? = null,
    val playingArticleId: String? = null,
    val audioProgress: Float = 0f,
    val lastRemovedBookmarkId: String? = null,
    val cacheSizeMb: Double = 24.6
) {
    val unreadNotificationsCount: Int
        get() = notifications.count { it.isUnread }

    val bookmarkedArticles: List<NewsArticle>
        get() = articles.filter { it.id in preferences.bookmarkedArticleIds }

    val filteredSearchResults: List<NewsArticle>
        get() {
            val q = searchQuery.trim().lowercase()
            val combined = (liveSearchResults + articles).distinctBy { it.id }
            return combined.filter { article ->
                val catOk = selectedSearchCategoryId == "all" || article.categoryId == selectedSearchCategoryId
                val queryOk = q.isEmpty() ||
                    article.title.lowercase().contains(q) ||
                    article.subtitle.lowercase().contains(q) ||
                    article.categoryName.lowercase().contains(q) ||
                    article.keyEntities.any { it.lowercase().contains(q) } ||
                    article.source.lowercase().contains(q)
                catOk && queryOk
            }
        }
}

class NewsViewModel(application: Application) : AndroidViewModel(application) {

    private val store = UserPreferencesStore(application.applicationContext)
    private val googleNewsRepo = GoogleNewsRepository()
    private val liveMediaRepo = LiveMediaRepository()

    private val _uiState = MutableStateFlow(
        NewsUiState(
            liveChannels = liveMediaRepo.defaultChannels,
            videoItems = liveMediaRepo.defaultVideoBulletins,
            activeVideoStreamUrl = liveMediaRepo.defaultChannels.first().streamUrl,
            activeVideoFallbackUrl = liveMediaRepo.defaultChannels.first().fallbackMp4Url
        )
    )
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    private var audioJob: Job? = null
    private var searchJob: Job? = null
    private var tts: TextToSpeech? = null
    private var ttsReady = false

    init {
        tts = TextToSpeech(application.applicationContext) { status ->
            ttsReady = status == TextToSpeech.SUCCESS
            if (ttsReady) {
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onDone(utteranceId: String?) {
                        viewModelScope.launch { stopAudio() }
                    }
                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {}
                })
            }
        }

        viewModelScope.launch {
            combine(store.preferencesFlow, store.profileFlow) { prefs, profile ->
                prefs to profile
            }.collect { (prefs, profile) ->
                val langChanged = _uiState.value.isHydrated &&
                    _uiState.value.profile.preferredLanguage != profile.preferredLanguage
                _uiState.update { current ->
                    current.copy(
                        isHydrated = true,
                        preferences = prefs,
                        profile = profile
                    )
                }
                if (langChanged) {
                    refreshFromGoogleNews(profile.preferredLanguage)
                }
            }
        }

        refreshFromGoogleNews("Hindi")
        refreshLiveMediaChannels()
    }

    fun refreshLiveMediaChannels() {
        viewModelScope.launch {
            val freshChannels = liveMediaRepo.fetchLiveNewsPlaylist()
            _uiState.update { state ->
                val currentActive = freshChannels.find { it.id == state.selectedLiveChannelId } ?: freshChannels.first()
                state.copy(
                    liveChannels = freshChannels,
                    activeVideoStreamUrl = if (state.activeVideoIsLive) currentActive.streamUrl else state.activeVideoStreamUrl,
                    activeVideoFallbackUrl = if (state.activeVideoIsLive) currentActive.fallbackMp4Url else state.activeVideoFallbackUrl
                )
            }
        }
    }

    fun selectLiveChannel(channel: LiveChannel) {
        _uiState.update { state ->
            state.copy(
                selectedLiveChannelId = channel.id,
                activeVideoId = channel.id,
                activeVideoTitle = "${channel.name} — ${channel.currentProgram}",
                activeVideoSource = channel.name,
                activeVideoStreamUrl = channel.streamUrl,
                activeVideoFallbackUrl = channel.fallbackMp4Url,
                activeVideoIsLive = true
            )
        }
    }

    fun selectVideoBulletin(item: VideoNewsItem) {
        _uiState.update { state ->
            state.copy(
                activeVideoId = item.id,
                activeVideoTitle = item.title,
                activeVideoSource = "${item.source} · ${item.duration}",
                activeVideoStreamUrl = item.videoUrl,
                activeVideoFallbackUrl = item.fallbackUrl,
                activeVideoIsLive = false
            )
        }
    }

    fun setVideoFilterTab(tab: VideoFilterTab) {
        _uiState.update { it.copy(videoFilterTab = tab) }
    }

    fun refreshFromGoogleNews(language: String = _uiState.value.profile.preferredLanguage) {
        viewModelScope.launch {
            _uiState.update { it.copy(isSyncingGoogleNews = true) }
            val fetched = googleNewsRepo.fetchTopHeadlines(language)
            if (fetched.isNotEmpty()) {
                val merged = (NewsFixtures.articles.take(3) + fetched + NewsFixtures.articles.drop(3))
                    .distinctBy { it.title }
                val liveBreaking = fetched.take(3).mapIndexed { i, art ->
                    BreakingAlert(
                        id = "gbrk_$i",
                        articleId = art.id,
                        headline = art.title,
                        region = art.categoryName,
                        categoryName = art.categoryName,
                        timeAgo = art.publishedAgo,
                        imageUrl = art.imageUrl,
                        imageRes = art.imageRes,
                        severity = if (i == 0) AlertSeverity.CRITICAL else AlertSeverity.DEVELOPING,
                        summary = art.subtitle
                    )
                }
                _uiState.update { state ->
                    state.copy(
                        isSyncingGoogleNews = false,
                        isLiveFeedConnected = true,
                        articles = merged,
                        breakingAlerts = (liveBreaking + NewsFixtures.breakingAlerts).distinctBy { it.headline }
                    )
                }
            } else {
                _uiState.update { it.copy(isSyncingGoogleNews = false) }
            }
        }
    }

    fun loadCategoryFromGoogleNews(category: NewsCategory) {
        viewModelScope.launch {
            val lang = _uiState.value.profile.preferredLanguage
            val fetched = googleNewsRepo.fetchTopicHeadlines(
                categoryId = category.id,
                categoryName = category.name,
                topicCode = category.googleTopicCode,
                language = lang
            )
            if (fetched.isNotEmpty()) {
                _uiState.update { state ->
                    state.copy(
                        isLiveFeedConnected = true,
                        articles = (state.articles + fetched).distinctBy { it.id }
                    )
                }
            }
        }
    }

    fun completeOnboarding() {
        viewModelScope.launch { store.setOnboardingDone(true) }
    }

    fun signIn(emailOrMobile: String, name: String? = null) {
        viewModelScope.launch {
            val derivedName = name?.takeIf { it.isNotBlank() }
                ?: emailOrMobile.substringBefore("@")
                    .split(".", "_", "-")
                    .filter { it.isNotBlank() }
                    .joinToString(" ") { part -> part.replaceFirstChar { it.uppercase() } }
                    .ifBlank { "Rohit Sharma" }
            store.setOnboardingDone(true)
            store.setAuthSession(
                loggedIn = true,
                isGuest = false,
                name = derivedName,
                email = emailOrMobile.ifBlank { "rohit@gmail.com" }
            )
        }
    }

    fun signUp(fullName: String, email: String, language: String) {
        viewModelScope.launch {
            store.setOnboardingDone(true)
            store.setAuthSession(
                loggedIn = true,
                isGuest = false,
                name = fullName.trim().ifBlank { "Rohit Sharma" },
                email = email.trim().ifBlank { "rohit@gmail.com" },
                language = language
            )
        }
    }

    fun continueAsGuest() {
        viewModelScope.launch {
            store.setOnboardingDone(true)
            store.setAuthSession(
                loggedIn = true,
                isGuest = true,
                name = "Rohit Sharma",
                email = "rohit@gmail.com"
            )
        }
    }

    fun signOut() {
        stopAudio()
        viewModelScope.launch {
            store.setAuthSession(loggedIn = false, isGuest = false)
        }
    }

    fun updateProfile(name: String, email: String, language: String) {
        viewModelScope.launch {
            store.setAuthSession(
                loggedIn = _uiState.value.preferences.isLoggedIn,
                isGuest = false,
                name = name.trim(),
                email = email.trim(),
                language = language
            )
        }
    }

    fun setLanguage(language: String) {
        viewModelScope.launch { store.setLanguage(language) }
    }

    fun recordArticleOpened(articleId: String) {
        _uiState.update { state ->
            val updatedHistory = (listOf(articleId) + state.readingHistoryIds.filterNot { it == articleId }).take(15)
            state.copy(readingHistoryIds = updatedHistory)
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        searchJob?.cancel()
        if (query.trim().length >= 3) {
            searchJob = viewModelScope.launch {
                delay(400)
                val live = googleNewsRepo.searchGoogleNews(query, _uiState.value.profile.preferredLanguage)
                if (live.isNotEmpty()) {
                    _uiState.update { it.copy(liveSearchResults = live, isLiveFeedConnected = true) }
                }
            }
        }
    }

    fun submitSearchQuery(query: String) {
        val trimmed = query.trim()
        _uiState.update { state ->
            val updatedRecent = if (trimmed.isNotBlank()) {
                (listOf(trimmed) + state.recentSearches.filterNot { it.equals(trimmed, ignoreCase = true) }).take(6)
            } else {
                state.recentSearches
            }
            state.copy(searchQuery = trimmed, recentSearches = updatedRecent)
        }
        if (trimmed.isNotBlank()) {
            viewModelScope.launch {
                val live = googleNewsRepo.searchGoogleNews(trimmed, _uiState.value.profile.preferredLanguage)
                if (live.isNotEmpty()) {
                    _uiState.update { it.copy(liveSearchResults = live, isLiveFeedConnected = true) }
                }
            }
        }
    }

    fun clearRecentSearches() {
        _uiState.update { it.copy(recentSearches = emptyList()) }
    }

    fun toggleFollowCategory(categoryId: String) {
        val current = _uiState.value.preferences.followedCategoryIds
        val updated = if (categoryId in current) current - categoryId else current + categoryId
        viewModelScope.launch { store.setFollowedCategories(updated) }
    }

    fun toggleBookmark(articleId: String): Boolean {
        val current = _uiState.value.preferences.bookmarkedArticleIds
        val isAdding = articleId !in current
        val updated = if (isAdding) current + articleId else current - articleId
        _uiState.update {
            it.copy(lastRemovedBookmarkId = if (!isAdding) articleId else null)
        }
        viewModelScope.launch { store.setBookmarkedArticles(updated) }
        return isAdding
    }

    fun clearAllBookmarks() {
        viewModelScope.launch { store.setBookmarkedArticles(emptySet()) }
    }

    fun undoRemoveBookmark() {
        val id = _uiState.value.lastRemovedBookmarkId ?: return
        val updated = _uiState.value.preferences.bookmarkedArticleIds + id
        _uiState.update { it.copy(lastRemovedBookmarkId = null) }
        viewModelScope.launch { store.setBookmarkedArticles(updated) }
    }

    fun setBookmarkFilter(filter: String) {
        _uiState.update { it.copy(bookmarkFilter = filter) }
    }

    fun setTrendingWindow(window: TrendingWindow) {
        _uiState.update { it.copy(trendingWindow = window) }
    }

    fun setCategorySortOption(option: CategorySortOption) {
        _uiState.update { it.copy(categorySortOption = option) }
    }

    fun setNotificationFilter(type: NotificationType?) {
        _uiState.update { it.copy(notificationFilter = type) }
    }

    fun markNotificationRead(id: String) {
        _uiState.update { state ->
            state.copy(
                notifications = state.notifications.map {
                    if (it.id == id) it.copy(isUnread = false) else it
                }
            )
        }
    }

    fun markAllNotificationsRead() {
        _uiState.update { state ->
            state.copy(notifications = state.notifications.map { it.copy(isUnread = false) })
        }
    }

    fun toggleAudioBriefing(articleId: String) {
        val currentPlaying = _uiState.value.playingArticleId
        if (currentPlaying == articleId) {
            stopAudio()
        } else {
            audioJob?.cancel()
            val article = getArticleById(articleId)
            val speechText = "${article.title}. ${article.bodyParagraphs.joinToString(" ")}"
            if (ttsReady) {
                val hasDevanagari = speechText.any { it in '\u0900'..'\u097F' }
                tts?.language = if (hasDevanagari) Locale("hi", "IN") else Locale("en", "IN")
                val params = Bundle()
                tts?.speak(speechText.take(1500), TextToSpeech.QUEUE_FLUSH, params, articleId)
            }
            _uiState.update { it.copy(playingArticleId = articleId, audioProgress = 0.05f) }
            audioJob = viewModelScope.launch {
                while (true) {
                    delay(300L)
                    val next = _uiState.value.audioProgress + 0.02f
                    if (next >= 1f) {
                        stopAudio()
                        break
                    } else {
                        _uiState.update { it.copy(audioProgress = next) }
                    }
                }
            }
        }
    }

    fun stopAudio() {
        audioJob?.cancel()
        audioJob = null
        runCatching { tts?.stop() }
        _uiState.update { it.copy(playingArticleId = null, audioProgress = 0f) }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { store.setThemeMode(mode) }
    }

    fun stepFontScale(increase: Boolean) {
        val order = FontScaleOption.entries
        val idx = order.indexOf(_uiState.value.preferences.fontScale)
        val nextIdx = if (increase) (idx + 1).coerceAtMost(order.lastIndex) else (idx - 1).coerceAtLeast(0)
        setFontScale(order[nextIdx])
    }

    fun setFontScale(scale: FontScaleOption) {
        viewModelScope.launch { store.setFontScale(scale) }
    }

    fun setAiTone(tone: AiToneOption) {
        viewModelScope.launch { store.setAiTone(tone) }
    }

    fun setBreakingPush(enabled: Boolean) {
        viewModelScope.launch { store.setBreakingPush(enabled) }
    }

    fun setMorningDigest(enabled: Boolean) {
        viewModelScope.launch { store.setMorningDigest(enabled) }
    }

    fun setTopicUpdates(enabled: Boolean) {
        viewModelScope.launch { store.setTopicUpdates(enabled) }
    }

    fun getArticleById(id: String): NewsArticle {
        return _uiState.value.articles.firstOrNull { it.id == id }
            ?: _uiState.value.liveSearchResults.firstOrNull { it.id == id }
            ?: _uiState.value.articles.first()
    }

    fun getCategoryById(id: String): NewsCategory {
        return _uiState.value.categories.firstOrNull { it.id == id } ?: _uiState.value.categories.first()
    }

    fun getVideoForArticle(articleId: String): VideoNewsItem? {
        return _uiState.value.videoItems.firstOrNull { it.linkedArticleId == articleId }
    }

    override fun onCleared() {
        super.onCleared()
        tts?.shutdown()
    }
}
