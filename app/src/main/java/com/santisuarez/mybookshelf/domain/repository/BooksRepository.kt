package com.santisuarez.mybookshelf.domain.repository

import com.santisuarez.mybookshelf.domain.model.Book

interface BooksRepository {
    fun getAllBooks(): List<Book>
}
