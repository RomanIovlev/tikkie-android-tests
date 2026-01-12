package com.tikkie.pageobjects

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.tikkie.base.BaseTest
import io.qameta.allure.kotlin.Allure.step

class RequestStep2Page(test: BaseTest) : BasePage(test) {
    val descriptionInput = element("input_description")
    val whatsappButton = element("btn_whatsapp")
    val shareButton = element("btn_share")

    fun enterDescription(description: String): RequestStep2Page {
        step("Enter description: $description") {
            descriptionInput.performTextInput(description)
        }
        return this
    }

    fun verifyShareButtonDisplayed(): RequestStep2Page {
        step("Verify share button is displayed") {
            shareButton.assertIsDisplayed()
            shareButton.assertIsEnabled()
        }
        return this
    }

    fun clickWhatsAppButton(): RequestStep2Page {
        step("Click WhatsApp button") {
            whatsappButton.performClick()
        }
        return this
    }

    fun clickShareButton(): PaymentDetailsPage {
        step("Click share button") {
            verifyShareButtonReady()
            shareButton.performClick()
        }
        return paymentDetailsPage
    }

    fun completeStepAndShare(description: String): PaymentDetailsPage {
        step("Complete step 2 with description: $description") {
            enterDescription(description)
        }
        return clickShareButton()
    }
}
