package com.tikkie.utils

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeTestRule

open class UIElement(
    protected val testId: String,
    protected val testRule: ComposeTestRule
) {
    protected val waitTimeout: Long = 15000

    val element: SemanticsNodeInteraction
        get() = testRule.onNodeWithTag(testId).also { node ->
            testRule.waitForIdle()
            try {
                testRule.waitUntil(waitTimeout) {
                    try {
                        node.assertIsDisplayed()
                        true
                    } catch (e: AssertionError) {
                        false
                    }
                }
            } catch (e: Exception) {
                throw AssertionError(
                    "Element '$testId' was not displayed within ${waitTimeout}ms", e
                )
            }
        }

    val elementEnabled: SemanticsNodeInteraction
        get() = testRule.onNodeWithTag(testId).also { node ->
            testRule.waitForIdle()
            try {
                testRule.waitUntil(waitTimeout) {
                    try {
                        node.assertIsEnabled()
                        true
                    } catch (e: AssertionError) {
                        false
                    }
                }
            } catch (e: Exception) {
                throw AssertionError(
                    "Element '$testId' was not ready (displayed and enabled) within ${waitTimeout}ms", e
                )
            }
        }

    fun assertIsDisplayed() {
        element.assertIsDisplayed()
    }

    fun assertTextEquals(text: String) {
        element.assertTextEquals(text)
    }

    fun assertTextContains(text: String) {
        element.assertTextContains(text, substring = true)
    }
}
