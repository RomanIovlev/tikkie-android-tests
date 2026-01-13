package com.tikkie.pageobjects

import PageProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.ComposeTestRule
import com.tikkie.base.BaseTest
import com.tikkie.utils.*

abstract class BasePage(
    protected val test: BaseTest
): PageProvider by test {
    protected val testRule: ComposeTestRule
        get() = test.testRule

    protected val button: (String) -> UIButton = { testId ->
        UIButton(testId, testRule)
    }

    protected val inputField: (String) -> UIInputField = { testId ->
        UIInputField(testId, testRule)
    }

    protected val text: (String) -> UIElement = { testId ->
        UIElement(testId, testRule)
    }

    protected val listOfElements: (String) -> UIList = { testId ->
        UIList(testId, testRule)
    }
}
