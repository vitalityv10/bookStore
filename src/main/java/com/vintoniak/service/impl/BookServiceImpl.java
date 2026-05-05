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
        return bookDao.get(id).map(existingBook -> {

            existingBook.setTitle(book.getTitle());
            existingBook.setAuthor(book.getAuthor());
            existingBook.setPrice(book.getPrice());
            existingBook.setCategory(book.getCategory());
            existingBook.setPhotoUrl(book.getPhotoUrl());
            existingBook.setPublisher(book.getPublisher());
            existingBook.setPublishedDate(book.getPublishedDate());

            bookDao.update(existingBook);
            return BookDTO.toBookDTO(existingBook);
        }).orElseThrow(() -> new RuntimeException("Book Not Found with id: " + id));
    }

    @Override
    public BookDTO add(Book book) {
        Book savedBook = bookDao.save(book);
        return BookDTO.toBookDTO(savedBook);
    }

    @Override
    public List<BookDTO> getFilteredBooks(String query, String category, int page, int size) {
        int offset = (page - 1) * size;
        return bookDao.findFiltered(query, category, offset, size).stream()
                .map(BookDTO::toBookDTO)
                .toList();
    }

    @Override
    public int getTotalPages(String query, String category, int size) {
        long totalCount = bookDao.countFiltered(query, category);
        return (int) Math.ceil((double) totalCount / size);
    }
    @Override
    public void deleteBook(Long id) {
        bookDao.delete(id);
    }
}
