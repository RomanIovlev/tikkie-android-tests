# Tikkie Android E2E Tests

This directory contains End-to-End (E2E) tests for the Tikkie Android application using Compose UI Test and Espresso.

## Test Scenarios

### 1. testOpenExistingTransactionAndVerifyDetails
Tests the flow of opening an existing payment transaction from the main screen and verifying all payment details are displayed correctly.

**Steps:**
1. Wait for main screen to load with payment list
2. Click on the first payment card (Dinner - €21.50)
3. Verify payment details screen opens
4. Verify all payment information (description, amount, status) is displayed
5. Click "Back to Payments" button
6. Verify navigation back to main screen

**Test Tags Used:**
- `payments_list` - Main payments list
- `payment_card_1` - First payment card
- `detail_description` - Payment description on details screen
- `detail_subtitle` - Payment subtitle with amount
- `detail_status` - Payment status badge
- `detail_total_amount` - Total amount text
- `btn_back_to_payments` - Back to payments button

### 2. testMakePaymentRequestAndVerifyData
Tests the complete flow of creating a new payment request and verifying the entered data appears correctly on both the payment details screen and in the payments list.

**Steps:**
1. Wait for main screen to load
2. Click FAB (Floating Action Button) to create new payment
3. Enter amount (€234.00) on Step 1
4. Click Next button
5. Enter description ("QE") on Step 2
6. Click Share button
7. Verify payment details screen shows entered data
8. Navigate back to main screen
9. Verify new payment appears at the top of the list with correct data

**Test Tags Used:**
- `fab_create_request` - Floating action button
- `input_amount` - Amount input field (Step 1)
- `btn_next_step1` - Next button on Step 1
- `input_description` - Description input field (Step 2)
- `btn_share` - Share button on Step 2
- `detail_description` - Description on details screen
- `detail_subtitle` - Subtitle with amount
- `detail_status` - Status badge
- `detail_total_amount` - Total amount
- `btn_back_to_payments` - Back button
- `payment_description` - Description in payment list item
- `payment_amount` - Amount in payment list item
- `payment_status` - Status in payment list item

## Running the Tests

### Using Android Studio
1. Open Android Studio
2. Navigate to `app/src/androidTest/java/com/tikkie/TikkieE2ETest.kt`
3. Right-click on the test class or individual test method
4. Select "Run 'TikkieE2ETest'" or specific test

### Using Gradle Command Line

**Run all E2E tests:**
```bash
./gradlew connectedAndroidTest
```

**Run specific test:**
```bash
./gradlew connectedAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.tikkie.TikkieE2ETest#testOpenExistingTransactionAndVerifyDetails
```

**Windows:**
```cmd
gradlew.bat connectedAndroidTest
```

### Prerequisites
- Android device or emulator must be connected and running
- Minimum Android API 24 (Android 7.0)
- Device should have sufficient screen size for UI interactions

## Test Configuration

### Dependencies
The following testing dependencies are configured in `app/build.gradle.kts`:

```kotlin
androidTestImplementation("androidx.test.ext:junit:1.1.5")
androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
androidTestImplementation("androidx.compose.ui:ui-test-junit4")
androidTestImplementation("androidx.navigation:navigation-testing:2.8.0")
androidTestImplementation("io.insert-koin:koin-test:3.5.6")
```

### Test Runner
```kotlin
testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
```

## Test Reports

After running tests, reports are generated in:
```
app/build/reports/androidTests/connected/
```

Open `index.html` in a browser to view detailed test results.

## Test Tags Reference

All UI components in the app are tagged with `testTag` modifiers for easy testing:

### Main Screen
- `payments_list` - LazyColumn containing payments
- `payment_card_{id}` - Individual payment cards (e.g., `payment_card_1`)
- `fab_create_request` - Floating action button
- `payment_description` - Payment description text
- `payment_amount` - Payment amount text
- `payment_status` - Payment status badge
- `payment_date` - Payment date text

### Payment Details Screen
- `detail_description` - Main description text
- `detail_subtitle` - Subtitle with amount
- `detail_status` - Status badge
- `detail_total_amount` - Total settled amount
- `btn_back_to_payments` - Back to payments button

### Request Flow
**Step 1 - Amount:**
- `input_amount` - Hidden amount input field
- `btn_next_step1` - Next button

**Step 2 - Description:**
- `input_description` - Hidden description input field
- `btn_whatsapp` - WhatsApp share button
- `btn_share` - Direct share button

## Debugging Tests

### Enable verbose logging:
```bash
./gradlew connectedAndroidTest --info
```

### Run with screenshots on failure:
Tests automatically capture screenshots on failure in:
```
app/build/outputs/androidTest-results/connected/
```

## Troubleshooting

### Test timeout issues
If tests timeout, increase the `waitUntil` timeout:
```kotlin
composeTestRule.waitUntil(timeoutMillis = 10000) { ... }
```

### Element not found
Verify the test tag exists in the component:
```kotlin
Modifier.testTag("your_tag_name")
```

### Test flakiness
- Ensure stable network connection
- Close other apps on device
- Use emulator with sufficient resources
- Add explicit waits before assertions

## Best Practices

1. **Use semantic matchers:** Prefer `onNodeWithTag()` over text-based matchers
2. **Wait for elements:** Always use `waitUntil()` after navigation
3. **Descriptive test names:** Use clear, action-based test method names
4. **Independent tests:** Each test should be runnable independently
5. **Clean state:** Tests use in-memory data that resets on app restart

## Contributing

When adding new screens or features:
1. Add `testTag` modifiers to all interactive elements
2. Update this README with new test tags
3. Write E2E tests covering critical user flows
4. Ensure tests pass before submitting PR

