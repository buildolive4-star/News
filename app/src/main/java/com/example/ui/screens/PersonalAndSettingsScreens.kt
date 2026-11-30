package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.FontScaleOption
import com.example.model.NotificationItem
import com.example.model.NotificationType
import com.example.model.ThemeMode
import com.example.ui.components.ArticleCoverVisual
import com.example.ui.theme.BrandBreakingRed
import com.example.ui.theme.BrandCobaltBlue
import com.example.ui.theme.BrandDeepNavy
import com.example.viewmodel.NewsUiState

/**
 * Screen 12 (Ref #7 & #12): Bookmarks
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookmarksScreen(
    uiState: NewsUiState,
    onSelectFilter: (String) -> Unit,
    onOpenArticle: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onClearAllBookmarks: () -> Unit,
    onExploreHeadlines: () -> Unit
) {
    val savedAll = uiState.bookmarkedArticles
    val shown = if (uiState.bookmarkFilter == "News") {
        savedAll.filter { !it.isBreaking }
    } else {
        savedAll
    }

    Scaffold(
        modifier = Modifier.testTag("screen_bookmarks"),
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Filled.Bookmark,
                        contentDescription = null,
                        tint = BrandBreakingRed,
                        modifier = Modifier.padding(start = 14.dp, end = 6.dp)
                    )
                },
                title = {
                    Text(
                        text = "My Bookmarks",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                },
                actions = {
                    if (savedAll.isNotEmpty()) {
                        IconButton(onClick = onClearAllBookmarks) {
                            Icon(Icons.Filled.DeleteOutline, contentDescription = "Clear all bookmarks")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        val allSelected = uiState.bookmarkFilter == "All"
                        Surface(
                            color = if (allSelected) BrandBreakingRed else MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { onSelectFilter("All") }
                        ) {
                            Text(
                                text = "All (${savedAll.size})",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (allSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                            )
                        }
                        val newsSelected = uiState.bookmarkFilter == "News"
                        Surface(
                            color = if (newsSelected) BrandBreakingRed else MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { onSelectFilter("News") }
                        ) {
                            Text(
                                text = "News (${savedAll.count { !it.isBreaking }})",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (newsSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                if (shown.isEmpty()) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(28.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.BookmarkBorder,
                                    contentDescription = null,
                                    tint = BrandCobaltBlue,
                                    modifier = Modifier.size(38.dp)
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Text("No saved stories yet", style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Tap the bookmark icon on any story to read it later.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                                Button(
                                    onClick = onExploreHeadlines,
                                    colors = ButtonDefaults.buttonColors(containerColor = BrandCobaltBlue)
                                ) {
                                    Icon(Icons.Filled.Explore, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Explore News")
                                }
                            }
                        }
                    }
                } else {
                    items(shown, key = { it.id }) { article ->
                        var menuExpanded by remember { mutableStateOf(false) }
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onOpenArticle(article.id) }
                                .testTag("bookmark_item_${article.id}"),
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(width = 98.dp, height = 74.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                ) {
                                    ArticleCoverVisual(article = article, modifier = Modifier.fillMaxSize())
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = article.title,
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = article.publishedDisplayDate,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Box {
                                    IconButton(onClick = { menuExpanded = true }) {
                                        Icon(Icons.Filled.MoreVert, contentDescription = "Options")
                                    }
                                    DropdownMenu(
                                        expanded = menuExpanded,
                                        onDismissRequest = { menuExpanded = false }
                                    ) {
                                        DropdownMenuItem(
                                            text = { Text("Read Article") },
                                            onClick = {
                                                menuExpanded = false
                                                onOpenArticle(article.id)
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Remove Bookmark") },
                                            onClick = {
                                                menuExpanded = false
                                                onToggleBookmark(article.id)
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Screen 13: Notifications (Matches Reference Image 2 #13)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
    uiState: NewsUiState,
    onBack: () -> Unit,
    onOpenSettings: () -> Unit,
    onSelectFilter: (NotificationType?) -> Unit,
    onMarkAllRead: () -> Unit,
    onOpenNotification: (NotificationItem) -> Unit
) {
    val visible = uiState.notifications.filter {
        uiState.notificationFilter == null || it.type == uiState.notificationFilter
    }

    Scaffold(
        modifier = Modifier.testTag("screen_notifications"),
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("notifications_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = null,
                            tint = BrandDeepNavy
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Notifications",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onOpenSettings) {
                        Icon(Icons.Filled.Settings, contentDescription = "Settings")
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
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val allSelected = uiState.notificationFilter == null
                    Surface(
                        color = if (allSelected) BrandBreakingRed else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { onSelectFilter(null) }
                    ) {
                        Text(
                            text = "All",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (allSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                        )
                    }
                    listOf(NotificationType.AI_DIGEST, NotificationType.BREAKING).forEach { type ->
                        val selected = uiState.notificationFilter == type
                        Surface(
                            color = if (selected) BrandBreakingRed else MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { onSelectFilter(type) }
                        ) {
                            Text(
                                text = type.label,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (visible.isEmpty()) {
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(32.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(Icons.Filled.NotificationsOff, contentDescription = null, modifier = Modifier.size(36.dp))
                                Spacer(modifier = Modifier.height(8.dp))
                                Text("No notifications in this tab", style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    } else {
                        items(visible, key = { it.id }) { item ->
                            val (icon, iconTint, iconBg) = when (item.categoryLabel) {
                                "Breaking" -> Triple(Icons.Filled.LocalFireDepartment, BrandBreakingRed, Color(0xFFFFE4E6))
                                "Sports" -> Triple(Icons.Filled.DirectionsRun, BrandCobaltBlue, Color(0xFFDBEAFE))
                                else -> Triple(Icons.Filled.Memory, Color(0xFF7C3AED), Color(0xFFEDE9FE))
                            }
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenNotification(item) }
                                    .testTag("notification_item_${item.id}")
                            ) {
                                Row(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Surface(
                                        color = iconBg,
                                        shape = CircleShape,
                                        modifier = Modifier.size(40.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(20.dp))
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = item.categoryLabel,
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = iconTint
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = item.title,
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(
                                            text = item.timeAgo,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    if (item.isUnread) {
                                        Box(
                                            modifier = Modifier
                                                .padding(top = 6.dp)
                                                .size(9.dp)
                                                .clip(CircleShape)
                                                .background(BrandBreakingRed)
                                        )
                                    }
                                }
                                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                            }
                        }
                    }
                }

                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .clickable(onClick = onMarkAllRead)
                        .testTag("notifications_mark_all_read")
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 13.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Mark All as Read", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

/**
 * Screen 14 (Ref #8 & #14): User Profile
 */
