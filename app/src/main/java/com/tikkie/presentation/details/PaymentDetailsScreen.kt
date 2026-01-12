package com.tikkie.presentation.details

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tikkie.ui.components.SimpleTopBar
import com.tikkie.ui.components.StatusBadge
import com.tikkie.ui.theme.*
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun PaymentDetailsScreen(
    paymentId: String,
    onNavigateBack: () -> Unit,
    viewModel: PaymentDetailsViewModel = koinViewModel { parametersOf(paymentId) }
) {
    val payment = viewModel.paymentRequest
    
    if (payment == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Payment not found",
                color = TextWhite
            )
        }
        return
    }
    
    Scaffold(
        topBar = {
            SimpleTopBar(
                onBackClick = onNavigateBack
            )
        },
        containerColor = DarkBackground
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Spacer(modifier = Modifier.height(8.dp))
                
                // Decorative emojis (scattered positioning matching screenshot)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                ) {
                    // Top left
                    Text(
                        text = payment.emoji,
                        fontSize = 40.sp,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .offset(x = (-10).dp, y = 0.dp)
                    )
                    // Top right
                    Text(
                        text = payment.emoji,
                        fontSize = 40.sp,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = 10.dp, y = 10.dp)
                    )
                    // Middle left
                    Text(
                        text = payment.emoji,
                        fontSize = 40.sp,
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .offset(x = 20.dp, y = (-20).dp)
                    )
                    // Middle right
                    Text(
                        text = payment.emoji,
                        fontSize = 40.sp,
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .offset(x = (-20).dp, y = 20.dp)
                    )
                    // Bottom left
                    Text(
                        text = payment.emoji,
                        fontSize = 40.sp,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .offset(x = 40.dp, y = 0.dp)
                    )
                    // Bottom right
                    Text(
                        text = payment.emoji,
                        fontSize = 40.sp,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .offset(x = (-40).dp, y = (-10).dp)
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Title
                Text(
                    text = payment.description,
                    color = TextWhite,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.testTag("detail_description")
                )
                
                // Subtitle
                Text(
                    text = "Tikkie of € ${String.format("%.2f", payment.amount)} p.p.",
                    color = TextWhite.copy(alpha = 0.7f),
                    fontSize = 16.sp,
                    modifier = Modifier.testTag("detail_subtitle")
                )
                
                // Status badge
                StatusBadge(
                    text = when (payment.status) {
                        com.tikkie.data.model.PaymentStatus.PAID_EXPIRED -> "Paid 1x - expired"
                        com.tikkie.data.model.PaymentStatus.PENDING -> "Pending"
                        com.tikkie.data.model.PaymentStatus.PAID -> "Paid"
                    },
                    modifier = Modifier.testTag("detail_status")
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Total amount
                Text(
                    text = "Total settled up € ${String.format("%.2f", payment.amount)}",
                    color = TextWhite,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.testTag("detail_total_amount")
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Expandable details card
                if (payment.paidBy != null) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = androidx.compose.ui.graphics.Color(0xFF5B68A5)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.toggleExpanded() }
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = payment.paidBy.uppercase(),
                                    color = TextWhite,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                
                                Text(
                                    text = "€ ${String.format("%.2f", payment.amount)}",
                                    color = TextWhite,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                
                                Icon(
                                    imageVector = if (viewModel.isExpanded) {
                                        Icons.Default.KeyboardArrowUp
                                    } else {
                                        Icons.Default.KeyboardArrowDown
                                    },
                                    contentDescription = if (viewModel.isExpanded) "Collapse" else "Expand",
                                    tint = IconGray,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            
                            AnimatedVisibility(visible = viewModel.isExpanded) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 8.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    if (payment.tikkieId != null) {
                                        Text(
                                            text = "Tikkie ID: ${payment.tikkieId}",
                                            color = TextWhite.copy(alpha = 0.8f),
                                            fontSize = 14.sp
                                        )
                                    }
                                    
                                    if (payment.executionDate != null) {
                                        Text(
                                            text = "Execution date: ${payment.executionDate}",
                                            color = TextWhite.copy(alpha = 0.8f),
                                            fontSize = 14.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Additional info
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "You were paid on account: Roman",
                        color = TextWhite.copy(alpha = 0.7f),
                        fontSize = 14.sp
                    )
                    
                    if (payment.createdDate != null) {
                        Text(
                            text = "Created on: ${payment.createdDate}",
                            color = TextWhite.copy(alpha = 0.7f),
                            fontSize = 14.sp
                        )
                    }
                }
                
                Spacer(modifier = Modifier.weight(1f))
                
                // Back to Payments button
                Button(
                    onClick = onNavigateBack,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .testTag("btn_back_to_payments"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AccentTeal,
                        contentColor = TextWhite
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Back to Payments",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Delete button
                TextButton(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete",
                        tint = IconGray
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Delete",
                        color = IconGray,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}

