package com.tikkie.utils

import androidx.compose.ui.semantics.SemanticsProperties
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

    fun assertFirstTextEquals(expectedText: String, timeout: Long = waitTimeout) {
        testRule.waitForIdle()
        var lastCount = 0
        var lastText = ""
        testRule.waitUntil(timeout) {
            try {
                testRule.waitForIdle()  // Give UI time to update
                val nodes = testRule.onAllNodesWithTag(testId).fetchSemanticsNodes()
                lastCount = nodes.size
                
                if (nodes.isEmpty()) {
                    println("DEBUG: No nodes found with tag: $testId")
                    false
                } else {
                    val firstNode = testRule.onAllNodesWithTag(testId).onFirst()
                    // Get actual text for debugging
                    lastText = try {
                        val semanticsNode = firstNode.fetchSemanticsNode()
                        semanticsNode.config[SemanticsProperties.Text]
                            .joinToString("") { it.text }
                    } catch (e: Exception) {
                        "unable to fetch"
                    }
                    println("DEBUG: Found $lastCount nodes. First text: '$lastText', Expected: '$expectedText'")
                    firstNode.assertTextEquals(expectedText)
                    true
                }
            } catch (e: AssertionError) {
                false
            }
        }
        // If we got here, timeout occurred
        throw AssertionError(
            "Timeout waiting for first element text to equal '$expectedText'. " +
            "Found $lastCount elements. Last first text was: '$lastText'"
        )
    }

    fun assertFirstTextContains(expectedText: String, substring: Boolean = true, timeout: Long = waitTimeout) {
        testRule.waitForIdle()
        testRule.waitUntil(timeout) {
            try {
                testRule.onAllNodesWithTag(testId)
                    .onFirst()
                    .assertTextContains(expectedText, substring = substring)
                true
            } catch (e: AssertionError) {
                false
            }
        }
    }

    fun assertFirstIsDisplayed(timeout: Long = waitTimeout) {
        testRule.waitForIdle()
        testRule.waitUntil(timeout) {
            try {
                testRule.onAllNodesWithTag(testId)
                    .onFirst()
                    .assertIsDisplayed()
                true
            } catch (e: AssertionError) {
                false
            }
        }
    }
}
