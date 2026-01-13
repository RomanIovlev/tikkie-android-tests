package com.tikkie.base

import PageProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.tikkie.MainActivity
import com.tikkie.pageobjects.MainPage
import com.tikkie.pageobjects.PaymentDetailsPage
import com.tikkie.pageobjects.RequestStep1Page
import com.tikkie.pageobjects.RequestStep2Page
import com.tikkie.utils.initElementInteractions
import org.junit.Before
import org.junit.Rule
import org.junit.rules.TestName

abstract class BaseTest : PageProvider {
    @get:Rule
    val testRule = createAndroidComposeRule<MainActivity>()
    
    @Before
    fun setupInteractions() {
        initElementInteractions(testRule)
    }

    @get:Rule
    val testName = TestName()

    fun openTikkieApp(): MainPage {
        return MainPage(this).apply { paymentList.assertIsDisplayed() }
    }
    override val mainPage: MainPage get() = MainPage(this)
    override val paymentDetailsPage: PaymentDetailsPage get() = PaymentDetailsPage(this)
    override val requestStep1Page: RequestStep1Page get() = RequestStep1Page(this)
    override val requestStep2Page: RequestStep2Page get() = RequestStep2Page(this)
}
