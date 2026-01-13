package com.tikkie.utils

import androidx.compose.ui.test.SemanticsNodeInteractionCollection
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeTestRule

class UIList(
    testId: String,
    testRule: ComposeTestRule
) : UIElement(testId, testRule) {

    val list: SemanticsNodeInteractionCollection
        get() {
            val nodes = testRule.onAllNodesWithTag(testId)
            testRule.waitForIdle()
            testRule.waitUntil(waitTimeout) {
                nodes.fetchSemanticsNodes().isNotEmpty()
            }
            return nodes
        }

    val first: SemanticsNodeInteraction
        get() {
            testRule.waitForIdle()
            testRule.waitUntil(waitTimeout) {
                testRule.onAllNodesWithTag(testId)
                    .fetchSemanticsNodes().isNotEmpty()
            }
            return testRule.onAllNodesWithTag(testId).onFirst()
        }
}
