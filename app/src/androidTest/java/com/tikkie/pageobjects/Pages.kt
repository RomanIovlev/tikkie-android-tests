package com.tikkie.pageobjects

import androidx.compose.ui.test.junit4.ComposeTestRule

/**
 * Pages Context - Singleton holder for all page objects
 * 
 * This class provides centralized access to all page objects,
 * ensuring only one instance of each page exists during test execution.
 * 
 * Benefits:
 * - Cleaner test code (no explicit instantiation)
 * - Single source of truth for page instances
 * - Easy to extend with new pages
 */
class Pages(private val composeTestRule: ComposeTestRule) {
    
    /**
     * Main Screen page object
     */
    val mainPage: MainPage by lazy {
        MainPage(this, composeTestRule)
    }
    
    /**
     * Payment Details page object
     */
    val paymentDetailsPage: PaymentDetailsPage by lazy {
        PaymentDetailsPage(this, composeTestRule)
    }
    
    /**
     * Request Step 1 (Amount) page object
     */
    val requestStep1Page: RequestStep1Page by lazy {
        RequestStep1Page(this, composeTestRule)
    }
    
    /**
     * Request Step 2 (Description) page object
     */
    val requestStep2Page: RequestStep2Page by lazy {
        RequestStep2Page(this, composeTestRule)
    }
}