@Composable
fun UserProfileScreen(
    uiState: NewsUiState,
    onOpenSettings: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenAllCategories: () -> Unit,
    onOpenScreenDirectory: () -> Unit,
    onOpenArticle: (String) -> Unit,
    onUpdateProfile: (name: String, email: String, language: String) -> Unit,
    onSetLanguage: (String) -> Unit,
    onSignOut: () -> Unit
) {
    var showEditDialog by remember { mutableStateOf(false) }
    var showHistoryDialog by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var infoDialogTitle by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("screen_profile"),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
        ) {
            // Deep Blue Curved Header matching Reference Image 1 #8 & Image 2 #14
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(BrandDeepNavy, BrandCobaltBlue)
                            )
                        )
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 16.dp)
                ) {
                    IconButton(
                        onClick = onOpenSettings,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .minimumInteractiveComponentSize()
                            .testTag("profile_settings_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = "Settings",
                            tint = Color.White
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp, bottom = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color.White,
                            modifier = Modifier.size(84.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(4.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF475569)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Person,
                                    contentDescription = "User Avatar",
                                    tint = Color.White,
                                    modifier = Modifier.size(48.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = uiState.profile.name,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                        Text(
                            text = uiState.profile.email,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.84f)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            color = Color(0xFFFACC15),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.WorkspacePremium,
                                    contentDescription = null,
                                    tint = Color(0xFF1E293B),
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (uiState.profile.isGuest) "Guest Reader" else "Premium User",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Color(0xFF1E293B)
                                )
                            }
                        }
                    }
                }
            }

            // Menu List matching Reference #8 & #14
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    ProfileListRow(Icons.Filled.Person, "My Profile", onClick = { showEditDialog = true })
                    ProfileListRow(Icons.Filled.Bookmark, "Saved News", onClick = onOpenBookmarks)
                    ProfileListRow(Icons.Filled.History, "Reading History", onClick = { showHistoryDialog = true })
                    ProfileListRow(Icons.Filled.FavoriteBorder, "Favourite Categories", onClick = onOpenAllCategories)
                    ProfileListRow(
                        icon = Icons.Filled.Notifications,
                        title = "Notifications",
                        badgeCount = uiState.unreadNotificationsCount,
                        onClick = onOpenNotifications
                    )
                    ProfileListRow(Icons.Filled.Settings, "App Settings", onClick = onOpenSettings)
                    ProfileListRow(
                        icon = Icons.Filled.Language,
                        title = "Language",
                        trailingValue = uiState.profile.preferredLanguage,
                        onClick = { showLanguageDialog = true }
                    )
                    ProfileListRow(
                        icon = Icons.Filled.Explore,
                        title = "All 15 User Screens Tour",
                        trailingValue = "15",
                        onClick = onOpenScreenDirectory,
                        testTag = "profile_open_directory_button"
                    )
                    ProfileListRow(Icons.Filled.Info, "About Us", onClick = { infoDialogTitle = "About AI News" })
                    ProfileListRow(Icons.AutoMirrored.Filled.HelpOutline, "Help & Support", onClick = { infoDialogTitle = "Help & Support" })
                    ProfileListRow(
                        icon = Icons.AutoMirrored.Filled.Logout,
                        title = "Logout",
                        isDestructive = true,
                        showChevron = false,
                        onClick = onSignOut,
                        testTag = "profile_sign_out_button"
                    )
                }
            }
        }
    }

    if (showEditDialog) {
        var editName by remember { mutableStateOf(uiState.profile.name) }
        var editEmail by remember { mutableStateOf(uiState.profile.email) }
        var editLang by remember { mutableStateOf(uiState.profile.preferredLanguage) }

        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("My Profile") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(value = editName, onValueChange = { editName = it }, label = { Text("Name") }, singleLine = true)
                    OutlinedTextField(value = editEmail, onValueChange = { editEmail = it }, label = { Text("Email") }, singleLine = true)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Hindi", "English").forEach { lang ->
                            FilterChip(selected = editLang == lang, onClick = { editLang = lang }, label = { Text(lang) })
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    onUpdateProfile(editName, editEmail, editLang)
                    showEditDialog = false
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showHistoryDialog) {
        val historyArticles = uiState.readingHistoryIds.mapNotNull { id -> uiState.articles.find { it.id == id } }
        AlertDialog(
            onDismissRequest = { showHistoryDialog = false },
            title = { Text("Reading History") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (historyArticles.isEmpty()) {
                        Text("No articles read yet.")
                    } else {
                        historyArticles.take(5).forEach { art ->
                            Text(
                                text = "• ${art.title}",
                                style = MaterialTheme.typography.bodySmall,
                                color = BrandCobaltBlue,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.clickable {
                                    showHistoryDialog = false
                                    onOpenArticle(art.id)
                                }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showHistoryDialog = false }) { Text("Close") }
            }
        )
    }

    if (showLanguageDialog) {
        AlertDialog(
            onDismissRequest = { showLanguageDialog = false },
            title = { Text("Select News Language") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Hindi", "English").forEach { lang ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSetLanguage(lang)
                                    showLanguageDialog = false
                                }
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(lang, style = MaterialTheme.typography.titleSmall)
                            if (uiState.profile.preferredLanguage == lang) {
                                Icon(Icons.Filled.Check, contentDescription = null, tint = BrandCobaltBlue)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showLanguageDialog = false }) { Text("Close") }
            }
        )
    }

    if (infoDialogTitle != null) {
        AlertDialog(
            onDismissRequest = { infoDialogTitle = null },
            title = { Text(infoDialogTitle.orEmpty()) },
            text = {
                Text("AI News v1.0 fetches live headlines from Google News RSS feeds and provides voice listening & instant reader customization.")
            },
            confirmButton = {
                TextButton(onClick = { infoDialogTitle = null }) { Text("OK") }
            }
        )
    }
}

