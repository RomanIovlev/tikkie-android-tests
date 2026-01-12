package com.tikkie.pageobjects

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.junit4.ComposeTestRule
import io.qameta.allure.kotlin.Allure.step

/**
 * Page Object for Request Step 1 - Amount Screen
 * 
 * This class encapsulates all interactions with the amount entry screen.
 */
class RequestStep1Page(pages: Pages, composeTestRule: ComposeTestRule) : BasePage(pages, composeTestRule) {
    
    // Test tags
    private val INPUT_AMOUNT = "input_amount"
    private val BTN_NEXT = "btn_next_step1"
    
    /**
     * Wait for amount screen to load
     */
    override fun waitForScreenToLoad() {
        step("Wait for Amount Screen to load") {
            waitForElement(INPUT_AMOUNT)
        }
    }
    
    /**
     * Enter amount
     */
    fun enterAmount(amount: String): RequestStep1Page {
        step("Enter amount: $amount") {
            waitForScreenToLoad()
            enterTextByTag(INPUT_AMOUNT, amount)
        }
        return this
    }
    
    /**
     * Verify next button is displayed and enabled
     */
    fun verifyNextButtonEnabled(): RequestStep1Page {
        step("Verify Next button is enabled") {
            getNodeByTag(BTN_NEXT)
                .assertIsDisplayed()
                .assertIsEnabled()
        }
        return this
    }
    
    /**
     * Click next button
     */
    fun clickNext(): RequestStep2Page {
        step("Click Next button") {
            verifyNextButtonEnabled()
            clickByTag(BTN_NEXT)
        }
        return pages.requestStep2Page.apply { waitForScreenToLoad() }
    }
    
    /**
     * Complete step 1 - enter amount and proceed
     */
    fun completeStep(amount: String): RequestStep2Page {
        step("Complete Step 1 with amount: $amount") {
            enterAmount(amount)
        }
        return clickNext()
    }
}

