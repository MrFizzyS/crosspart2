package com.example.myapplication.di

import org.koin.dsl.module
import org.koin.plugin.module.dsl.single
import org.koin.plugin.module.dsl.viewModel
import com.example.myapplication.data.about.AboutRepository
import com.example.myapplication.data.about.Platform
import com.example.myapplication.ui.about.AboutViewModel

val appModule = module {
    single<Platform>()
    single<AboutRepository>()
    viewModel<AboutViewModel>()
}