@Composable
private fun ProfileListRow(
    icon: ImageVector,
    title: String,
    trailingValue: String? = null,
    badgeCount: Int = 0,
    isDestructive: Boolean = false,
    showChevron: Boolean = true,
    onClick: () -> Unit,
    testTag: String? = null
) {
    val contentColor = if (isDestructive) BrandBreakingRed else MaterialTheme.colorScheme.onSurface
    val iconColor = if (isDestructive) BrandBreakingRed else BrandDeepNavy
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
                .clickable(onClick = onClick)
                .padding(horizontal = 18.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(21.dp)
            )
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = if (isDestructive) FontWeight.SemiBold else FontWeight.Medium,
                    fontSize = 15.sp
                ),
                color = contentColor,
                modifier = Modifier.weight(1f)
            )
            if (badgeCount > 0) {
                Surface(
                    color = BrandBreakingRed,
                    shape = CircleShape,
                    modifier = Modifier.size(22.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = badgeCount.toString(),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White
                        )
                    }
                }
                Spacer(modifier = Modifier.width(6.dp))
            }
            if (trailingValue != null) {
                Text(
                    text = trailingValue,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = BrandCobaltBlue
                )
                Spacer(modifier = Modifier.width(4.dp))
            }
            if (showChevron) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        HorizontalDivider(
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
            modifier = Modifier.padding(horizontal = 18.dp)
        )
    }
}

