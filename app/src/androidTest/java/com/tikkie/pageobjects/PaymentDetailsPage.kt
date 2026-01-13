package com.tikkie.pageobjects

import androidx.compose.ui.test.*
import com.tikkie.base.BaseTest
import io.qameta.allure.kotlin.Allure.step

class PaymentDetailsPage(test: BaseTest) : BasePage(test) {
    val description = text("detail_description")
    val subtitle = text("detail_subtitle")
    val status = text("detail_status")
    val totalAmount = text("detail_total_amount")
    val backButton = button("btn_back_to_payments")

    fun verifyAllDetails(expectedDescription: String, amount: String): PaymentDetailsPage {
        step("Verify all payment details") {
            description.element.assertTextEquals(expectedDescription)
            subtitle.element.assertTextContains(amount)
            status.element.assertIsDisplayed()
            totalAmount.element.assertTextContains(amount)
        }
        return this
    }
}
