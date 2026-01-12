package com.tikkie.base

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.tikkie.MainActivity
import com.tikkie.pageobjects.Pages
import io.qameta.allure.kotlin.junit4.AllureJunit4
import org.junit.Rule
import org.junit.rules.TestName

/**
 * Base Test class with common setup and utilities
 * 
 * All test classes should extend this class to get:
 * - ComposeTestRule setup
 * - Allure reporting integration
 * - Common test utilities
 * - Centralized access to all page objects via 'pages' property
 */
abstract class BaseTest {
    
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()
    
    @get:Rule
    val testName = TestName()
    
    @get:Rule
    val allureRule = AllureJunit4()
    
    /**
     * Pages context - provides access to all page objects
     * 
     * Usage:
     * - pages.mainPage
     * - pages.paymentDetailsPage
     * - pages.requestStep1Page
     * - pages.requestStep2Page
     */
    protected val pages: Pages by lazy {
        Pages(composeTestRule)
    }
    
    /**
     * Take screenshot with custom name (for debugging)
     */
    protected fun takeScreenshot(name: String) {
        // Screenshot implementation can be added here
        // For now, it's a placeholder for future enhancement
    }
    
    /**
     * Wait for a specific duration (use sparingly, prefer explicit waits)
     */
    protected fun waitFor(milliseconds: Long) {
        Thread.sleep(milliseconds)
    }
}

