package com.tikkie.presentation.request

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tikkie.ui.components.SimpleTopBar
import com.tikkie.ui.components.TikkieNextButton
import com.tikkie.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun RequestStep1AmountScreen(
    onNavigateBack: () -> Unit,
    onNavigateToStep2: (String) -> Unit
) {
    var amount by remember { mutableStateOf("") }
    var payerCanChoose by remember { mutableStateOf(false) }
    val focusRequester = remember { FocusRequester() }

    val amountValue = amount.toDoubleOrNull() ?: 0.0
    val isValidAmount = amountValue > 0 && amountValue <= 950

    Scaffold(
        topBar = {
            SimpleTopBar(
                onBackClick = onNavigateBack,
                showInfoButton = true
            )
        },
        containerColor = DarkBackground
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) {
                    focusRequester.requestFocus()
                }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "What's the amount?",
                    color = TextWhite,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                // Amount display - clickable to trigger focus
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        focusRequester.requestFocus()
                    }
                ) {
                    Text(
                        text = "€",
                        color = AccentTeal,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (amount.isEmpty()) "0.00" else amount,
                        color = TextWhite,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Hidden text field to capture keyboard input
                TextField(
                    value = amount,
                    onValueChange = { newValue ->
                        // Only allow numbers and one decimal point
                        if (newValue.isEmpty() || newValue.matches(Regex("^\\d{0,3}(\\.\\d{0,2})?$"))) {
                            amount = newValue
                        }
                    },
                    modifier = Modifier
                        .size(1.dp) // Changed from 0.dp to 1.dp
                        .alpha(0f)
                        .focusRequester(focusRequester)
                        .testTag("input_amount"),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )

                LaunchedEffect(Unit) {
                    delay(100) // Small delay to ensure layout is ready
                    focusRequester.requestFocus()
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "💡",
                        fontSize = 20.sp
                    )
                    Text(
                        text = "You can request back a maximum of €950.",
                        color = TextWhite.copy(alpha = 0.7f),
                        fontSize = 14.sp
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Payer may choose amount toggle
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Payer may choose amount",
                        color = TextWhite,
                        fontSize = 16.sp
                    )
                    Switch(
                        checked = payerCanChoose,
                        onCheckedChange = { payerCanChoose = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = TextWhite,
                            checkedTrackColor = AccentTeal,
                            uncheckedThumbColor = IconGray,
                            uncheckedTrackColor = BadgeBackground
                        )
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // Account selector at bottom (above keyboard area)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(28.dp),
                        color = CardBackground
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Account: Roman",
                                color = TextWhite,
                                fontSize = 16.sp
                            )
                            Text(
                                text = "▼",
                                color = IconGray,
                                fontSize = 12.sp
                            )
                        }
                    }

                    // Keyboard icon button
                    Surface(
                        modifier = Modifier.size(56.dp),
                        shape = RoundedCornerShape(28.dp),
                        color = CardBackground
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Icon(
                                imageVector = Icons.Default.QrCode,
                                contentDescription = "Keyboard",
                                tint = IconGray,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            // Next button
            TikkieNextButton(
                onClick = {
                    if (isValidAmount) {
                        onNavigateToStep2(String.format("%.2f", amountValue))
                    }
                },
                enabled = isValidAmount,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(24.dp)
                    .testTag("btn_next_step1")
            )
        }
    }
}
