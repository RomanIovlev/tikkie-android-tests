package com.tikkie.pageobjects

import com.tikkie.base.BaseTest
import io.qameta.allure.kotlin.Allure.step

class RequestStep1Page(test: BaseTest) : BasePage(test) {
    val amountInput = inputField("input_amount")
    val nextButton = button("btn_next_step1")

    fun enterAmountAndClickNext(amount: String): RequestStep2Page {
        step("Complete step 1 with amount: $amount") {
            amountInput.type(amount)
        }
        nextButton.click()
        return requestStep2Page
    }
}
