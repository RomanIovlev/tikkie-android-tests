package com.tikkie.data.repository

import com.tikkie.data.model.PaymentRequest
import kotlinx.coroutines.flow.Flow

interface PaymentRepository {
    fun getPaymentRequests(): Flow<List<PaymentRequest>>
    fun getPaymentRequestById(id: String): PaymentRequest?
    fun createPaymentRequest(amount: Double, description: String, emoji: String): PaymentRequest
}

