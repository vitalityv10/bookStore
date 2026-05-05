package com.vintoniak.service;

import com.vintoniak.dto.BookDTO;
import com.vintoniak.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookService {

    List<BookDTO> getBooks();
    Optional<BookDTO> getById(Long id);
    BookDTO update(Book book, Long id);
    BookDTO add(Book book);
    void deleteBook(Long id);
    List<BookDTO> getFilteredBooks(String query, String category, int page, int size);
    int getTotalPages(String query, String category, int size);

}
