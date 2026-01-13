package com.tikkie.pageobjects

import androidx.compose.ui.test.*
import com.tikkie.base.BaseTest

class MainPage(test: BaseTest) : BasePage(test) {
    val addPaymentButton = button("btn_add_payment")
    val firstPaymentCard = button("payment_card_1")
    val paymentList = listOfElements("payments_list")
    val paymentDescriptions = listOfElements("payment_description")
    val paymentAmounts = listOfElements("payment_amount")
    val paymentStatuses = listOfElements("payment_status")

    fun verifyPayment(description: String, amount: String) {
        paymentDescriptions.first.assertTextEquals(description)
        paymentAmounts.first.assertTextContains(amount)
        paymentStatuses.first.assertIsDisplayed()
    }
}

