package com.aethermall.app.ui.composable.screen.athldetails

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aethermall.app.R
import com.aethermall.app.data.model.ATHL
import com.aethermall.app.ui.composable.shared.GRDSHContentWrapper
import com.aethermall.app.ui.composable.shared.GRDSHEmptyView
import com.aethermall.app.ui.state.ATHLDataUiState
import com.aethermall.app.ui.theme.ChipBackground
import com.aethermall.app.ui.theme.GoldAccent
import com.aethermall.app.ui.theme.NavyDark
import com.aethermall.app.ui.theme.OnPrimaryLight
import com.aethermall.app.ui.viewmodel.ATHLDetailsViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ATHLDetailsScreen(
    athlId: Int,
    modifier: Modifier = Modifier,
    viewModel: ATHLDetailsViewModel = koinViewModel(),
) {
    val athlState by viewModel.athlDetailsState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.observeATHLDetails(athlId)
    }

    ATHLDetailsScreenContent(
        athlState = athlState,
        modifier = modifier,
        onAddToCart = viewModel::addATHLToCart
    )
}

@Composable
private fun ATHLDetailsScreenContent(
    athlState: ATHLDataUiState<ATHL>,
    modifier: Modifier = Modifier,
    onAddToCart: () -> Unit,
) {
    Column(modifier = modifier) {
        GRDSHContentWrapper(
            dataState = athlState,
            dataPopulated = {
                val data = (athlState as ATHLDataUiState.Populated).data
                ATHLDetailsPopulated(athl = data, onAddToCart = onAddToCart)
            },
            dataEmpty = {
                GRDSHEmptyView(
                    primaryText = stringResource(R.string.athl_details_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}

@Composable
private fun ATHLDetailsPopulated(athl: ATHL, onAddToCart: () -> Unit) {
    val features = listOf(
        "High quality materials and craftsmanship",
        "Carefully sourced and quality tested",
        "Satisfaction guaranteed or money back",
        "Fast UK delivery within 2–4 working days",
        "Eco-friendly packaging used throughout",
    )

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Box(modifier = Modifier.fillMaxWidth().height(300.dp)) {
            Image(
                painter = painterResource(athl.imageRes),
                contentDescription = stringResource(R.string.athl_image_description),
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
            Box(modifier = Modifier.fillMaxSize().background(androidx.compose.ui.graphics.Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.3f)))))
        }

        Column(modifier = Modifier.padding(20.dp)) {
            Surface(shape = RoundedCornerShape(6.dp), color = ChipBackground) {
                Text(
                    text = athl.category.name.replace("_", " ").lowercase().replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.labelSmall,
                    color = GoldAccent,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = athl.title, style = MaterialTheme.typography.headlineSmall, color = NavyDark, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "£${String.format("%.2f", athl.price)}", style = MaterialTheme.typography.headlineMedium, color = GoldAccent, fontWeight = FontWeight.ExtraBold)

            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Description", style = MaterialTheme.typography.titleMedium, color = NavyDark, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = athl.description, style = MaterialTheme.typography.bodyMedium, color = NavyDark.copy(alpha = 0.75f), lineHeight = MaterialTheme.typography.bodyMedium.lineHeight)

            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Why Choose This?", style = MaterialTheme.typography.titleMedium, color = NavyDark, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(12.dp))
            features.forEach { feature ->
                Row(modifier = Modifier.padding(bottom = 10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(18.dp))
                    Text(text = feature, style = MaterialTheme.typography.bodyMedium, color = NavyDark.copy(alpha = 0.8f))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onAddToCart,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NavyDark, contentColor = OnPrimaryLight),
            ) {
                Text(text = stringResource(R.string.button_add_to_cart_label), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
