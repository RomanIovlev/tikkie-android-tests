package com.tikkie.navigation

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object RequestStep1Amount : Screen("request_step1_amount")
    object RequestStep2Description : Screen("request_step2_description/{amount}") {
        fun createRoute(amount: String) = "request_step2_description/$amount"
    }
    object RequestStep3Share : Screen("request_step3_share/{amount}/{description}") {
        fun createRoute(amount: String, description: String) = 
            "request_step3_share/$amount/$description"
    }
    object RequestStep4Success : Screen("request_step4_success/{amount}/{description}") {
        fun createRoute(amount: String, description: String) = 
            "request_step4_success/$amount/$description"
    }
    object PaymentDetails : Screen("payment_details/{paymentId}") {
        fun createRoute(paymentId: String) = "payment_details/$paymentId"
    }
}

