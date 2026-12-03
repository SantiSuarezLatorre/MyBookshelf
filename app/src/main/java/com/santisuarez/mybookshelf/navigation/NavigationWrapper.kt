package com.santisuarez.mybookshelf.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.santisuarez.mybookshelf.navigation.Routes.*
import com.santisuarez.mybookshelf.screens.home.HomeScreen
import com.santisuarez.mybookshelf.screens.login.LoginScreen

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(Login)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeAt(backStack.lastIndex) },
        entryProvider = entryProvider {
            entry<Login> {
                LoginScreen { backStack.add(Home(it)) }
            }
            entry<Home> {
                HomeScreen(it.name) { backStack.removeAt(backStack.lastIndex) }
            }
        }
    )
}
