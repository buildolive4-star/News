package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudQueue
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FiberManualRecord
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.SportsCricket
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.example.model.NewsArticle
import com.example.ui.navigation.AllUserPanelScreens
import com.example.ui.theme.BrandBreakingRed
import com.example.ui.theme.BrandCobaltBlue
import com.example.ui.theme.BrandDeepNavy
import com.example.ui.theme.BreakingCrimson
import com.example.ui.theme.UiSansFamily

@Composable
fun categoryIconFor(iconKey: String): ImageVector = when (iconKey) {
    "national" -> Icons.Filled.Flag
    "international" -> Icons.Filled.Public
    "politics" -> Icons.Filled.AccountBalance
    "business" -> Icons.Filled.TrendingUp
    "technology" -> Icons.Filled.Memory
    "sports" -> Icons.Filled.SportsCricket
    "entertainment" -> Icons.Filled.Movie
    "education" -> Icons.Filled.School
    "health" -> Icons.Filled.LocalHospital
    "science" -> Icons.Filled.Science
    "automobile" -> Icons.Filled.DirectionsCar
    "lifestyle" -> Icons.Filled.Favorite
    "weather" -> Icons.Filled.WbSunny
    "government" -> Icons.Filled.Gavel
    "more" -> Icons.Filled.MoreHoriz
    else -> Icons.Filled.CloudQueue
}

@Composable
fun categoryTintColor(iconKey: String): Color = when (iconKey) {
    "national" -> Color(0xFFE65100)
    "international" -> Color(0xFF0B48B8)
    "politics" -> Color(0xFF92400E)
    "business" -> Color(0xFF1D4ED8)
    "technology" -> Color(0xFF0284C7)
    "sports" -> Color(0xFFDC2626)
    "entertainment" -> Color(0xFF7C3AED)
    "education" -> Color(0xFF1E3A8A)
    "health" -> Color(0xFFE11D48)
    "science" -> Color(0xFF0891B2)
    "automobile" -> Color(0xFFDC2626)
    "lifestyle" -> Color(0xFFEC4899)
    "weather" -> Color(0xFFF59E0B)
    "government" -> Color(0xFF334155)
    else -> Color(0xFF475569)
}

/**
 * Exact compact "AI NEWS" header logo matching Reference Image 1 (#3 Home Page)
 */
@Composable
fun AiNewsCompactLogo(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        listOf(Color(0xFF3B82F6), BrandCobaltBlue, BrandDeepNavy)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.28f),
                    radius = size.minDimension * 0.36f,
                    style = Stroke(width = 1.dp.toPx())
                )
            }
            Text(
                text = "AI",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontFamily = UiSansFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontStyle = FontStyle.Italic,
                    fontSize = 13.sp
                ),
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.width(4.dp))
        Surface(
            color = BrandBreakingRed,
            shape = RoundedCornerShape(5.dp),
            modifier = Modifier.graphicsLayer { rotationZ = -3f }
        ) {
            Text(
                text = "NEWS",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontStyle = FontStyle.Italic,
                    fontSize = 14.sp,
                    letterSpacing = 0.5.sp
                ),
                color = Color.White,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
            )
        }
    }
}

/**
 * Hero "AI NEWS" Globe + Ribbon Emblem matching Reference Image 1 (#1 Splash & #2 Login)
 */
@Composable
fun AiNewsGlobeEmblem(
    size: Dp = 112.dp,
    darkSurface: Boolean = false,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.size(width = size * 1.45f, height = size),
        contentAlignment = Alignment.Center
    ) {
        // Blue Globe behind
        Box(
            modifier = Modifier
                .size(size * 0.86f)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0xFF60A5FA), Color(0xFF1D4ED8), BrandDeepNavy)
                    )
                )
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val r = this.size.minDimension / 2f
                val c = center
                drawCircle(
                    color = Color.White.copy(alpha = 0.25f),
                    radius = r * 0.72f,
                    center = c,
                    style = Stroke(width = 1.2.dp.toPx())
                )
                drawLine(
                    color = Color.White.copy(alpha = 0.22f),
                    start = Offset(0f, c.y),
                    end = Offset(this.size.width, c.y),
                    strokeWidth = 1.dp.toPx()
                )
                drawLine(
                    color = BrandBreakingRed,
                    start = Offset(0f, this.size.height * 0.65f),
                    end = Offset(this.size.width, this.size.height * 0.2f),
                    strokeWidth = 4.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "AI",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontStyle = FontStyle.Italic,
                    fontSize = if (size >= 100.dp) 34.sp else 24.sp
                ),
                color = if (darkSurface) Color.White else BrandDeepNavy
            )
            Surface(
                color = BrandBreakingRed,
                shape = RoundedCornerShape(8.dp),
                shadowElevation = 4.dp,
                modifier = Modifier.graphicsLayer { rotationZ = -4f }
            ) {
                Text(
                    text = "NEWS",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontFamily = UiSansFamily,
                        fontWeight = FontWeight.ExtraBold,
                        fontStyle = FontStyle.Italic,
                        fontSize = if (size >= 100.dp) 24.sp else 16.sp,
                        letterSpacing = 1.sp
                    ),
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 3.dp)
                )
            }
        }
    }
}

