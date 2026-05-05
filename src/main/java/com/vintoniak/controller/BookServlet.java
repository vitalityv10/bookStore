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
import java.util.Optional;

@WebServlet({"/home", "/book/details"})
public class BookServlet extends BaseServlet {
    private BookService bookService;

    @Override
    public void init() throws ServletException {
        super.init();
        BookDao dao = new BookDao(Book.class);
        this.bookService = new BookServiceImpl(dao);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        if ("/book/details".equals(path)) {
            showBookDetails(req, resp);
        } else {
            showCatalog(req, resp);
        }
    }

    private void showBookDetails(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            Long id = Long.parseLong(req.getParameter("id"));
            Optional<BookDTO> bookOpt = bookService.getById(id);

            if (bookOpt.isPresent()) {
                Map<String, Object> model = new HashMap<>();
                model.put("book", bookOpt.get());
                renderTemplate(req, resp, "book-details.ftl", model);
            } else {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Книгу не знайдено");
            }
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Некоректний ID");
        }
    }

    private void showCatalog(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String query = req.getParameter("search");
        String category = req.getParameter("category");
        int page = 1;
        int size = 6;

        try {
            String p = req.getParameter("page");
            if (p != null) page = Integer.parseInt(p);
        } catch (NumberFormatException e) { page = 1; }

        List<BookDTO> books = bookService.getFilteredBooks(query, category, page, size);
        int totalPages = bookService.getTotalPages(query, category, size);

        Map<String, Object> model = new HashMap<>();
        model.put("books", books);
        model.put("currentPage", page);
        model.put("totalPages", totalPages);
        model.put("searchQuery", query);
        model.put("selectedCategory", category);

        renderTemplate(req, resp, "home.ftl", model);
    }
}