package com.santisuarez.mybookshelf.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.google.firebase.auth.FirebaseAuth
import com.santisuarez.mybookshelf.data.repository.LocalBooksRepository
import com.santisuarez.mybookshelf.domain.model.Book
import com.santisuarez.mybookshelf.navigation.Routes.*
import com.santisuarez.mybookshelf.screens.addedit.AddEditScreen
import com.santisuarez.mybookshelf.screens.addedit.AddEditViewModel
import com.santisuarez.mybookshelf.screens.home.HomeScreen
import com.santisuarez.mybookshelf.screens.home.HomeViewModel
import com.santisuarez.mybookshelf.screens.login.LoginScreen
import com.santisuarez.mybookshelf.screens.login.LoginViewModel

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(Login)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeAt(backStack.lastIndex) },
        entryProvider = entryProvider {
            entry<Login> {
                LoginScreen(LoginViewModel(auth = FirebaseAuth.getInstance(),
                    navigateToHome = { userName -> backStack.add(Home(userName)) }))
            }
            entry<Home> { key ->
                HomeScreen(
                    name = key.name,
                    onBack = { backStack.removeAt(backStack.lastIndex) },
                    goToAddScreen = { backStack.add(AddEdit(Book())) },
                    goToEditScreen = { backStack.add(AddEdit()) },
                    homeViewModel = HomeViewModel(LocalBooksRepository())
                )
            }
            entry<AddEdit> { key ->
                AddEditScreen(AddEditViewModel(key.book))
            }
        }
    )
}
