package com.tikkie.base

import PageProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.tikkie.MainActivity
import com.tikkie.pageobjects.MainPage
import com.tikkie.pageobjects.PaymentDetailsPage
import com.tikkie.pageobjects.RequestStep1Page
import com.tikkie.pageobjects.RequestStep2Page
import org.junit.Rule
import org.junit.rules.TestName

abstract class BaseTest : PageProvider {
    @get:Rule
    val testRule = createAndroidComposeRule<MainActivity>()

    @get:Rule
    val testName = TestName()
    fun openTikkieApp(): MainPage {
        val mainPage = MainPage(this)
        mainPage.paymentList.first.assertIsDisplayed()
        return mainPage
    }
    override val mainPage: MainPage get() = MainPage(this)
    override val paymentDetailsPage: PaymentDetailsPage get() = PaymentDetailsPage(this)
    override val requestStep1Page: RequestStep1Page get() = RequestStep1Page(this)
    override val requestStep2Page: RequestStep2Page get() = RequestStep2Page(this)
}
