package com.tikkie.presentation.request

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.lifecycle.ViewModel
import com.tikkie.data.model.PaymentRequest
import com.tikkie.data.repository.PaymentRepository

class RequestViewModel(
    private val repository: PaymentRepository
) : ViewModel() {
    
    fun createPaymentRequest(amount: Double, description: String, emoji: String = "💰"): PaymentRequest {
        return repository.createPaymentRequest(amount, description, emoji)
    }
    
    fun generateShareText(amount: String, description: String): String {
        return "Please could you pay me € $amount for '$description' at https://tikkie.me/pay/xyz123"
    }
    
    fun copyToClipboard(context: Context, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("Tikkie Payment Link", text)
        clipboard.setPrimaryClip(clip)
    }
}

