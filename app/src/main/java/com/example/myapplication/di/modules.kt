package com.example.myapplication.di

import com.example.myapplication.features.github.data.api.GithubService
import com.example.myapplication.features.github.data.datasource.GithubRemoteDataSource
import com.example.myapplication.features.github.data.repository.GithubRepository
import com.example.myapplication.features.github.domain.repository.IGithubRepository
import com.example.myapplication.features.github.domain.usecase.FindByNickNameUseCase
import com.example.myapplication.features.github.presentation.GithubViewModel
import com.example.myapplication.features.login.data.repository.LoginRepository
import com.example.myapplication.features.login.domain.repository.ILoginRepository
import com.example.myapplication.features.login.domain.usecase.LoginWithCredentialsUseCase
import com.example.myapplication.features.login.presentation.LoginViewModel
import com.example.myapplication.features.profile.presentation.ProfileViewModel
import com.example.myapplication.features.profile.data.repository.ProfileRepository
import com.example.myapplication.features.profile.domain.repository.IProfileRepository
import com.example.myapplication.features.profile.domain.usecase.GetProfileUseCase
import okhttp3.OkHttpClient
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.qualifier.Qualifier
import org.koin.core.qualifier.named
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

val appModule = module {
    // OkHttpClient
    single {
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }
    // Retrofit
    single {
        Retrofit.Builder()
            .baseUrl("https://api.github.com/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    // GithubService
    single<GithubService> {
        get<Retrofit>().create(GithubService::class.java)
    }
    single{ GithubRemoteDataSource(get()) }
    single<IGithubRepository>{ GithubRepository(get()) }

    factory { FindByNickNameUseCase(get()) }
    viewModel { GithubViewModel(get()) }

    viewModel { ProfileViewModel(get()) }
    factory { GetProfileUseCase(get()) }
    single<IProfileRepository> { ProfileRepository() }

    single<ILoginRepository> { LoginRepository() }
    factory { LoginWithCredentialsUseCase(get()) }
    viewModel { LoginViewModel(get()) }

    // Retrofit TMDB
    single<Retrofit>(named("tmdb")) {
        Retrofit.Builder()
            .baseUrl("https://api.themoviedb.org/3/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // Movie graph
    single<com.example.myapplication.features.movie.data.api.MovieService> {
        get<Retrofit>(named("tmdb"))
            .create(com.example.myapplication.features.movie.data.api.MovieService::class.java)
    }
    single { com.example.myapplication.features.movie.data.datasource.MovieRemoteDataSource(get()) }
    single<com.example.myapplication.features.movie.domain.repository.IMovieRepository> {
        com.example.myapplication.features.movie.data.repository.MovieRepository(get())
    }
    factory { com.example.myapplication.features.movie.domain.usecase.GetPopularMoviesUseCase(get()) }
    viewModel { com.example.myapplication.features.movie.presentation.MovieViewModel(get()) }
}