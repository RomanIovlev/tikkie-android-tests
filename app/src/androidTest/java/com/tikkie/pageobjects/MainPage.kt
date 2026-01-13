package com.tikkie.pageobjects

import com.tikkie.base.BaseTest

class MainPage(test: BaseTest) : BasePage(test) {
    val addPaymentButton = button("btn_add_payment")
    val firstPaymentCard = button("payment_card_1")
    val paymentList = listOfElements("payments_list")
    val paymentDescriptions = listOfElements("payment_description")
    val paymentAmounts = listOfElements("payment_amount")
    val paymentStatuses = listOfElements("payment_status")

    fun verifyPayment(description: String, amount: String) {
        paymentDescriptions.assertFirstTextEquals(description)
        paymentAmounts.assertFirstTextContains(amount)
        paymentStatuses.assertFirstIsDisplayed()
    }
}

