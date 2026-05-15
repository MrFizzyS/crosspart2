package com.example.myapplication

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.myapplication.di.initKoin
import com.example.myapplication.ui.root.AppScaffold
import com.example.myapplication.ui.theme.MyApplicationTheme

fun main() = application {
    initKoin { printLogger() }
    Window(
        onCloseRequest = ::exitApplication,
        title = "Organise",
    ) {
        MyApplicationTheme {
            AppScaffold()
        }
    }
}