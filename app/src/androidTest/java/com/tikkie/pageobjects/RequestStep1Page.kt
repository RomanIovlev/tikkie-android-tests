package com.tikkie.pageobjects

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.tikkie.base.BaseTest
import io.qameta.allure.kotlin.Allure.step

class RequestStep1Page(test: BaseTest) : BasePage(test) {
    val amountInput = element("input_amount")
    val nextButton = element("btn_next_step1")

    fun enterAmount(amount: String): RequestStep1Page {
        step("Enter amount: $amount") {
            amountInput.performTextInput(amount)
            // Wait a bit for UI to update
            Thread.sleep(300)
        }
        return this
    }

    fun verifyNextButtonEnabled(): RequestStep1Page {
        step("Verify next button is enabled") {
            testRule.waitUntil(5000) {
                try {
                    nextButton.assertIsDisplayed()
                    nextButton.assertIsEnabled()
                    true
                } catch (e: AssertionError) {
                    false
                }
            }
        }
        return this
    }

    fun clickNext(): RequestStep2Page {
        step("Click next button") {
            verifyNextButtonEnabled()
            nextButton.performClick()
        }
        return requestStep2Page
    }

    fun completeStep(amount: String): RequestStep2Page {
        step("Complete step 1 with amount: $amount") {
            enterAmount(amount)
        }
        return clickNext()
    }
}
