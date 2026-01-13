package com.tikkie.pageobjects

import com.tikkie.base.BaseTest
import io.qameta.allure.kotlin.Allure.step

class RequestStep2Page(test: BaseTest) : BasePage(test) {
    val descriptionInput = inputField("input_description")
    val shareButton = button("btn_share")

    fun enterDescriptionAndShare(description: String): PaymentDetailsPage {
        step("Complete step 2 with description: $description") {
            descriptionInput.type(description)
        }
        shareButton.click()
        return paymentDetailsPage
    }
}
