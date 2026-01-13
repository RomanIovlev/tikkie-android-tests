package com.tikkie

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.tikkie.base.BaseTest
import com.tikkie.testdata.*
import io.qameta.allure.kotlin.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@Epic("Tikkie Payment App")
class TikkieE2ETest : BaseTest() {

    @Before
    fun setup() {
        openTikkieApp()
    }

    @Test
    @Feature("Payment Management")
    @Story("View Payment Details")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
        As a user
        I want to view details of existing payments
        So that I can track my payment history and verify transaction information

        Given I am on the main payments screen
        When I click on an existing payment card
        Then I should see all payment details displayed correctly
        And I should be able to navigate back to the payments list
    """)
    fun testOpenExistingTransactionAndVerifyDetails() {
        val (amount, description) = existingDinnerPayment()

        mainPage.firstPaymentCard.click()
        paymentDetailsPage
            .verifyAllDetails(description, amount)
            .backButton.click()
        mainPage.paymentList.first.assertIsDisplayed()
    }

    @Test
    @Feature("Payment Management")
    @Story("Create Payment Request")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
        As a user
        I want to create a new payment request
        So that I can request money from others

        Given I am on the main payments screen
        When I create a new payment request with amount and description
        Then the payment should be created successfully
        And it should appear in the payments list with correct information
    """)
    fun testMakePaymentRequestAndVerifyData() {
        val (amount, description) = qePayment()

        mainPage.addPaymentButton.click()
        requestStep1Page
            .enterAmountAndClickNext(amount)
        requestStep2Page
            .enterDescriptionAndShare(description)
        paymentDetailsPage
            .verifyAllDetails(description, amount)
            .backButton.click()
        mainPage.verifyPayment(description, amount)
    }

    @Test
    @Feature("Payment Management")
    @Story("Create Payment Request")
    @Severity(SeverityLevel.NORMAL)
    @Description("Create a medium-sized payment request using predefined test data")
    fun testCreatePaymentWithPredefinedData() {
        val (amount, description) = mediumPayment()

        mainPage.addPaymentButton.click()
        requestStep1Page.enterAmountAndClickNext(amount)
        requestStep2Page.enterDescriptionAndShare(description)
        paymentDetailsPage
            .verifyAllDetails(description, amount)
            .backButton.click()
        mainPage.verifyPayment(description, amount)
    }

    @Test
    @Feature("Payment Management")
    @Story("Create Payment Request")
    @Severity(SeverityLevel.NORMAL)
    @Description("Create a small payment request (coffee scenario)")
    fun testCreateSmallPayment() {
        val (amount, description) = smallPayment()

        mainPage.addPaymentButton.click()
        requestStep1Page.enterAmountAndClickNext(amount)
        requestStep2Page.enterDescriptionAndShare(description)
        paymentDetailsPage.description.element
            .assertTextEquals(description)
        paymentDetailsPage.backButton.click()
        mainPage.paymentList.first.assertIsDisplayed()
    }

    @Test
    @Feature("Payment Management")
    @Story("Create Payment Request")
    @Severity(SeverityLevel.NORMAL)
    @Description("Create a large payment request")
    fun testCreateLargePayment() {
        val (amount, description) = largePayment()

        mainPage.addPaymentButton.click()
        requestStep1Page.enterAmountAndClickNext(amount)
        requestStep2Page.enterDescriptionAndShare(description)
        paymentDetailsPage
            .verifyAllDetails(description, amount)
            .backButton.click()
        mainPage.verifyPayment(description, amount)
    }
}
