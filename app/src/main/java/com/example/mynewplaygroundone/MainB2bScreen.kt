package com.example.mynewplaygroundone

import android.util.Log
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mynewplaygroundone.presentation.ui.theme.MyNewPlaygroundOneTheme

private val B2bNavy = Color(0xFF041E42)
private val B2bYellow = Color(0xFFFFC220)
private val B2bBlue = Color(0xFF0071DC)
private val B2bGrayText = Color(0xFF46474A)
private val B2bLightGray = Color(0xFF74767C)
private val B2bDivider = Color(0xFFE3E4E5)

data class B2bPromo(
    val title: String,
    val subtitle: String,
    @DrawableRes val imageRes: Int,
    val sponsored: Boolean = true,
)

private enum class B2bTab(val label: String) {
    Shop("Shop"), MyItems("My Items"), Search("Search"), Services("Services"), Account("Account")
}

private val defaultPromos = listOf(
    B2bPromo("Frozen kids meals", "Buy products such as Macaroni and Cheese", R.drawable.enchiladas_ic),
    B2bPromo("Office snacks", "Stock up on breakfast and pantry staples", R.drawable.strawberry_pie_1),
    B2bPromo("Breakroom drinks", "Juice, water and coffee for the team", R.drawable.juice),
)

/**
 * B2B shopping home screen: navy header (sign-in, logo, cart, search bar,
 * delivery-location row), a carousel of promo cards, a deals banner and
 * a five-tab bottom navigation bar.
 */
@Composable
fun MainB2bScreen(
    modifier: Modifier = Modifier,
    promos: List<B2bPromo> = defaultPromos,
    zipCode: String = "95829",
    cartTotal: String = "US$0.00",
    cartCount: Int = 0,
    onSignInClick: () -> Unit = {},
    onCartClick: () -> Unit = {},
    onSearchClick: () -> Unit = {},
    onLocationClick: () -> Unit = {},
    onPromoSeeAllClick: (B2bPromo) -> Unit = {},
    onDealsClick: () -> Unit = {},
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(B2bTab.Shop.ordinal) }

    Scaffold(
        modifier = modifier,
        containerColor = Color.White,
        topBar = {
            B2bHeader(
                zipCode = zipCode,
                cartTotal = cartTotal,
                cartCount = cartCount,
                onSignInClick = onSignInClick,
                onCartClick = onCartClick,
                onSearchClick = onSearchClick,
                onLocationClick = onLocationClick,
            )
        },
        bottomBar = {
            B2bBottomBar(
                selected = B2bTab.entries[selectedTab],
                onSelect = { selectedTab = it.ordinal },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = innerPadding.calculateBottomPadding() + 16.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            item { PromoCarousel(promos = promos, onSeeAllClick = onPromoSeeAllClick) }
            item {
                DealsBanner(
                    text = "Black Friday Deals",
                    onClick = {
                        Log.d("MainB2bScreen", "Black Fridday button clicked")
                        onDealsClick()
                    },
                )
            }
        }
    }
}

// region Header

@Composable
private fun B2bHeader(
    zipCode: String,
    cartTotal: String,
    cartCount: Int,
    onSignInClick: () -> Unit,
    onCartClick: () -> Unit,
    onSearchClick: () -> Unit,
    onLocationClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(B2bNavy)
            .statusBarsPadding()
            .padding(horizontal = 16.dp),
    ) {
        // Sign Up | logo | cart
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
        ) {
            Text(
                text = "Sign Up",
                color = Color.White,
                fontSize = 17.sp,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .clickable(onClick = onSignInClick),
            )
            Row(
                modifier = Modifier.align(Alignment.Center),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                SparkLogo(size = 30.dp)
                Spacer(Modifier.width(4.dp))
                Text(
                    text = "Business",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Medium,
                )
            }
            Column(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .clickable(onClick = onCartClick),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box {
                    CartIcon(size = 26.dp)
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = 6.dp, y = (-4).dp)
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(B2bYellow),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = cartCount.toString(),
                            color = Color.Black,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
                Text(text = cartTotal, color = Color.White, fontSize = 10.sp)
            }
        }

        // Search bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .clip(RoundedCornerShape(percent = 50))
                .background(Color.White)
                .clickable(onClick = onSearchClick)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_search),
                contentDescription = null,
                tint = Color.Black,
                modifier = Modifier.size(26.dp),
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Search Walmart Business",
                color = B2bLightGray,
                fontSize = 17.sp,
                modifier = Modifier.weight(1f),
            )
            BarcodeIcon(size = 24.dp)
        }

        // Delivery location row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onLocationClick)
                .padding(vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 12.dp, height = 16.dp)
                        .rotate(-20f)
                        .clip(RoundedCornerShape(2.dp))
                        .background(B2bBlue),
                )
            }
            Spacer(Modifier.width(10.dp))
            Text(
                text = "How do you want your items?",
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
            )
            Box(
                modifier = Modifier
                    .padding(horizontal = 10.dp)
                    .width(1.dp)
                    .height(18.dp)
                    .background(Color.White),
            )
            Text(text = zipCode, color = Color.White, fontSize = 14.sp)
            Spacer(Modifier.weight(1f))
            ChevronDown(size = 16.dp, color = Color.White)
        }
    }
}

