package com.tikkie.di

import com.tikkie.data.repository.PaymentRepository
import com.tikkie.data.repository.PaymentRepositoryImpl
import com.tikkie.presentation.details.PaymentDetailsViewModel
import com.tikkie.presentation.main.MainViewModel
import com.tikkie.presentation.request.RequestViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val repositoryModule = module {
    single<PaymentRepository> { PaymentRepositoryImpl() }
}

val viewModelModule = module {
    viewModel { MainViewModel(get()) }
    viewModel { RequestViewModel(get()) }
    viewModel { (paymentId: String) -> PaymentDetailsViewModel(paymentId, get()) }
}

val appModules = listOf(repositoryModule, viewModelModule)

