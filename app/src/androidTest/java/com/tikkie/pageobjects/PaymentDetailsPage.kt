package com.tikkie.pageobjects

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.performClick
import com.tikkie.base.BaseTest
import io.qameta.allure.kotlin.Allure.step

class PaymentDetailsPage(test: BaseTest) : BasePage(test) {
    val description = element("detail_description")
    val subtitle = element("detail_subtitle")
    val status = element("detail_status")
    val totalAmount = element("detail_total_amount")
    val backButton = element("btn_back_to_payments")

    fun verifyDescription(expectedDescription: String): PaymentDetailsPage {
        step("Verify description is '$expectedDescription'") {
            description
                .assertIsDisplayed()
                .assertTextEquals(expectedDescription)
        }
        return this
    }

    fun verifySubtitleContainsAmount(amount: String): PaymentDetailsPage {
        step("Verify subtitle contains amount '$amount'") {
            subtitle
                .assertIsDisplayed()
                .assertTextContains(amount)
        }
        return this
    }

    fun verifyStatusDisplayed(): PaymentDetailsPage {
        step("Verify status badge is displayed") {
            status.assertIsDisplayed()
        }
        return this
    }

    fun verifyTotalAmount(amount: String): PaymentDetailsPage {
        step("Verify total amount contains '$amount'") {
            totalAmount
                .assertIsDisplayed()
                .assertTextContains(amount)
        }
        return this
    }

    fun verifyBackButtonDisplayed(): PaymentDetailsPage {
        step("Verify back button is displayed") {
            backButton.assertIsDisplayed()
        }
        return this
    }

    fun clickBackToPayments(): MainPage {
        step("Click back to payments button") {
            backButton.performClick()
        }
        return mainPage
    }

    fun verifyAllDetails(description: String, amount: String): PaymentDetailsPage {
        step("Verify all payment details") {
            verifyDescription(description)
            verifySubtitleContainsAmount(amount)
            verifyStatusDisplayed()
            verifyTotalAmount(amount)
            verifyBackButtonDisplayed()
        }
        return this
    }
}
