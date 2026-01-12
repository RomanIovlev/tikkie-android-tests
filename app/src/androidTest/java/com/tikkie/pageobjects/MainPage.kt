package com.tikkie.pageobjects

import androidx.compose.ui.test.*
import com.tikkie.base.BaseTest
import io.qameta.allure.kotlin.Allure.step

class MainPage(test: BaseTest) : BasePage(test) {
    val paymentList = element("payments_list")
    val addPaymentButton = element("btn_add_payment")
    val paymentDescriptions = listOfElements("payment_description")
    val paymentAmounts = listOfElements("payment_amount")
    val paymentStatuses = listOfElements("payment_status")
    fun paymentCard(id: String) = element("payment_card_$id")

    fun verifyPaymentsListDisplayed(): MainPage {
        step("Verify payments list is displayed") {
            paymentList.assertIsDisplayed()
        }
        return this
    }

    fun clickCreatePaymentButton(): RequestStep1Page {
        step("Click FAB to create payment") {
            addPaymentButton.performClick()
        }
        return requestStep1Page
    }

    fun clickPaymentCard(paymentId: String): PaymentDetailsPage {
        step("Click on payment card: $paymentId") {
            paymentCard(paymentId).performClick()
        }
        return paymentDetailsPage
    }

    fun verifyPaymentInList(description: String): MainPage {
        step("Verify payment '$description' exists in list") {
            paymentDescriptions
                .onFirst()
                .assertIsDisplayed()
                .assertTextEquals(description)
        }
        return this
    }

    fun verifyPaymentAmount(amount: String): MainPage {
        step("Verify payment amount contains '$amount'") {
            paymentAmounts
                .onFirst()
                .assertIsDisplayed()
                .assertTextContains(amount)
        }
        return this
    }

    fun verifyPaymentStatusDisplayed(): MainPage {
        step("Verify payment status is displayed") {
            paymentStatuses
                .onFirst()
                .assertIsDisplayed()
        }
        return this
    }
}

