package com.tikkie.data.repository

import com.tikkie.data.model.PaymentRequest
import com.tikkie.data.model.PaymentStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.*

class PaymentRepositoryImpl : PaymentRepository {
    
    private val dateFormat = SimpleDateFormat("d MMM", Locale.ENGLISH)
    private val fullDateFormat = SimpleDateFormat("d MMMM yyyy", Locale.ENGLISH)
    private val executionDateFormat = SimpleDateFormat("d MMM yyyy, HH:mm", Locale.ENGLISH)
    
    private val _paymentRequests = MutableStateFlow(
        listOf(
            PaymentRequest(
                id = "1",
                emoji = "🍝",
                description = "Dinner",
                amount = 21.50,
                date = "15 Dec",
                status = PaymentStatus.PAID_EXPIRED,
                paidBy = "D DALCIN DA ANUNCIAÇÃO CJ",
                executionDate = "16 Dec 2025, 09:58",
                tikkieId = "1142411970",
                createdDate = "15 December 2025"
            ),
            PaymentRequest(
                id = "2",
                emoji = "🎁",
                description = "Help friends",
                amount = 350.00,
                date = "13 Nov",
                status = PaymentStatus.PAID_EXPIRED,
                paidBy = null,
                executionDate = null,
                tikkieId = null,
                createdDate = "13 November 2025"
            ),
            PaymentRequest(
                id = "3",
                emoji = "⭐",
                description = "Coffee",
                amount = 5.80,
                date = "10 Nov",
                status = PaymentStatus.PAID_EXPIRED,
                paidBy = null,
                executionDate = null,
                tikkieId = null,
                createdDate = "10 November 2025"
            )
        )
    )
    
    override fun getPaymentRequests(): Flow<List<PaymentRequest>> {
        return _paymentRequests.asStateFlow()
    }
    
    override fun getPaymentRequestById(id: String): PaymentRequest? {
        return _paymentRequests.value.find { it.id == id }
    }
    
    override fun createPaymentRequest(amount: Double, description: String, emoji: String): PaymentRequest {
        val currentDate = Date()
        val newRequest = PaymentRequest(
            id = UUID.randomUUID().toString(),
            emoji = emoji,
            description = description,
            amount = amount,
            date = dateFormat.format(currentDate),
            status = PaymentStatus.PENDING,
            paidBy = null,
            executionDate = null,
            tikkieId = null,
            createdDate = fullDateFormat.format(currentDate)
        )
        
        val updatedList = listOf(newRequest) + _paymentRequests.value
        _paymentRequests.value = updatedList
        
        return newRequest
    }
}

