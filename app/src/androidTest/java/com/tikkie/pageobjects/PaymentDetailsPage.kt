package com.tikkie.pageobjects

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.ComposeTestRule
import io.qameta.allure.kotlin.Allure.step

/**
 * Page Object for Payment Details Screen
 * 
 * This class encapsulates all interactions with the payment details screen.
 */
class PaymentDetailsPage(pages: Pages, composeTestRule: ComposeTestRule) : BasePage(pages, composeTestRule) {
    
    // Test tags
    private val DETAIL_DESCRIPTION = "detail_description"
    private val DETAIL_SUBTITLE = "detail_subtitle"
    private val DETAIL_STATUS = "detail_status"
    private val DETAIL_TOTAL_AMOUNT = "detail_total_amount"
    private val BTN_BACK_TO_PAYMENTS = "btn_back_to_payments"
    
    /**
     * Wait for payment details screen to load
     */
    override fun waitForScreenToLoad() {
        step("Wait for Payment Details Screen to load") {
            waitForElement(DETAIL_DESCRIPTION)
        }
    }
    
    /**
     * Verify payment description
     */
    fun verifyDescription(expectedDescription: String): PaymentDetailsPage {
        step("Verify description is '$expectedDescription'") {
            getNodeByTag(DETAIL_DESCRIPTION)
                .assertIsDisplayed()
                .assertTextEquals(expectedDescription)
        }
        return this
    }
    
    /**
     * Verify payment subtitle contains amount
     */
    fun verifySubtitleContainsAmount(amount: String): PaymentDetailsPage {
        step("Verify subtitle contains amount '$amount'") {
            getNodeByTag(DETAIL_SUBTITLE)
                .assertIsDisplayed()
                .assertTextContains(amount)
        }
        return this
    }
    
    /**
     * Verify status badge is displayed
     */
    fun verifyStatusDisplayed(): PaymentDetailsPage {
        step("Verify status badge is displayed") {
            getNodeByTag(DETAIL_STATUS).assertIsDisplayed()
        }
        return this
    }
    
    /**
     * Verify total amount
     */
    fun verifyTotalAmount(amount: String): PaymentDetailsPage {
        step("Verify total amount contains '$amount'") {
            getNodeByTag(DETAIL_TOTAL_AMOUNT)
                .assertIsDisplayed()
                .assertTextContains(amount)
        }
        return this
    }
    
    /**
     * Verify back button is displayed
     */
    fun verifyBackButtonDisplayed(): PaymentDetailsPage {
        step("Verify 'Back to Payments' button is displayed") {
            getNodeByTag(BTN_BACK_TO_PAYMENTS).assertIsDisplayed()
        }
        return this
    }
    
    /**
     * Click back to payments button
     */
    fun clickBackToPayments(): MainPage {
        step("Click 'Back to Payments' button") {
            clickByTag(BTN_BACK_TO_PAYMENTS)
        }
        return pages.mainPage.apply { waitForScreenToLoad() }
    }
    
    /**
     * Verify all payment details
     */
    fun verifyAllDetails(description: String, amount: String): PaymentDetailsPage {
        step("Verify all payment details") {
            waitForScreenToLoad()
            verifyDescription(description)
            verifySubtitleContainsAmount(amount)
            verifyStatusDisplayed()
            verifyTotalAmount(amount)
            verifyBackButtonDisplayed()
        }
        return this
    }
}

