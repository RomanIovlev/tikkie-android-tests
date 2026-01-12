package com.tikkie.presentation.details

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.tikkie.data.model.PaymentRequest
import com.tikkie.data.repository.PaymentRepository

class PaymentDetailsViewModel(
    private val paymentId: String,
    private val repository: PaymentRepository
) : ViewModel() {
    
    var isExpanded by mutableStateOf(true)
        private set
    
    val paymentRequest: PaymentRequest? = repository.getPaymentRequestById(paymentId)
    
    fun toggleExpanded() {
        isExpanded = !isExpanded
    }
}

