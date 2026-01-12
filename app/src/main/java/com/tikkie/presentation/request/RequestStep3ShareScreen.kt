package com.tikkie.presentation.request

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tikkie.ui.components.SimpleTopBar
import com.tikkie.ui.theme.*
import org.koin.androidx.compose.koinViewModel

@Composable
fun RequestStep3ShareScreen(
    amount: String,
    description: String,
    onNavigateBack: () -> Unit,
    onPaymentRequestCreated: () -> Unit,
    viewModel: RequestViewModel = koinViewModel()
) {
    val context = LocalContext.current
    val shareText = viewModel.generateShareText(amount, description)
    
    // Automatically trigger share sheet when screen opens and create payment
    LaunchedEffect(Unit) {
        // Create payment request first
        viewModel.createPaymentRequest(
            amount = amount.toDouble(),
            description = description,
            emoji = "💰"
        )
        
        // Open Android native share sheet
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, shareText)
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, "Sharing text")
        context.startActivity(shareIntent)
        
        // Navigate to success screen after sharing is initiated
        onPaymentRequestCreated()
    }
    
    // Show the screen briefly before share sheet appears
    Scaffold(
        topBar = {
            SimpleTopBar(
                onBackClick = onNavigateBack
            )
        },
        containerColor = DarkBackground
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "What is it for?",
                color = TextWhite.copy(alpha = 0.5f),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            
            Text(
                text = description,
                color = AccentTeal,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

