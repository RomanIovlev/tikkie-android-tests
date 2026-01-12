package com.tikkie.presentation.request

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tikkie.ui.components.SimpleTopBar
import com.tikkie.ui.theme.*
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel

@Composable
fun RequestStep2DescriptionScreen(
    amount: String,
    onNavigateBack: () -> Unit,
    onNavigateToStep3: (String) -> Unit,
    onNavigateToPaymentDetails: (String) -> Unit
) {
    var description by remember { mutableStateOf("") }
    val maxLength = 29
    val focusRequester = remember { FocusRequester() }
    val viewModel: RequestViewModel = koinViewModel()
    val context = LocalContext.current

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
                    .padding(24.dp)
            ) {
                Text(
                    text = "What is it for?",
                    color = TextWhite,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Description display
                Text(
                    text = description.ifEmpty { "" },
                    color = AccentTeal,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        focusRequester.requestFocus()
                    }
                )

                // Hidden text field to capture keyboard input
                TextField(
                    value = description,
                    onValueChange = {
                        if (it.length <= maxLength) {
                            description = it
                        }
                    },
                    modifier = Modifier
                        .size(1.dp)
                        .alpha(0f)
                        .focusRequester(focusRequester)
                        .testTag("input_description"),
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Sentences
                    )
                )

                LaunchedEffect(Unit) {
                    delay(100)
                    focusRequester.requestFocus()
                }

                Spacer(modifier = Modifier.weight(1f))

                // Character count in bottom-right
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Text(
                        text = "${description.length}",
                        color = TextWhite.copy(alpha = 0.7f),
                        fontSize = 24.sp,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                }

                // Bottom action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            if (description.isNotEmpty()) {
                                onNavigateToStep3(description)
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .testTag("btn_whatsapp"),
                        enabled = description.isNotEmpty(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AccentTeal,
                            contentColor = TextWhite,
                            disabledContainerColor = AccentTeal.copy(alpha = 0.3f)
                        ),
                        shape = RoundedCornerShape(28.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "📱",
                                fontSize = 20.sp
                            )
                            Text(
                                text = "WhatsApp",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier.size(56.dp),
                        shape = RoundedCornerShape(28.dp),
                        color = AccentTeal
                    ) {
                        IconButton(onClick = { }) {
                            Icon(
                                imageVector = Icons.Default.QrCode,
                                contentDescription = "QR Code",
                                tint = TextWhite
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .size(56.dp)
                            .testTag("btn_share"),
                        shape = RoundedCornerShape(28.dp),
                        color = AccentTeal
                    ) {
                        IconButton(
                            onClick = {
                                if (description.isNotEmpty()) {
                                    // Create payment request
                                    val newPayment = viewModel.createPaymentRequest(
                                        amount = amount.toDouble(),
                                        description = description,
                                        emoji = "💰"
                                    )
                                    
                                    // Copy share link to clipboard
                                    val shareText = viewModel.generateShareText(amount, description)
                                    viewModel.copyToClipboard(context, shareText)
                                    
                                    // Navigate to payment details screen
                                    onNavigateToPaymentDetails(newPayment.id)
                                }
                            },
                            enabled = description.isNotEmpty()
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "Share",
                                tint = TextWhite
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Suggestion chips
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SuggestionChip(
                        onClick = { description = "Dinner" },
                        label = {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("🍴")
                                Text("Dinner")
                            }
                        },
                        colors = SuggestionChipDefaults.suggestionChipColors(
                            containerColor = CardBackground,
                            labelColor = TextWhite
                        ),
                        border = BorderStroke(1.dp, IconGray)
                    )

                    SuggestionChip(
                        onClick = { description = "Dunner" },
                        label = {
                            Text("Dunner")
                        },
                        colors = SuggestionChipDefaults.suggestionChipColors(
                            containerColor = CardBackground,
                            labelColor = TextWhite
                        ),
                        border = BorderStroke(1.dp, IconGray)
                    )

                    SuggestionChip(
                        onClick = { description = "🍽️" },
                        label = {
                            Text("🍽️")
                        },
                        colors = SuggestionChipDefaults.suggestionChipColors(
                            containerColor = CardBackground,
                            labelColor = TextWhite
                        ),
                        border = BorderStroke(1.dp, IconGray)
                    )
                }
            }
        }
    }
}
