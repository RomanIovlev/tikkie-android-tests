import com.tikkie.pageobjects.*

interface PageProvider {
    val mainPage: MainPage
    val paymentDetailsPage: PaymentDetailsPage
    val requestStep1Page: RequestStep1Page
    val requestStep2Page: RequestStep2Page
}
