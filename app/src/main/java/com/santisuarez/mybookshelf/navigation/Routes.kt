package com.santisuarez.mybookshelf.navigation

import androidx.navigation3.runtime.NavKey
import com.santisuarez.mybookshelf.domain.model.Book
import kotlinx.serialization.Serializable

sealed class Routes : NavKey {
    @Serializable
    data object Login : Routes()

    @Serializable
    data class Home(val name: String) : Routes()

    @Serializable
    data class AddEdit(val book: Book = Book()) : Routes()
}
