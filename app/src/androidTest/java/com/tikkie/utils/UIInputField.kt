package com.tikkie.utils

import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import io.qameta.allure.kotlin.Allure.step

class UIInputField(
    testId: String,
    testRule: ComposeTestRule
) : UIElement(testId, testRule) {

    fun type(text: String) {
        step("Type into input field: $testId") {
            element.performTextInput(text)
        }
    }

    fun clearType(text: String) {
        step("Clear and type into input field: $testId") {
            element.performTextClearance()
            element.performTextInput(text)
        }
    }
}
