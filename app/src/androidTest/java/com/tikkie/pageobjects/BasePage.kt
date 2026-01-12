package com.tikkie.pageobjects

import PageProvider
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.SemanticsNodeInteractionCollection
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import com.tikkie.base.BaseTest

abstract class BasePage(
    protected val test: BaseTest
): PageProvider by test {
    protected val testRule: ComposeTestRule
        get() = test.testRule

    protected val element: (String) -> SemanticsNodeInteraction = { testId ->
        testRule.onNodeWithTag(testId)
    }

    protected val listOfElements: (String) -> SemanticsNodeInteractionCollection = { testId ->
        testRule.onAllNodesWithTag(testId)
    }
}
