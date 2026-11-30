package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.LiveChannel
import com.example.model.VideoFilterTab
import com.example.model.VideoNewsItem
import com.example.ui.components.ArticleImageBox
import com.example.ui.components.LivePulseDot
import com.example.ui.components.NewsVideoPlayer
import com.example.ui.theme.BrandBreakingRed
import com.example.ui.theme.BrandCobaltBlue
import com.example.ui.theme.BrandDeepNavy
import com.example.viewmodel.NewsUiState

/**
 * Screen 16: Live TV & Video News (Media3 ExoPlayer + Live Channels + Short Reels + Bulletins)
 */
@Composable
fun LiveVideoScreen(
    uiState: NewsUiState,
    onSelectChannel: (LiveChannel) -> Unit,
    onSelectVideo: (VideoNewsItem) -> Unit,
    onSelectFilterTab: (VideoFilterTab) -> Unit,
    onRefreshChannels: () -> Unit,
    onOpenArticle: (String) -> Unit
) {
    val bulletins = uiState.videoItems.filter { !it.isShort }
    val shorts = uiState.videoItems.filter { it.isShort }
    val latestBreaking = uiState.breakingAlerts.firstOrNull()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("screen_live_video"),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
        ) {
            // Clean Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = BrandBreakingRed,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.size(32.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.LiveTv,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Live TV & Video News",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            LivePulseDot(color = BrandBreakingRed, modifier = Modifier.size(7.dp))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "24×7 Live Channels · Hindi & Global",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                IconButton(onClick = onRefreshChannels) {
                    Icon(Icons.Filled.Refresh, contentDescription = "Refresh live channels")
                }
            }

            // Sticky Theater Video Player
            NewsVideoPlayer(
                streamUrl = uiState.activeVideoStreamUrl,
                fallbackUrl = uiState.activeVideoFallbackUrl,
                title = uiState.activeVideoTitle,
                sourceLabel = uiState.activeVideoSource,
                isLive = uiState.activeVideoIsLive,
                modifier = Modifier.testTag("live_video_player")
            )

            // Red Live Breaking Ticker Strip right under player
            if (latestBreaking != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(BrandDeepNavy)
                        .clickable { onOpenArticle(latestBreaking.articleId) }
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = BrandBreakingRed,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = "BREAKING",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = latestBreaking.headline,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Filter Pills
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                VideoFilterTab.entries.forEach { tab ->
                    val selected = uiState.videoFilterTab == tab
                    Surface(
                        color = if (selected) BrandCobaltBlue else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { onSelectFilterTab(tab) }
                            .testTag("video_tab_${tab.name}")
                    ) {
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp)
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (uiState.videoFilterTab == VideoFilterTab.ALL || uiState.videoFilterTab == VideoFilterTab.LIVE_TV) {
                    item {
                        Text(
                            text = "Live News Channels",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier.padding(horizontal = 14.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 14.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(uiState.liveChannels, key = { it.id }) { channel ->
                                val isSelected = uiState.activeVideoIsLive && uiState.selectedLiveChannelId == channel.id
                                Surface(
                                    modifier = Modifier
                                        .width(176.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable { onSelectChannel(channel) }
                                        .testTag("live_channel_${channel.id}"),
                                    shape = RoundedCornerShape(14.dp),
                                    color = MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(
                                        width = if (isSelected) 2.dp else 1.dp,
                                        color = if (isSelected) BrandBreakingRed else MaterialTheme.colorScheme.outline
                                    )
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(38.dp)
                                                    .clip(RoundedCornerShape(10.dp))
                                                    .background(
                                                        Brush.linearGradient(
                                                            listOf(channel.accentStart, channel.accentEnd)
                                                        )
                                                    ),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = channel.shortBadge,
                                                    style = MaterialTheme.typography.labelLarge.copy(
                                                        fontWeight = FontWeight.ExtraBold
                                                    ),
                                                    color = Color.White
                                                )
                                            }
                                            Surface(
                                                color = if (isSelected) BrandBreakingRed else Color(0xFFFFE5E5),
                                                shape = RoundedCornerShape(6.dp)
                                            ) {
                                                Row(
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    LivePulseDot(
                                                        color = if (isSelected) Color.White else BrandBreakingRed,
                                                        modifier = Modifier.size(6.dp)
                                                    )
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Text(
                                                        text = if (isSelected) "PLAYING" else "LIVE",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = if (isSelected) Color.White else BrandBreakingRed
                                                    )
                                                }
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(10.dp))
                                        Text(
                                            text = channel.name,
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = channel.currentProgram,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = "${channel.language} · ${channel.viewersCount}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = BrandCobaltBlue
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (uiState.videoFilterTab == VideoFilterTab.ALL || uiState.videoFilterTab == VideoFilterTab.SHORTS) {
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Videocam,
                                contentDescription = null,
                                tint = BrandBreakingRed,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Short News Reels (60s)",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 14.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(shorts, key = { it.id }) { reel ->
                                val isActive = uiState.activeVideoId == reel.id
                                Box(
                                    modifier = Modifier
                                        .width(136.dp)
                                        .height(206.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable { onSelectVideo(reel) }
                                        .testTag("video_short_${reel.id}")
                                ) {
                                    ArticleImageBox(
                                        imageUrl = reel.thumbnailUrl,
                                        fallbackRes = reel.thumbnailRes,
                                        contentDescription = reel.title,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .background(
                                                Brush.verticalGradient(
                                                    listOf(Color.Black.copy(alpha = 0.1f), Color.Black.copy(alpha = 0.84f))
                                                )
                                            )
                                    )
                                    Surface(
                                        color = if (isActive) BrandBreakingRed else Color.Black.copy(alpha = 0.55f),
                                        shape = CircleShape,
                                        modifier = Modifier
                                            .align(Alignment.Center)
                                            .size(40.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Filled.PlayArrow,
                                                contentDescription = "Play short",
                                                tint = Color.White
                                            )
                                        }
                                    }
                                    Surface(
                                        color = Color.Black.copy(alpha = 0.6f),
                                        shape = RoundedCornerShape(6.dp),
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(8.dp)
                                    ) {
                                        Text(
                                            text = reel.duration,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    Column(
                                        modifier = Modifier
                                            .align(Alignment.BottomStart)
                                            .padding(10.dp)
                                    ) {
                                        Text(
                                            text = reel.title,
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                lineHeight = 16.sp
                                            ),
                                            color = Color.White,
                                            maxLines = 3,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(
                                            text = "${reel.views} views",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White.copy(alpha = 0.78f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (uiState.videoFilterTab == VideoFilterTab.ALL || uiState.videoFilterTab == VideoFilterTab.BULLETINS) {
                    item {
                        Text(
                            text = "Top Video Bulletins",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier.padding(horizontal = 14.dp)
                        )
                    }
                    items(bulletins, key = { it.id }) { item ->
                        val isActive = uiState.activeVideoId == item.id
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onSelectVideo(item) }
                                .testTag("video_bulletin_${item.id}"),
                            shape = RoundedCornerShape(14.dp),
                            color = if (isActive) Color(0xFFE9F0FC) else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(
                                1.dp,
                                if (isActive) BrandCobaltBlue else MaterialTheme.colorScheme.outline
                            )
                        ) {
                            Column {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(width = 122.dp, height = 80.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                    ) {
                                        ArticleImageBox(
                                            imageUrl = item.thumbnailUrl,
                                            fallbackRes = item.thumbnailRes,
                                            contentDescription = item.title,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                        Box(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .background(Color.Black.copy(alpha = 0.25f))
                                        )
                                        Surface(
                                            color = Color.Black.copy(alpha = 0.68f),
                                            shape = CircleShape,
                                            modifier = Modifier
                                                .align(Alignment.Center)
                                                .size(32.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    imageVector = Icons.Filled.PlayArrow,
                                                    contentDescription = null,
                                                    tint = Color.White,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }
                                        Surface(
                                            color = Color.Black.copy(alpha = 0.78f),
                                            shape = RoundedCornerShape(4.dp),
                                            modifier = Modifier
                                                .align(Alignment.BottomEnd)
                                                .padding(4.dp)
                                        ) {
                                            Text(
                                                text = item.duration,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White,
                                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                            )
                                        }
                                    }

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = item.categoryName.uppercase(),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = BrandBreakingRed
                                        )
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(
                                            text = item.title,
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Spacer(modifier = Modifier.height(5.dp))
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "${item.source} · ${item.views}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.weight(1f)
                                            )
                                            TextButton(
                                                onClick = { onOpenArticle(item.linkedArticleId) },
                                                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Filled.Article,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(14.dp)
                                                )
                                                Spacer(modifier = Modifier.width(3.dp))
                                                Text("Read", fontSize = 12.sp)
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
    }
}
