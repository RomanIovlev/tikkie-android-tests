package com.tikkie.utils

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeTestRule
import io.qameta.allure.kotlin.Allure.step

/**
 * Extension functions for common test operations
 * 
 * These extensions make tests more readable and maintainable
 */

/**
 * Extension to get all nodes with a specific test tag
 */
fun ComposeTestRule.onAllNodesWithTag(tag: String): SemanticsNodeInteractionCollection {
    return this.onAllNodesWithTag(tag, useUnmergedTree = false)
}

/**
 * Extension to wait for element with better error message
 */
fun ComposeTestRule.waitForElement(
    tag: String,
    timeoutMillis: Long = 5000,
    errorMessage: String = "Element with tag '$tag' not found within ${timeoutMillis}ms"
) {
    try {
        this.waitUntil(timeoutMillis) {
            this.onAllNodesWithTag(tag)
                .fetchSemanticsNodes().isNotEmpty()
        }
    } catch (e: Exception) {
        throw AssertionError(errorMessage, e)
    }
}

/**
 * Extension to perform click with retry logic
 */
fun SemanticsNodeInteraction.performClickWithRetry(
    maxAttempts: Int = 3,
    delayMs: Long = 500
): SemanticsNodeInteraction {
    step("Click with retry (max $maxAttempts attempts)") {
        var lastException: Exception? = null
        repeat(maxAttempts) { attempt ->
            try {
                this.performClick()
                return@step
            } catch (e: Exception) {
                lastException = e
                if (attempt < maxAttempts - 1) {
                    Thread.sleep(delayMs)
                }
            }
        }
        throw AssertionError("Failed to click after $maxAttempts attempts", lastException)
    }
    return this
}

/**
 * Extension to verify text contains (case insensitive)
 */
fun SemanticsNodeInteraction.assertTextContainsIgnoreCase(
    text: String,
    substring: Boolean = false
): SemanticsNodeInteraction {
    return this.assert(
        SemanticsMatcher("Text contains '$text' (ignoring case)") { node ->
            val actualText = node.config.getOrNull(SemanticsProperties.Text)
                ?.joinToString(",") { it.text } ?: ""
            actualText.contains(text, ignoreCase = true)
        }
    )
}

/**
 * Extension to verify element exists without assertion
 */
fun ComposeTestRule.elementExists(tag: String): Boolean {
    return try {
        this.onNodeWithTag(tag).assertExists()
        true
    } catch (e: AssertionError) {
        false
    }
}

/**
 * Extension to scroll to node and perform action
 */
fun SemanticsNodeInteraction.scrollToAndPerform(
    action: SemanticsNodeInteraction.() -> Unit
): SemanticsNodeInteraction {
    this.performScrollTo()
    this.action()
    return this
}

/**
 * Extension to type text with delay between characters (for flaky inputs)
 */
fun SemanticsNodeInteraction.performTextInputSlowly(
    text: String,
    delayMs: Long = 50
): SemanticsNodeInteraction {
    step("Type text slowly: $text") {
        text.forEach { char ->
            this.performTextInput(char.toString())
            Thread.sleep(delayMs)
        }
    }
    return this
}

/**
 * Extension to clear text and enter new text
 */
fun SemanticsNodeInteraction.performTextClearAndInput(
    text: String
): SemanticsNodeInteraction {
    step("Clear and enter text: $text") {
        this.performTextClearance()
        this.performTextInput(text)
    }
    return this
}

/**
 * Wait until condition is met or timeout
 */
fun ComposeTestRule.waitUntilOrTimeout(
    timeoutMillis: Long = 5000,
    condition: () -> Boolean
) {
    this.waitUntil(timeoutMillis) {
        condition()
    }
}

/**
 * Assert node is not displayed
 */
fun SemanticsNodeInteraction.assertIsNotDisplayed(): SemanticsNodeInteraction {
    return this.assertDoesNotExist()
}

