package com.example.myapplication

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.example.myapplication.di.initKoin
import com.example.myapplication.ui.root.AppScaffold
import com.example.myapplication.ui.theme.MyApplicationTheme

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    initKoin { printLogger() }
    ComposeViewport {
        MyApplicationTheme {
            AppScaffold()
        }
    }
}