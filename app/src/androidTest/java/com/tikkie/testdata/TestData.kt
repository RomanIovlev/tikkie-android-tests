package com.tikkie.testdata

data class PaymentTestData(
    val amount: String = "100.00",
    val description: String = "Test Payment"
)

fun existingDinnerPayment() = PaymentTestData(
    amount = "21.50",
    description = "Dinner"
)

fun qePayment() = PaymentTestData(
    amount = "234.00",
    description = "QE"
)

fun smallPayment() = PaymentTestData(
    amount = "5.50",
    description = "Coffee"
)

fun mediumPayment() = PaymentTestData(
    amount = "50.00",
    description = "Dinner"
)

fun largePayment() = PaymentTestData(
    amount = "500.00",
    description = "Event tickets"
)
