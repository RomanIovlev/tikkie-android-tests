package com.tikkie.pageobjects

import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import io.qameta.allure.kotlin.Allure.step

/**
 * Base Page Object class with common functionality for all screens
 * 
 * This class provides reusable methods for interacting with UI elements,
 * waiting for elements, and performing common actions.
 */
abstract class BasePage(
    protected val pages: Pages,
    protected val composeTestRule: ComposeTestRule
) {
    
    /**
     * Get a node by test tag
     */
    protected fun getNodeByTag(tag: String): SemanticsNodeInteraction {
        return composeTestRule.onNodeWithTag(tag)
    }
    
    /**
     * Click on element with test tag
     */
    protected fun clickByTag(tag: String) {
        step("Click on element with tag: $tag") {
            getNodeByTag(tag).performClick()
        }
    }
    
    /**
     * Enter text into element with test tag
     */
    protected fun enterTextByTag(tag: String, text: String) {
        step("Enter text '$text' into $tag") {
            getNodeByTag(tag).performTextInput(text)
        }
    }
    
    /**
     * Wait for element to appear
     */
    protected fun waitForElement(
        tag: String,
        timeoutMillis: Long = 5000
    ) {
        step("Wait for element: $tag") {
            composeTestRule.waitUntil(timeoutMillis) {
                composeTestRule
                    .onAllNodesWithTag(tag)
                    .fetchSemanticsNodes().isNotEmpty()
            }
        }
    }
    
    /**
     * Wait for screen to load
     * Subclasses should override this with their specific loading indicator
     */
    abstract fun waitForScreenToLoad()
}

