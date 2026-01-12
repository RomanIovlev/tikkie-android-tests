package com.tikkie.data.model

data class PaymentRequest(
    val id: String,
    val emoji: String,
    val description: String,
    val amount: Double,
    val date: String,
    val status: PaymentStatus,
    val paidBy: String? = null,
    val executionDate: String? = null,
    val tikkieId: String? = null,
    val createdDate: String? = null
)

enum class PaymentStatus {
    PAID_EXPIRED,
    PENDING,
    PAID
}

