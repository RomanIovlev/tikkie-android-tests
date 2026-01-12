package com.tikkie

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.tikkie.base.BaseTest
import com.tikkie.pageobjects.MainPage
import com.tikkie.testdata.PaymentTestData
import com.tikkie.testdata.TestDataScenarios
import io.qameta.allure.kotlin.Description
import io.qameta.allure.kotlin.Epic
import io.qameta.allure.kotlin.Feature
import io.qameta.allure.kotlin.Severity
import io.qameta.allure.kotlin.SeverityLevel
import io.qameta.allure.kotlin.Story
import org.junit.Test
import org.junit.runner.RunWith

/**
 * E2E Tests for Tikkie App using Best Practices
 *
 * This test class demonstrates:
 * - Page Object Model pattern
 * - Test Data Builders
 * - Allure reporting integration
 * - Clean, maintainable test structure
 * - Fluent API design
 */
@RunWith(AndroidJUnit4::class)
@Epic("Tikkie Payment App")
class TikkieE2ETest : BaseTest() {

    /**
     * Test Scenario 1: Open existing transaction and verify payment details
     *
     * Business Value: Users should be able to view details of their existing payments
     * to track payment history and verify transaction information.
     *
     * Test Steps:
     * 1. Open the app on main screen
     * 2. Click on an existing payment from the list
     * 3. Verify all payment details are displayed correctly
     * 4. Navigate back to main screen
     * 5. Verify return to payments list
     */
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
        // Arrange
        val paymentId = "1"
        val expectedDescription = "Dinner"
        val expectedAmount = "21.50"

        // Act & Assert
        mainPage
            .apply { waitForScreenToLoad() }
            .verifyPaymentsListDisplayed()
            .clickPaymentCard(paymentId)
            .verifyAllDetails(expectedDescription, expectedAmount)
            .clickBackToPayments()
            .verifyPaymentsListDisplayed()
    }

    /**
     * Test Scenario 2: Create new payment request and verify data
     *
     * Business Value: Users should be able to create payment requests quickly
     * and see them appear in their payment list with correct information.
     *
     * Test Steps:
     * 1. Open the app on main screen
     * 2. Click FAB to create new payment
     * 3. Enter amount on Step 1
     * 4. Proceed to Step 2
     * 5. Enter description
     * 6. Share/create the payment
     * 7. Verify payment details screen shows correct data
     * 8. Navigate back to main screen
     * 9. Verify new payment appears in list with correct data
     */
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
        // Arrange
        val testData = PaymentTestData.builder()
            .withAmount("234.00")
            .withDescription("QE")
            .build()

        // Act & Assert
        pages.mainPage
            .apply { waitForScreenToLoad() }
            .clickCreatePaymentButton()
            .completeStep(testData.amount)
            .completeStepAndShare(testData.description)
            .verifyAllDetails(testData.description, testData.amount)
            .clickBackToPayments()
            .verifyPaymentInList(testData.description)
            .verifyPaymentAmount(testData.amount)
            .verifyPaymentStatusDisplayed()
    }

    /**
     * Test Scenario 3: Create payment with predefined test data
     *
     * Demonstrates using test data scenarios
     */
    @Test
    @Feature("Payment Management")
    @Story("Create Payment Request")
    @Severity(SeverityLevel.NORMAL)
    @Description("Create a medium-sized payment request using predefined test data")
    fun testCreatePaymentWithPredefinedData() {
        // Arrange
        val testData = TestDataScenarios.mediumPayment()

        // Act & Assert
        pages.mainPage
            .apply { waitForScreenToLoad() }
            .clickCreatePaymentButton()
            .completeStep(testData.amount)
            .completeStepAndShare(testData.description)
            .verifyAllDetails(testData.description, testData.amount)
            .clickBackToPayments()
            .verifyPaymentInList(testData.description)
    }

    /**
     * Test Scenario 4: Create small payment
     *
     * Tests the flow with a small amount payment
     */
    @Test
    @Feature("Payment Management")
    @Story("Create Payment Request")
    @Severity(SeverityLevel.NORMAL)
    @Description("Create a small payment request (coffee scenario)")
    fun testCreateSmallPayment() {
        // Arrange
        val testData = TestDataScenarios.smallPayment()

        // Act & Assert
        pages.mainPage
            .apply { waitForScreenToLoad() }
            .clickCreatePaymentButton()
            .completeStep(testData.amount)
            .completeStepAndShare(testData.description)
            .verifyDescription(testData.description)
            .clickBackToPayments()
            .verifyPaymentsListDisplayed()
    }

    /**
     * Test Scenario 5: Create large payment
     *
     * Tests the flow with a large amount payment
     */
    @Test
    @Feature("Payment Management")
    @Story("Create Payment Request")
    @Severity(SeverityLevel.NORMAL)
    @Description("Create a large payment request")
    fun testCreateLargePayment() {
        // Arrange
        val testData = TestDataScenarios.largePayment()

        // Act & Assert
        pages.mainPage
            .apply { waitForScreenToLoad() }
            .clickCreatePaymentButton()
            .completeStep(testData.amount)
            .completeStepAndShare(testData.description)
            .verifyAllDetails(testData.description, testData.amount)
            .clickBackToPayments()
            .verifyPaymentInList(testData.description)
    }
}

