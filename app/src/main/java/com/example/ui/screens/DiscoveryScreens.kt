package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.NewsFixtures
import com.example.model.AiToneOption
import com.example.model.CategorySortOption
import com.example.model.FontScaleOption
import com.example.model.NewsArticle
import com.example.model.NewsCategory
import com.example.model.VideoNewsItem
import com.example.ui.components.ArticleCoverVisual
import com.example.ui.components.ArticleListCard
import com.example.ui.components.NewsVideoPlayer
import com.example.ui.components.categoryIconFor
import com.example.ui.components.categoryTintColor
import com.example.ui.theme.BrandBreakingRed
import com.example.ui.theme.BrandCobaltBlue
import com.example.ui.theme.SoftBlueChipBg
import com.example.ui.theme.SoftBlueChipText
import com.example.viewmodel.NewsUiState

/**
 * Screen 6: Search News (Matches Reference Image 1 #6)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchNewsScreen(
    uiState: NewsUiState,
    onBack: () -> Unit,
    onQueryChange: (String) -> Unit,
    onSubmitQuery: (String) -> Unit,
    onClearRecent: () -> Unit,
    onOpenArticle: (String) -> Unit,
    onToggleBookmark: (String) -> Unit
) {
    val results = uiState.filteredSearchResults
    val showDiscovery = uiState.searchQuery.isBlank()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .testTag("screen_search"),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("search_back_button")
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onQueryChange,
                    placeholder = { Text("Search News...") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    trailingIcon = {
                        if (uiState.searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onQueryChange("") }) {
                                Icon(Icons.Filled.Close, contentDescription = "Clear")
                            }
                        }
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { onSubmitQuery(uiState.searchQuery) }),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        focusedBorderColor = BrandCobaltBlue,
                        unfocusedBorderColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("search_input_field")
                )
                Spacer(modifier = Modifier.width(6.dp))
                IconButton(
                    onClick = { onSubmitQuery(uiState.searchQuery) },
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "Search Google News",
                        tint = BrandCobaltBlue
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (showDiscovery) {
                    item {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.LocalFireDepartment,
                                contentDescription = null,
                                tint = BrandBreakingRed,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Trending Searches",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            NewsFixtures.aiSearchSuggestions.forEach { term ->
                                Surface(
                                    color = SoftBlueChipBg,
                                    shape = RoundedCornerShape(20.dp),
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(20.dp))
                                        .clickable { onSubmitQuery(term) }
                                        .testTag("search_ai_chip_$term")
                                ) {
                                    Text(
                                        text = term,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = SoftBlueChipText,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }
                    }

                    item {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                    }

                    if (uiState.recentSearches.isNotEmpty()) {
                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.History,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(19.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Recent Searches",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                    )
                                }
                                TextButton(onClick = onClearRecent) {
                                    Text("Clear All", color = BrandCobaltBlue, fontWeight = FontWeight.SemiBold)
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                uiState.recentSearches.forEach { term ->
                                    Surface(
                                        color = SoftBlueChipBg,
                                        shape = RoundedCornerShape(20.dp),
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(20.dp))
                                            .clickable { onSubmitQuery(term) }
                                    ) {
                                        Text(
                                            text = term,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = SoftBlueChipText,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    item {
                        Text(
                            text = "${results.size} results from Google News & Wire",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    items(results, key = { it.id }) { article ->
                        ArticleListCard(
                            article = article,
                            isBookmarked = article.id in uiState.preferences.bookmarkedArticleIds,
                            onClick = { onOpenArticle(article.id) },
                            onToggleBookmark = { onToggleBookmark(article.id) }
                        )
                    }
                }
            }
        }
    }
}

/**
 * Screen 7 (Ref #4): All Categories — Exact 3-column grid of 15 categories
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllCategoriesScreen(
    uiState: NewsUiState,
    onBack: () -> Unit,
    onOpenSearch: () -> Unit,
    onOpenCategory: (String) -> Unit
) {
    Scaffold(
        modifier = Modifier.testTag("screen_all_categories"),
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                title = {
                    Text(
                        text = "All Categories",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("categories_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onOpenSearch) {
                        Icon(Icons.Filled.Search, contentDescription = "Search")
                    }
                }
            )
        }
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            val columns = if (maxWidth >= 600.dp) GridCells.Fixed(5) else GridCells.Fixed(3)
            LazyVerticalGrid(
                columns = columns,
                contentPadding = PaddingValues(14.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp)
            ) {
                items(uiState.categories, key = { it.id }) { category ->
                    val tint = categoryTintColor(category.iconKey)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onOpenCategory(category.id) }
                            .testTag("category_tile_${category.id}"),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = tint.copy(alpha = 0.14f),
                                modifier = Modifier.size(48.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = categoryIconFor(category.iconKey),
                                        contentDescription = category.name,
                                        tint = tint,
                                        modifier = Modifier.size(26.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = category.name,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Screen 8: Category News (Live Google News RSS topic wire)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryNewsScreen(
    category: NewsCategory,
    uiState: NewsUiState,
    onLoadTopicFeed: (NewsCategory) -> Unit,
    onBack: () -> Unit,
    onToggleFollow: () -> Unit,
    onSelectSort: (CategorySortOption) -> Unit,
    onOpenArticle: (String) -> Unit,
    onToggleBookmark: (String) -> Unit
) {
    LaunchedEffect(category.id) {
        onLoadTopicFeed(category)
    }

    val isFollowed = category.id in uiState.preferences.followedCategoryIds
    val categoryArticles = remember(uiState.articles, category.id, uiState.categorySortOption) {
        val matching = uiState.articles.filter { it.categoryId == category.id }
        val pool = if (matching.isNotEmpty()) matching else uiState.articles.take(4)
        when (uiState.categorySortOption) {
            CategorySortOption.LATEST -> pool
            CategorySortOption.TOP_AI -> pool.sortedByDescending { it.aiConfidenceScore }
            CategorySortOption.MOST_READ -> pool.sortedByDescending { it.readTimeMinutes }
        }
    }

    Scaffold(
        modifier = Modifier.testTag("screen_category_news"),
        topBar = {
            TopAppBar(
                title = { Text(category.name, style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("category_news_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    FilterChip(
                        selected = isFollowed,
                        onClick = onToggleFollow,
                        label = { Text(if (isFollowed) "Following" else "Follow") },
                        modifier = Modifier.padding(end = 10.dp)
                    )
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(Brush.linearGradient(listOf(category.accentStart, category.accentEnd)))
                            .padding(18.dp)
                    ) {
                        Column {
                            Text(
                                text = "GOOGLE NEWS · ${category.name.uppercase()}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = category.name,
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = category.subtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }
                }

                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        CategorySortOption.entries.forEach { option ->
                            FilterChip(
                                selected = uiState.categorySortOption == option,
                                onClick = { onSelectSort(option) },
                                label = { Text(option.label) }
                            )
                        }
                    }
                }

                items(categoryArticles, key = { it.id }) { article ->
                    ArticleListCard(
                        article = article,
                        isBookmarked = article.id in uiState.preferences.bookmarkedArticleIds,
                        onClick = { onOpenArticle(article.id) },
                        onToggleBookmark = { onToggleBookmark(article.id) }
                    )
                }
            }
        }
    }
}

/**
 * Screen 9 (Ref #5 & #9): News Details
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsDetailsScreen(
    article: NewsArticle,
    linkedVideo: VideoNewsItem? = null,
    uiState: NewsUiState,
    onRecordOpened: (String) -> Unit,
    onBack: () -> Unit,
    onToggleBookmark: () -> Unit,
    onShare: () -> Unit,
    onSelectFontScale: (FontScaleOption) -> Unit,
    onStepFontScale: (Boolean) -> Unit,
    onSelectAiTone: (AiToneOption) -> Unit,
    onToggleAudio: () -> Unit,
    onOpenRelatedArticle: (String) -> Unit
) {
    LaunchedEffect(article.id) {
        onRecordOpened(article.id)
    }

    val context = LocalContext.current
    val isBookmarked = article.id in uiState.preferences.bookmarkedArticleIds
    val isPlaying = uiState.playingArticleId == article.id
    val fontMultiplier = uiState.preferences.fontScale.multiplier
    var showFontMenu by remember { mutableStateOf(false) }
    var showAiSummary by remember { mutableStateOf(false) }
    var showVideoPlayer by remember(article.id) { mutableStateOf(false) }

    val playableStreamUrl = linkedVideo?.videoUrl ?: article.videoUrl.orEmpty()
    val playableFallbackUrl = linkedVideo?.fallbackUrl ?: article.videoUrl.orEmpty()
    val hasVideoReport = playableStreamUrl.isNotBlank() || playableFallbackUrl.isNotBlank()

    val activeBullets = when (uiState.preferences.aiTone) {
        AiToneOption.CONCISE -> article.aiSummaryConcise
        AiToneOption.ANALYTICAL -> article.aiSummaryAnalytical
        AiToneOption.ELI5 -> article.aiSummarySimple
    }
    val related = remember(article.id, uiState.articles) {
        uiState.articles.filter { it.id != article.id }.take(4)
    }

    Scaffold(
        modifier = Modifier.testTag("screen_news_details"),
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("details_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onToggleBookmark, modifier = Modifier.testTag("details_bookmark_button")) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Save article",
                            tint = if (isBookmarked) BrandBreakingRed else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Box {
                        IconButton(onClick = { showFontMenu = true }, modifier = Modifier.testTag("details_font_button")) {
                            Icon(Icons.Filled.FormatSize, contentDescription = "Font size")
                        }
                        DropdownMenu(expanded = showFontMenu, onDismissRequest = { showFontMenu = false }) {
                            FontScaleOption.entries.forEach { option ->
                                DropdownMenuItem(
                                    text = { Text("${option.label} Text") },
                                    onClick = {
                                        onSelectFontScale(option)
                                        showFontMenu = false
                                    }
                                )
                            }
                        }
                    }
                    IconButton(onClick = onShare, modifier = Modifier.testTag("details_share_button")) {
                        Icon(Icons.Filled.Share, contentDescription = "Share")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
                .navigationBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                item {
                    if (showVideoPlayer && hasVideoReport) {
                        NewsVideoPlayer(
                            streamUrl = playableStreamUrl,
                            fallbackUrl = playableFallbackUrl,
                            title = linkedVideo?.title ?: article.title,
                            sourceLabel = linkedVideo?.source ?: article.source,
                            isLive = false,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .testTag("details_video_player")
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(210.dp)
                                .clip(RoundedCornerShape(14.dp))
                        ) {
                            ArticleCoverVisual(article = article, modifier = Modifier.fillMaxSize())
                            if (hasVideoReport) {
                                Surface(
                                    color = BrandBreakingRed.copy(alpha = 0.92f),
                                    shape = RoundedCornerShape(20.dp),
                                    modifier = Modifier
                                        .align(Alignment.BottomEnd)
                                        .padding(12.dp)
                                        .clip(RoundedCornerShape(20.dp))
                                        .clickable { showVideoPlayer = true }
                                        .testTag("details_hero_watch_video")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.PlayCircle,
                                            contentDescription = "Watch video report",
                                            tint = Color.White,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = if (linkedVideo != null) "Watch Video • ${linkedVideo.duration}" else "Watch Video",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = Color.White
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = article.title,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = (21f * fontMultiplier).sp,
                            lineHeight = (28f * fontMultiplier).sp
                        ),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Person,
                                contentDescription = null,
                                tint = BrandCobaltBlue,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = article.author,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.CalendarMonth,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = article.publishedDisplayDate,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            color = BrandBreakingRed,
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(
                                text = article.categoryName,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Newspaper,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = article.source,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(14.dp))
                    article.bodyParagraphs.forEach { para ->
                        Text(
                            text = para,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontSize = (15.5f * fontMultiplier).sp,
                                lineHeight = (24f * fontMultiplier).sp
                            ),
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                    }
                }

                // Exact Listen News / सुनें खबर + A- / A+ row from Reference #5 & #9
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = onToggleAudio,
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = BrandCobaltBlue),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                            modifier = Modifier.testTag("details_audio_button")
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.VolumeUp,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isPlaying) "रोकें / Pause" else if (uiState.profile.preferredLanguage == "Hindi") "सुनें खबर" else "Listen News",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = { onStepFontScale(false) },
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                                modifier = Modifier.testTag("details_font_minus")
                            ) {
                                Text("A-", fontWeight = FontWeight.Bold)
                            }
                            OutlinedButton(
                                onClick = { onStepFontScale(true) },
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                                modifier = Modifier.testTag("details_font_plus")
                            ) {
                                Text("A+", fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    if (isPlaying) {
                        LinearProgressIndicator(
                            progress = { uiState.audioProgress },
                            color = BrandCobaltBlue,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 8.dp)
                                .height(4.dp)
                                .clip(RoundedCornerShape(2.dp))
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showAiSummary = !showAiSummary },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = BrandCobaltBlue, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (showAiSummary) "Hide AI" else "AI Summary", maxLines = 1)
                        }
                        if (hasVideoReport) {
                            OutlinedButton(
                                onClick = { showVideoPlayer = !showVideoPlayer },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("details_watch_video_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Videocam,
                                    contentDescription = null,
                                    tint = BrandBreakingRed,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (showVideoPlayer) "Hide Video" else "Watch Video",
                                    color = BrandBreakingRed,
                                    maxLines = 1
                                )
                            }
                        }
                        if (!article.articleUrl.isNullOrBlank()) {
                            OutlinedButton(
                                onClick = {
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(article.articleUrl)))
                                    }
                                },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Filled.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Full Story", maxLines = 1)
                            }
                        }
                    }

                    AnimatedVisibility(visible = showAiSummary) {
                        Surface(
                            color = SoftBlueChipBg,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    AiToneOption.entries.forEach { tone ->
                                        FilterChip(
                                            selected = uiState.preferences.aiTone == tone,
                                            onClick = { onSelectAiTone(tone) },
                                            label = { Text(tone.label) }
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                activeBullets.forEach { bullet ->
                                    Text(
                                        text = "• $bullet",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SoftBlueChipText,
                                        modifier = Modifier.padding(vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Related News",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }

                items(related, key = { it.id }) { item ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onOpenRelatedArticle(item.id) },
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(width = 88.dp, height = 62.dp)
                                    .clip(RoundedCornerShape(8.dp))
                            ) {
                                ArticleCoverVisual(article = item, modifier = Modifier.fillMaxSize())
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = item.publishedAgo,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
