package com.tikkie.testdata

/**
 * Test Data Builder for Payment Request data
 * 
 * Provides fluent API for creating test data with sensible defaults
 */
data class PaymentTestData(
    val amount: String,
    val description: String
) {
    companion object {
        /**
         * Create test data builder
         */
        fun builder() = Builder()
    }
    
    class Builder {
        private var amount: String = "100.00"
        private var description: String = "Test Payment"
        
        fun withAmount(amount: String) = apply { this.amount = amount }
        
        fun withAmount(amount: Double) = apply { 
            this.amount = String.format("%.2f", amount) 
        }
        
        fun withDescription(description: String) = apply { 
            this.description = description 
        }
        
        fun build() = PaymentTestData(amount, description)
    }
}

/**
 * Predefined test data scenarios
 */
object TestDataScenarios {
    
    /**
     * Small amount payment for coffee/drinks
     */
    fun smallPayment() = PaymentTestData.builder()
        .withAmount("5.50")
        .withDescription("Coffee")
        .build()
    
    /**
     * Medium amount payment for dinner
     */
    fun mediumPayment() = PaymentTestData.builder()
        .withAmount("50.00")
        .withDescription("Dinner")
        .build()
    
    /**
     * Large amount payment
     */
    fun largePayment() = PaymentTestData.builder()
        .withAmount("500.00")
        .withDescription("Event tickets")
        .build()
    
    /**
     * Maximum allowed payment
     */
    fun maximumPayment() = PaymentTestData.builder()
        .withAmount("950.00")
        .withDescription("Maximum allowed")
        .build()
    
    /**
     * Custom payment for testing
     */
    fun customPayment(amount: String, description: String) = PaymentTestData.builder()
        .withAmount(amount)
        .withDescription(description)
        .build()
}

