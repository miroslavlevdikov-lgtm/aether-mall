package com.aethermall.app.ui.composable.screen.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.aethermall.app.R
import com.aethermall.app.data.model.ATHL
import com.aethermall.app.data.model.ATHLCategory
import com.aethermall.app.ui.composable.shared.GRDSHContentWrapper
import com.aethermall.app.ui.composable.shared.GRDSHEmptyView
import com.aethermall.app.ui.state.ATHLDataUiState
import com.aethermall.app.ui.theme.ChipBackground
import com.aethermall.app.ui.theme.GoldAccent
import com.aethermall.app.ui.theme.MutedSlate
import com.aethermall.app.ui.theme.NavyDark
import com.aethermall.app.ui.theme.OnPrimaryLight
import com.aethermall.app.ui.viewmodel.ATHLViewModel
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: ATHLViewModel = koinViewModel(),
    onNavigateToATHLDetails: (athlId: Int) -> Unit,
) {
    val athlsState by viewModel.athlsState.collectAsState()
    HomeContent(
        athlsState = athlsState,
        modifier = modifier,
        onNavigateToATHLDetails = onNavigateToATHLDetails,
        onAddATHLToCart = viewModel::addToCart
    )
}

@Composable
private fun HomeContent(
    athlsState: ATHLDataUiState<List<ATHL>>,
    modifier: Modifier = Modifier,
    onNavigateToATHLDetails: (athlId: Int) -> Unit,
    onAddATHLToCart: (athlId: Int) -> Unit,
) {
    Column(modifier = modifier) {
        GRDSHContentWrapper(
            dataState = athlsState,
            dataPopulated = {
                val data = (athlsState as ATHLDataUiState.Populated).data
                ATHLsPopulated(
                    athls = data,
                    onNavigateToATHLDetails = onNavigateToATHLDetails,
                    onAddATHLToCart = onAddATHLToCart
                )
            },
            dataEmpty = {
                GRDSHEmptyView(
                    primaryText = stringResource(R.string.athls_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize()
                )
            },
        )
    }
}

@Composable
private fun ATHLsPopulated(
    athls: List<ATHL>,
    modifier: Modifier = Modifier,
    onNavigateToATHLDetails: (athlId: Int) -> Unit,
    onAddATHLToCart: (athlId: Int) -> Unit
) {
    val featuredATHLs = athls.take(5)
    val pagerState = rememberPagerState(pageCount = { featuredATHLs.size })
    var selectedCategory by remember { mutableStateOf<ATHLCategory?>(null) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(4000)
            pagerState.animateScrollToPage((pagerState.currentPage + 1) % featuredATHLs.size)
        }
    }

    val filteredATHLs =
        if (selectedCategory == null) athls else athls.filter { it.category == selectedCategory }

    LazyColumn(modifier = modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 16.dp)) {
        item {
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalPager(
                state = pagerState,
                contentPadding = PaddingValues(horizontal = 16.dp),
                pageSpacing = 12.dp
            ) { page ->
                FeaturedCard(
                    athl = featuredATHLs[page],
                    onClick = { onNavigateToATHLDetails(featuredATHLs[page].id) })
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                repeat(featuredATHLs.size) { index ->
                    val isSelected = pagerState.currentPage == index
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 3.dp)
                            .size(if (isSelected) 8.dp else 5.dp)
                            .clip(CircleShape)
                            .background(if (isSelected) NavyDark else MutedSlate.copy(alpha = 0.4f))
                    )
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Shop by Category",
                style = MaterialTheme.typography.titleMedium,
                color = NavyDark,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    CategoryChip(
                        label = "All",
                        isSelected = selectedCategory == null,
                        onClick = { selectedCategory = null })
                }
                items(ATHLCategory.entries.toList()) { cat ->
                    CategoryChip(
                        label = cat.name.replace("_", " ").lowercase()
                            .replaceFirstChar { it.uppercase() },
                        isSelected = selectedCategory == cat,
                        onClick = { selectedCategory = cat })
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "All ATHLs",
                style = MaterialTheme.typography.titleMedium,
                color = NavyDark,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
        val chunked = filteredATHLs.chunked(2)
        items(chunked) { rowATHLs ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowATHLs.forEach { athl ->
                    ATHLGridCard(
                        athl = athl,
                        onClick = { onNavigateToATHLDetails(athl.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (rowATHLs.size == 1) Spacer(modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun FeaturedCard(athl: ATHL, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() }) {
        Image(
            painter = painterResource(athl.imageRes),
            contentDescription = athl.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.65f)
                        )
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Text(
                text = athl.title,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "£${String.format("%.2f", athl.price)}",
                style = MaterialTheme.typography.bodySmall,
                color = GoldAccent
            )
        }
    }
}

@Composable
private fun CategoryChip(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (isSelected) NavyDark else ChipBackground,
        modifier = Modifier.clickable { onClick() }) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (isSelected) OnPrimaryLight else NavyDark,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )
    }
}

@Composable
private fun ATHLGridCard(athl: ATHL, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column {
            Image(
                painter = painterResource(athl.imageRes),
                contentDescription = athl.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(10.dp)) {
                Surface(shape = RoundedCornerShape(4.dp), color = ChipBackground) {
                    Text(
                        text = athl.category.name.replace("_", " ").lowercase()
                            .replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldAccent,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = athl.title,
                    style = MaterialTheme.typography.bodySmall,
                    color = NavyDark,
                    fontWeight = FontWeight.SemiBold,
                    minLines = 2,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "£${String.format("%.2f", athl.price)}",
                    style = MaterialTheme.typography.titleSmall,
                    color = NavyDark,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
