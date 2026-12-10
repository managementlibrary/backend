package com.app.service;

import com.app.payload.dto.BookDTO;
import com.app.payload.request.BookSearchRequest;
import com.app.payload.response.PageResponse;

import java.util.List;

public interface BookService {
    BookDTO createBook(BookDTO bookDTO);

    List<BookDTO> createBooksBulk();

    BookDTO getBookById(Long bookId);

    BookDTO getBookByIsbn(String isbn);

    BookDTO updateBook(BookDTO bookDTO);

    void deleteBook(Long bookId);

    void hardDeleteBook(Long bookDTO);

    PageResponse<BookDTO> searchBooksWithFilters(
            BookSearchRequest searchRequest
    );

    long getTotalActiveBooks();

    long getTotalAvailableBooks();
}
