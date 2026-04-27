package com.aethermall.app.ui.composable.screen.checkout

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aethermall.app.R
import com.aethermall.app.data.entity.ATHLOrderEntity
import com.aethermall.app.ui.theme.GoldAccent
import com.aethermall.app.ui.theme.NavyDark
import com.aethermall.app.ui.theme.OnPrimaryLight

@Composable
fun CheckoutDialog(
    order: ATHLOrderEntity,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = {},
        title = {
            Text(
                text = stringResource(R.string.checkout_dialog_title),
                style = MaterialTheme.typography.titleLarge,
                color = NavyDark,
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Column {
                Text(
                    text = stringResource(R.string.checkout_dialog_order_number, order.orderNumber),
                    style = MaterialTheme.typography.bodyMedium,
                    color = GoldAccent,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Customer: ${order.customerFirstName} ${order.customerLastName}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = NavyDark,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Total: £${String.format("%.2f", order.price)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = NavyDark,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.checkout_dialog_processing_message),
                    style = MaterialTheme.typography.bodySmall,
                    color = NavyDark.copy(alpha = 0.65f),
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp).height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NavyDark, contentColor = OnPrimaryLight),
            ) {
                Text(text = "View My Orders", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            }
        },
        shape = RoundedCornerShape(20.dp),
        containerColor = MaterialTheme.colorScheme.surface,
    )
}
