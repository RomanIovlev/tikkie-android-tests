package com.tikkie.pageobjects

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.ComposeTestRule
import io.qameta.allure.kotlin.Allure.step

/**
 * Page Object for Request Step 2 - Description Screen
 * 
 * This class encapsulates all interactions with the description entry screen.
 */
class RequestStep2Page(pages: Pages, composeTestRule: ComposeTestRule) : BasePage(pages, composeTestRule) {
    
    // Test tags
    private val INPUT_DESCRIPTION = "input_description"
    private val BTN_WHATSAPP = "btn_whatsapp"
    private val BTN_SHARE = "btn_share"
    
    /**
     * Wait for description screen to load
     */
    override fun waitForScreenToLoad() {
        step("Wait for Description Screen to load") {
            waitForElement(INPUT_DESCRIPTION)
        }
    }
    
    /**
     * Enter description
     */
    fun enterDescription(description: String): RequestStep2Page {
        step("Enter description: $description") {
            waitForScreenToLoad()
            enterTextByTag(INPUT_DESCRIPTION, description)
        }
        return this
    }
    
    /**
     * Verify share button is displayed
     */
    fun verifyShareButtonDisplayed(): RequestStep2Page {
        step("Verify Share button is displayed") {
            getNodeByTag(BTN_SHARE).assertIsDisplayed()
        }
        return this
    }
    
    /**
     * Click WhatsApp button
     */
    fun clickWhatsAppButton(): RequestStep2Page {
        step("Click WhatsApp button") {
            clickByTag(BTN_WHATSAPP)
        }
        return this
    }
    
    /**
     * Click Share button (creates payment and goes to details)
     */
    fun clickShareButton(): PaymentDetailsPage {
        step("Click Share button") {
            verifyShareButtonDisplayed()
            clickByTag(BTN_SHARE)
        }
        return pages.paymentDetailsPage.apply { waitForScreenToLoad() }
    }
    
    /**
     * Complete step 2 - enter description and share
     */
    fun completeStepAndShare(description: String): PaymentDetailsPage {
        step("Complete Step 2 with description: $description") {
            enterDescription(description)
        }
        return clickShareButton()
    }
}

