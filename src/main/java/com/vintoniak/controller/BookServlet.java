package com.vintoniak.controller;

import com.vintoniak.dao.BookDao;
import com.vintoniak.dto.BookDTO;
import com.vintoniak.model.Book;
import com.vintoniak.service.BookService;
import com.vintoniak.service.impl.BookServiceImpl;
import com.vintoniak.utils.TransactionUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/home")
public class BookServlet extends BaseServlet {
    private BookService bookService;

    @Override
    public void init() throws ServletException {
        super.init();

        BookDao dao = new BookDao(Book.class, new TransactionUtil());
        this.bookService = new BookServiceImpl(dao);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<BookDTO> books = bookService.getBooks();

        Map<String, Object> model = new HashMap<>();
        model.put("books", books);
        model.put("title", "Головна | BookStore");

        renderTemplate(req, resp, "home.ftl", model);
    }

}