/**
 * Real Coil AsyncImage loader for Google News images with graceful fallback to bundled artwork/gradient
 */
@Composable
fun ArticleCoverVisual(
    article: NewsArticle,
    modifier: Modifier = Modifier
) {
    ArticleImageBox(
        imageUrl = article.imageUrl,
        fallbackRes = article.imageRes,
        contentDescription = article.title,
        gradientStart = article.coverGradientStart,
        gradientEnd = article.coverGradientEnd,
        iconKey = article.categoryId,
        modifier = modifier
    )
}

@Composable
fun ArticleImageBox(
    imageUrl: String?,
    @DrawableRes fallbackRes: Int?,
    contentDescription: String,
    gradientStart: Color = BrandDeepNavy,
    gradientEnd: Color = BrandCobaltBlue,
    iconKey: String = "national",
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        if (!imageUrl.isNullOrBlank()) {
            SubcomposeAsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(imageUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = contentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                loading = {
                    FallbackCoverContent(fallbackRes, contentDescription, gradientStart, gradientEnd, iconKey)
                },
                error = {
                    FallbackCoverContent(fallbackRes, contentDescription, gradientStart, gradientEnd, iconKey)
                }
            )
        } else {
            FallbackCoverContent(fallbackRes, contentDescription, gradientStart, gradientEnd, iconKey)
        }
    }
}

@Composable
private fun FallbackCoverContent(
    @DrawableRes fallbackRes: Int?,
    contentDescription: String,
    gradientStart: Color,
    gradientEnd: Color,
    iconKey: String
) {
    if (fallbackRes != null) {
        Image(
            painter = painterResource(id = fallbackRes),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    } else {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.linearGradient(listOf(gradientStart, gradientEnd))),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = categoryIconFor(iconKey),
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.28f),
                modifier = Modifier.size(36.dp)
            )
        }
    }
}

@Composable
fun LivePulseDot(
    color: Color = BreakingCrimson,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "live_pulse")
    val alpha by transition.animateFloat(
        initialValue = 1f,
        targetValue = 0.25f,
        animationSpec = infiniteRepeatable(
            animation = tween(750),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_alpha"
    )
    Icon(
        imageVector = Icons.Filled.FiberManualRecord,
        contentDescription = "Live",
        tint = color.copy(alpha = alpha),
        modifier = modifier.size(9.dp)
    )
}

@Composable
fun ArticleListCard(
    article: NewsArticle,
    isBookmarked: Boolean,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit,
    onShare: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .testTag("article_card_${article.id}"),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f))
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(width = 104.dp, height = 78.dp)
                    .clip(RoundedCornerShape(10.dp))
            ) {
                ArticleCoverVisual(article = article, modifier = Modifier.fillMaxSize())
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = article.title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        lineHeight = 19.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${article.source} • ${article.publishedAgo}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("bookmark_card_${article.id}")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Save article",
                            tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrototypeScreenDirectorySheet(
    onDismiss: () -> Unit,
    onNavigateToRoute: (String) -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "AI News User Panel · 15 Screens",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Tap any screen to inspect it directly",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, contentDescription = "Close directory")
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            LazyColumn(
                contentPadding = PaddingValues(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.height(420.dp)
            ) {
                items(AllUserPanelScreens) { item ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                onDismiss()
                                onNavigateToRoute(item.route)
                            }
                            .testTag("directory_screen_${item.number}"),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary,
                                shape = CircleShape,
                                modifier = Modifier.size(28.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = item.number.toString(),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color.White
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = item.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