/**
 * Screen 15 (Ref #15): Settings
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    uiState: NewsUiState,
    onBack: () -> Unit,
    onSetLanguage: (String) -> Unit,
    onSelectTheme: (ThemeMode) -> Unit,
    onSelectFontScale: (FontScaleOption) -> Unit,
    onToggleBreakingPush: (Boolean) -> Unit,
    onToggleMorningDigest: (Boolean) -> Unit,
    onToggleTopicUpdates: (Boolean) -> Unit,
    onOpenScreenDirectory: () -> Unit,
    onSignOut: () -> Unit
) {
    val prefs = uiState.preferences
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showTextSizeDialog by remember { mutableStateOf(false) }
    var infoTitle by remember { mutableStateOf<String?>(null) }

    Scaffold(
        modifier = Modifier.testTag("screen_settings"),
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                title = {
                    Text(
                        text = "Settings",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("settings_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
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
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text(
                        text = "App Preferences",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column {
                            SettingsLinkRow(
                                icon = Icons.Filled.Language,
                                title = "Language",
                                value = uiState.profile.preferredLanguage,
                                onClick = { showLanguageDialog = true }
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                            SettingsToggleRow(
                                icon = Icons.Filled.DarkMode,
                                title = "Dark Mode",
                                checked = prefs.themeMode == ThemeMode.DARK,
                                onCheckedChange = { dark ->
                                    onSelectTheme(if (dark) ThemeMode.DARK else ThemeMode.LIGHT)
                                },
                                testTag = "settings_dark_switch"
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                            SettingsLinkRow(
                                icon = Icons.Filled.FormatSize,
                                title = "Text Size",
                                value = prefs.fontScale.label,
                                onClick = { showTextSizeDialog = true }
                            )
                        }
                    }
                }

                item {
                    Text(
                        text = "Notification Settings",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column {
                            SettingsToggleRow(
                                icon = Icons.Filled.LocalFireDepartment,
                                title = "Breaking News",
                                checked = prefs.breakingPushEnabled,
                                onCheckedChange = onToggleBreakingPush
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                            SettingsToggleRow(
                                icon = Icons.Filled.NotificationsActive,
                                title = "News Updates",
                                checked = prefs.morningDigestEnabled,
                                onCheckedChange = onToggleMorningDigest
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                            SettingsToggleRow(
                                icon = Icons.Filled.Newspaper,
                                title = "Entertainment",
                                checked = prefs.topicUpdatesEnabled,
                                onCheckedChange = onToggleTopicUpdates
                            )
                        }
                    }
                }

                item {
                    Text(
                        text = "Other Options",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column {
                            SettingsLinkRow(
                                icon = Icons.Filled.Explore,
                                title = "All 15 User Screens",
                                value = "Open",
                                onClick = onOpenScreenDirectory,
                                testTag = "settings_screen_directory_button"
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                            SettingsLinkRow(Icons.Filled.Info, "About Us", null) { infoTitle = "About Us" }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                            SettingsLinkRow(Icons.AutoMirrored.Filled.HelpOutline, "Help & Support", null) { infoTitle = "Help & Support" }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                            SettingsLinkRow(Icons.Filled.PrivacyTip, "Privacy Policy", null) { infoTitle = "Privacy Policy" }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(onClick = onSignOut)
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, tint = BrandBreakingRed)
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = "Logout",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = BrandBreakingRed
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showLanguageDialog) {
        AlertDialog(
            onDismissRequest = { showLanguageDialog = false },
            title = { Text("News Language") },
            text = {
                Column {
                    listOf("Hindi", "English").forEach { lang ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSetLanguage(lang)
                                    showLanguageDialog = false
                                }
                                .padding(vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(lang, style = MaterialTheme.typography.titleSmall)
                            if (uiState.profile.preferredLanguage == lang) {
                                Icon(Icons.Filled.Check, contentDescription = null, tint = BrandCobaltBlue)
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showLanguageDialog = false }) { Text("Done") } }
        )
    }

    if (showTextSizeDialog) {
        AlertDialog(
            onDismissRequest = { showTextSizeDialog = false },
            title = { Text("Article Text Size") },
            text = {
                Column {
                    FontScaleOption.entries.forEach { scale ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSelectFontScale(scale)
                                    showTextSizeDialog = false
                                }
                                .padding(vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(scale.label, style = MaterialTheme.typography.titleSmall)
                            if (prefs.fontScale == scale) {
                                Icon(Icons.Filled.Check, contentDescription = null, tint = BrandCobaltBlue)
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showTextSizeDialog = false }) { Text("Done") } }
        )
    }

    if (infoTitle != null) {
        AlertDialog(
            onDismissRequest = { infoTitle = null },
            title = { Text(infoTitle.orEmpty()) },
            text = { Text("AI News delivers live Google News RSS headlines, breaking updates, and audio news narration.") },
            confirmButton = { TextButton(onClick = { infoTitle = null }) { Text("OK") } }
        )
    }
}

@Composable
private fun SettingsLinkRow(
    icon: ImageVector,
    title: String,
    value: String?,
    testTag: String? = null,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = BrandDeepNavy, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
        if (value != null) {
            Text(value, style = MaterialTheme.typography.bodyMedium, color = BrandCobaltBlue)
            Spacer(modifier = Modifier.width(4.dp))
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SettingsToggleRow(
    icon: ImageVector,
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = BrandDeepNavy, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = BrandCobaltBlue
            ),
            modifier = if (testTag != null) Modifier.testTag(testTag) else Modifier
        )
    }
}
