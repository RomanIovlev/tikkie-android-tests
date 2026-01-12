package com.tikkie.pageobjects

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeTestRule
import io.qameta.allure.kotlin.Allure.step

/**
 * Page Object for Main Screen
 *
 * This class encapsulates all interactions with the main payments list screen.
 */
class MainPage(pages: Pages, composeTestRule: ComposeTestRule) : BasePage(pages, composeTestRule) {

    // Test tags
    private val PAYMENTS_LIST = "payments_list"
    private val FAB_CREATE_REQUEST = "fab_create_request"
    private fun paymentCardTag(id: String) = "payment_card_$id"

    protected val mainPage: MainPage by lazy {
        MainPage(pages, composeTestRule)
    }

    /**
     * Wait for main screen to load
     */
    override fun waitForScreenToLoad() {
        step("Wait for Main Screen to load") {
            waitForElement(PAYMENTS_LIST)
        }
    }

    /**
     * Verify payments list is displayed
     */
    fun verifyPaymentsListDisplayed(): MainPage {
        step("Verify payments list is displayed") {
            getNodeByTag(PAYMENTS_LIST).assertIsDisplayed()
        }
        return this
    }

    /**
     * Click on floating action button to create new payment
     */
    fun clickCreatePaymentButton(): RequestStep1Page {
        step("Click FAB to create payment") {
            clickByTag(FAB_CREATE_REQUEST)
        }
        return pages.requestStep1Page.apply { waitForScreenToLoad() }
    }

    /**
     * Click on specific payment card by ID
     */
    fun clickPaymentCard(paymentId: String): PaymentDetailsPage {
        step("Click on payment card: $paymentId") {
            clickByTag(paymentCardTag(paymentId))
        }
        return pages.paymentDetailsPage.apply { waitForScreenToLoad() }
    }

    /**
     * Verify payment exists in list by description
     */
    fun verifyPaymentInList(description: String): MainPage {
        step("Verify payment '$description' exists in list") {
            composeTestRule
                .onAllNodesWithTag("payment_description")
                .onFirst()
                .assertIsDisplayed()
                .assertTextEquals(description)
        }
        return this
    }

    /**
     * Verify payment amount in list (first item)
     */
    fun verifyPaymentAmount(amount: String): MainPage {
        step("Verify payment amount contains '$amount'") {
            composeTestRule
                .onAllNodesWithTag("payment_amount")
                .onFirst()
                .assertIsDisplayed()
                .assertTextContains(amount)
        }
        return this
    }

    /**
     * Verify payment status is displayed (first item)
     */
    fun verifyPaymentStatusDisplayed(): MainPage {
        step("Verify payment status is displayed") {
            composeTestRule
                .onAllNodesWithTag("payment_status")
                .onFirst()
                .assertIsDisplayed()
        }
        return this
    }
}

