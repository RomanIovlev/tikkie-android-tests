package com.tikkie.utils

import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.performClick
import io.qameta.allure.kotlin.Allure.step

class UIButton(
    testId: String,
    testRule: ComposeTestRule
) : UIElement(testId, testRule) {
    fun click() {
        step("Click button: $testId") {
            elementEnabled.performClick()
        }
    }
}
