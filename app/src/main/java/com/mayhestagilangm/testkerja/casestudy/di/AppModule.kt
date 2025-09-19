package com.mayhestagilangm.testkerja.casestudy.di

import com.mayhestagilangm.testkerja.casestudy.data.remote.ApiService
import com.mayhestagilangm.testkerja.casestudy.data.remote.RetrofitProvider
import com.mayhestagilangm.testkerja.casestudy.data.repository.UserRepositoryImpl
import com.mayhestagilangm.testkerja.casestudy.domain.repository.UserRepository
import com.mayhestagilangm.testkerja.casestudy.ui.viewmodel.UserViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val networkModule = module {
    single<ApiService> { RetrofitProvider.create() }
}

val repositoryModule = module {
    single<UserRepository> { UserRepositoryImpl(get()) }
}

val viewModelModule = module {
    viewModel { UserViewModel(get()) }
}
