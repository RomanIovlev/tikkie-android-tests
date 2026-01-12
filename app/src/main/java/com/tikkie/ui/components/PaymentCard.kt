package com.tikkie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tikkie.data.model.PaymentRequest
import com.tikkie.ui.theme.AmountGold
import com.tikkie.ui.theme.CardBackground
import com.tikkie.ui.theme.TextWhite

@Composable
fun PaymentCard(
    paymentRequest: PaymentRequest,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(CardBackground)
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Emoji avatar
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(CardBackground),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = paymentRequest.emoji,
                fontSize = 32.sp
            )
        }
        
        // Content
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = paymentRequest.description,
                    color = TextWhite,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.testTag("payment_description")
                )
                Text(
                    text = paymentRequest.date,
                    color = TextWhite.copy(alpha = 0.7f),
                    fontSize = 14.sp,
                    modifier = Modifier.testTag("payment_date")
                )
            }
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusBadge(
                    text = when (paymentRequest.status) {
                        com.tikkie.data.model.PaymentStatus.PAID_EXPIRED -> "Paid 1x - expired"
                        com.tikkie.data.model.PaymentStatus.PENDING -> "Pending"
                        com.tikkie.data.model.PaymentStatus.PAID -> "Paid"
                    },
                    modifier = Modifier.testTag("payment_status")
                )
                
                Text(
                    text = "€ ${String.format("%.2f", paymentRequest.amount)}",
                    color = AmountGold,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.testTag("payment_amount")
                )
            }
        }
    }
}

