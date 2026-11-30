package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AiToneOption
import com.example.model.FontScaleOption
import com.example.model.ThemeMode
import com.example.model.UserPreferences
import com.example.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.pulseDataStore: DataStore<Preferences> by preferencesDataStore(name = "ainews_prefs")

class UserPreferencesStore(private val context: Context) {

    private object Keys {
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val IS_GUEST = booleanPreferencesKey("is_guest")
        val USER_NAME = stringPreferencesKey("user_name")
        val USER_EMAIL = stringPreferencesKey("user_email")
        val USER_LANGUAGE = stringPreferencesKey("user_language")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val FONT_SCALE = stringPreferencesKey("font_scale")
        val AI_TONE = stringPreferencesKey("ai_tone")
        val AUTO_AI_SUMMARY = booleanPreferencesKey("auto_ai_summary")
        val AUTO_PLAY_AUDIO = booleanPreferencesKey("auto_play_audio")
        val BREAKING_PUSH = booleanPreferencesKey("breaking_push")
        val MORNING_DIGEST = booleanPreferencesKey("morning_digest")
        val TOPIC_UPDATES = booleanPreferencesKey("topic_updates")
        val FOLLOWED_CATEGORIES = stringSetPreferencesKey("followed_categories")
        val BOOKMARKED_ARTICLES = stringSetPreferencesKey("bookmarked_articles")
    }

    val preferencesFlow: Flow<UserPreferences> = context.pulseDataStore.data.map { prefs ->
        UserPreferences(
            hasCompletedOnboarding = prefs[Keys.ONBOARDING_DONE] ?: true,
            isLoggedIn = prefs[Keys.IS_LOGGED_IN] ?: false,
            themeMode = prefs[Keys.THEME_MODE]?.let { runCatching { ThemeMode.valueOf(it) }.getOrNull() }
                ?: ThemeMode.LIGHT,
            fontScale = prefs[Keys.FONT_SCALE]?.let { runCatching { FontScaleOption.valueOf(it) }.getOrNull() }
                ?: FontScaleOption.STANDARD,
            aiTone = prefs[Keys.AI_TONE]?.let { runCatching { AiToneOption.valueOf(it) }.getOrNull() }
                ?: AiToneOption.CONCISE,
            autoAiSummary = prefs[Keys.AUTO_AI_SUMMARY] ?: true,
            autoPlayAudio = prefs[Keys.AUTO_PLAY_AUDIO] ?: false,
            breakingPushEnabled = prefs[Keys.BREAKING_PUSH] ?: true,
            morningDigestEnabled = prefs[Keys.MORNING_DIGEST] ?: true,
            topicUpdatesEnabled = prefs[Keys.TOPIC_UPDATES] ?: false,
            followedCategoryIds = prefs[Keys.FOLLOWED_CATEGORIES]
                ?: setOf("national", "sports", "business", "technology"),
            bookmarkedArticleIds = prefs[Keys.BOOKMARKED_ARTICLES]
                ?: setOf("art_1", "art_2", "art_3", "art_4", "art_5")
        )
    }

    val profileFlow: Flow<UserProfile> = context.pulseDataStore.data.map { prefs ->
        val name = prefs[Keys.USER_NAME] ?: "Rohit Sharma"
        val handle = "@" + name.lowercase().replace(" ", ".").take(14)
        UserProfile(
            name = name,
            handle = handle,
            email = prefs[Keys.USER_EMAIL] ?: "rohit@gmail.com",
            preferredLanguage = prefs[Keys.USER_LANGUAGE] ?: "Hindi",
            isGuest = prefs[Keys.IS_GUEST] ?: false
        )
    }

    suspend fun setOnboardingDone(done: Boolean) {
        context.pulseDataStore.edit { it[Keys.ONBOARDING_DONE] = done }
    }

    suspend fun setAuthSession(
        loggedIn: Boolean,
        isGuest: Boolean,
        name: String? = null,
        email: String? = null,
        language: String? = null
    ) {
        context.pulseDataStore.edit { prefs ->
            prefs[Keys.IS_LOGGED_IN] = loggedIn
            prefs[Keys.IS_GUEST] = isGuest
            if (!name.isNullOrBlank()) prefs[Keys.USER_NAME] = name
            if (!email.isNullOrBlank()) prefs[Keys.USER_EMAIL] = email
            if (!language.isNullOrBlank()) prefs[Keys.USER_LANGUAGE] = language
        }
    }

    suspend fun setLanguage(language: String) {
        context.pulseDataStore.edit { it[Keys.USER_LANGUAGE] = language }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.pulseDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setFontScale(scale: FontScaleOption) {
        context.pulseDataStore.edit { it[Keys.FONT_SCALE] = scale.name }
    }

    suspend fun setAiTone(tone: AiToneOption) {
        context.pulseDataStore.edit { it[Keys.AI_TONE] = tone.name }
    }

    suspend fun setAutoAiSummary(enabled: Boolean) {
        context.pulseDataStore.edit { it[Keys.AUTO_AI_SUMMARY] = enabled }
    }

    suspend fun setAutoPlayAudio(enabled: Boolean) {
        context.pulseDataStore.edit { it[Keys.AUTO_PLAY_AUDIO] = enabled }
    }

    suspend fun setBreakingPush(enabled: Boolean) {
        context.pulseDataStore.edit { it[Keys.BREAKING_PUSH] = enabled }
    }

    suspend fun setMorningDigest(enabled: Boolean) {
        context.pulseDataStore.edit { it[Keys.MORNING_DIGEST] = enabled }
    }

    suspend fun setTopicUpdates(enabled: Boolean) {
        context.pulseDataStore.edit { it[Keys.TOPIC_UPDATES] = enabled }
    }

    suspend fun setFollowedCategories(ids: Set<String>) {
        context.pulseDataStore.edit { it[Keys.FOLLOWED_CATEGORIES] = ids }
    }

    suspend fun setBookmarkedArticles(ids: Set<String>) {
        context.pulseDataStore.edit { it[Keys.BOOKMARKED_ARTICLES] = ids }
    }
}