// endregion

// region Promo carousel

@Composable
private fun PromoCarousel(
    promos: List<B2bPromo>,
    onSeeAllClick: (B2bPromo) -> Unit,
) {
    val pagerState = rememberPagerState(pageCount = { promos.size })

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
    ) {
        HorizontalPager(state = pagerState) { page ->
            PromoPage(promo = promos[page], onSeeAllClick = { onSeeAllClick(promos[page]) })
        }

        // Pause control + page track
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 96.dp, end = 80.dp, top = 8.dp, bottom = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            PauseIcon(size = 10.dp)
            Spacer(Modifier.width(14.dp))
            PageTrack(
                pageCount = promos.size,
                currentPage = pagerState.currentPage,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun PromoPage(promo: B2bPromo, onSeeAllClick: () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Image(
            painter = painterResource(promo.imageRes),
            contentDescription = promo.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(376f / 210f),
        )
        Column(modifier = Modifier.padding(start = 18.dp, end = 18.dp, top = 40.dp)) {
            Text(
                text = promo.title,
                color = Color.Black,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = promo.subtitle,
                color = B2bGrayText,
                fontSize = 14.sp,
                lineHeight = 22.sp,
                modifier = Modifier.fillMaxWidth(0.7f),
            )
            Spacer(Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedButton(
                    onClick = onSeeAllClick,
                    shape = RoundedCornerShape(percent = 50),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color.Black),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                ) {
                    Text(
                        text = "See all",
                        color = Color.Black,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
                Spacer(Modifier.weight(1f))
                if (promo.sponsored) {
                    Text(text = "Sponsored", color = B2bLightGray, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
private fun PageTrack(pageCount: Int, currentPage: Int, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.height(4.dp)) {
        val y = size.height / 2
        drawLine(
            color = B2bDivider,
            start = Offset(0f, y),
            end = Offset(size.width, y),
            strokeWidth = 1.dp.toPx(),
        )
        if (pageCount > 0) {
            val segment = size.width / pageCount
            drawRoundRect(
                color = Color.Gray,
                topLeft = Offset(segment * currentPage, 0f),
                size = Size(segment, size.height),
                cornerRadius = CornerRadius(size.height / 2),
            )
        }
    }
}

// endregion

@Composable
private fun DealsBanner(text: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Color.Black)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
        )
    }
}

// region Bottom bar

@Composable
private fun B2bBottomBar(selected: B2bTab, onSelect: (B2bTab) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .navigationBarsPadding(),
    ) {
        HorizontalDivider(color = B2bDivider)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
        ) {
            B2bTab.entries.forEach { tab ->
                val tint = if (tab == selected) B2bBlue else B2bGrayText
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                        .clickable { onSelect(tab) },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    B2bTabIcon(tab = tab, tint = tint)
                    Spacer(Modifier.height(4.dp))
                    Text(text = tab.label, color = tint, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun B2bTabIcon(tab: B2bTab, tint: Color) {
    val iconModifier = Modifier.size(24.dp)
    when (tab) {
        B2bTab.Shop -> Icon(painterResource(R.drawable.ic_home), null, iconModifier, tint)
        B2bTab.MyItems -> Icon(painterResource(R.drawable.ic_list_alt), null, iconModifier, tint)
        B2bTab.Search -> Icon(painterResource(R.drawable.ic_search), null, iconModifier, tint)
        B2bTab.Account -> Icon(painterResource(R.drawable.ic_account_circle), null, iconModifier, tint)
        B2bTab.Services -> Canvas(iconModifier) {
            // 2x2 grid of rings
            val r = size.minDimension * 0.2f
            val stroke = Stroke(width = 1.5.dp.toPx())
            listOf(0.28f to 0.28f, 0.72f to 0.28f, 0.28f to 0.72f, 0.72f to 0.72f).forEach { (x, y) ->
                drawCircle(tint, r, Offset(size.width * x, size.height * y), style = stroke)
            }
        }
    }
}

// endregion

// region Small drawn icons

/** Six-petal spark, drawn rather than using any brand asset. */
@Composable
private fun SparkLogo(size: Dp) {
    Canvas(Modifier.size(size)) {
        val c = center
        val inner = this.size.minDimension * 0.16f
        val outer = this.size.minDimension * 0.48f
        repeat(6) { i ->
            val angle = Math.toRadians(i * 60.0 - 90.0)
            val dx = kotlin.math.cos(angle).toFloat()
            val dy = kotlin.math.sin(angle).toFloat()
            drawLine(
                color = B2bYellow,
                start = Offset(c.x + dx * inner, c.y + dy * inner),
                end = Offset(c.x + dx * outer, c.y + dy * outer),
                strokeWidth = this.size.minDimension * 0.14f,
                cap = StrokeCap.Round,
            )
        }
    }
}

@Composable
private fun CartIcon(size: Dp) {
    Canvas(Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val stroke = 2.dp.toPx()
        drawLine(Color.White, Offset(0f, h * 0.15f), Offset(w * 0.2f, h * 0.15f), stroke, StrokeCap.Round)
        drawLine(Color.White, Offset(w * 0.2f, h * 0.15f), Offset(w * 0.32f, h * 0.65f), stroke, StrokeCap.Round)
        drawLine(Color.White, Offset(w * 0.32f, h * 0.65f), Offset(w * 0.88f, h * 0.65f), stroke, StrokeCap.Round)
        drawLine(Color.White, Offset(w * 0.88f, h * 0.65f), Offset(w * 0.95f, h * 0.3f), stroke, StrokeCap.Round)
        drawLine(Color.White, Offset(w * 0.95f, h * 0.3f), Offset(w * 0.24f, h * 0.3f), stroke, StrokeCap.Round)
        drawCircle(Color.White, stroke, Offset(w * 0.4f, h * 0.85f))
        drawCircle(Color.White, stroke, Offset(w * 0.8f, h * 0.85f))
    }
}

@Composable
private fun BarcodeIcon(size: Dp) {
    Canvas(Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val stroke = 1.5.dp.toPx()
        val corner = w * 0.22f
        // Corner brackets
        listOf(
            Triple(Offset(0f, 0f), 1f, 1f),
            Triple(Offset(w, 0f), -1f, 1f),
            Triple(Offset(0f, h), 1f, -1f),
            Triple(Offset(w, h), -1f, -1f),
        ).forEach { (p, sx, sy) ->
            drawLine(Color.Black, p, Offset(p.x + corner * sx, p.y), stroke)
            drawLine(Color.Black, p, Offset(p.x, p.y + corner * sy), stroke)
        }
        // Bars
        val bars = listOf(0.25f to 2f, 0.36f to 1f, 0.45f to 2.5f, 0.56f to 1f, 0.64f to 2f, 0.75f to 1f)
        bars.forEach { (x, width) ->
            drawLine(
                Color.Black,
                Offset(w * x, h * 0.28f),
                Offset(w * x, h * 0.72f),
                width.dp.toPx(),
            )
        }
    }
}

@Composable
private fun ChevronDown(size: Dp, color: Color) {
    Canvas(Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val stroke = 2.dp.toPx()
        drawLine(color, Offset(0f, h * 0.3f), Offset(w / 2, h * 0.75f), stroke, StrokeCap.Round)
        drawLine(color, Offset(w / 2, h * 0.75f), Offset(w, h * 0.3f), stroke, StrokeCap.Round)
    }
}

@Composable
private fun PauseIcon(size: Dp) {
    Canvas(Modifier.size(size)) {
        val barWidth = this.size.width * 0.28f
        drawRect(Color.Black, Offset(0f, 0f), Size(barWidth, this.size.height))
        drawRect(Color.Black, Offset(this.size.width - barWidth, 0f), Size(barWidth, this.size.height))
    }
}

// endregion

@Preview(showBackground = true, showSystemUi = true, device = "id:pixel_5")
@Composable
private fun MainB2bScreenPreview() {
    MyNewPlaygroundOneTheme {
        MainB2bScreen()
    }
}
