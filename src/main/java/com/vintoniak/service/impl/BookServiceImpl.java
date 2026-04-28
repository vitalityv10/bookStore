package com.vintoniak.service.impl;

import com.vintoniak.dao.BookDao;
import com.vintoniak.dto.BookDTO;
import com.vintoniak.model.Book;
import com.vintoniak.service.BookService;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;


@AllArgsConstructor
public class BookServiceImpl implements BookService {

    private BookDao bookDao;

    @Override
    public List<BookDTO> getBooks() {
        return bookDao.getAll().stream()
                .map(BookDTO::toBookDTO)
                .toList();
    }
    @Override
    public Optional<BookDTO> getById(Long id) {
        Book book = bookDao.get(id)
                .orElseThrow(() -> new RuntimeException("Book Not Found"));

        return Optional.ofNullable(BookDTO.toBookDTO(book));
    }

    @Override
    public BookDTO update(Book book, Long id) {
        return null;
    }

    @Override
    public BookDTO add(Book book) {
        return null;
    }
}
