package com.vintoniak.controller;

import com.vintoniak.dao.BookDao;
import com.vintoniak.dto.BookDTO;
import com.vintoniak.model.Book;
import com.vintoniak.service.BookService;
import com.vintoniak.service.impl.BookServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet({"/admin/add-book", "/admin/edit-book", "/admin/delete-book"})
public class AdminBookServlet extends BaseServlet {
    private BookService bookService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.bookService = new BookServiceImpl(new BookDao(Book.class));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getServletPath();

        if (path.equals("/admin/edit-book")) {
            Long id = Long.parseLong(req.getParameter("id"));
            req.setAttribute("book", bookService.getById(id).orElse(null));
            renderTemplate(req, resp, "admin/book-form.ftl", new HashMap<>());
        } else {
            renderTemplate(req, resp, "admin/book-form.ftl", new HashMap<>());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getServletPath();

        if ("/admin/delete-book".equals(path)) {
            Long id = Long.parseLong(req.getParameter("id"));
            bookService.deleteBook(id);
            resp.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        String idStr = req.getParameter("id");
        Long currentId = (idStr != null && !idStr.isEmpty()) ? Long.parseLong(idStr) : null;

        Book book = Book.builder()
                .id(currentId)
                .title(req.getParameter("title"))
                .author(req.getParameter("author"))
                .category(req.getParameter("category"))
                .price(new java.math.BigDecimal(req.getParameter("price")))
                .language(req.getParameter("language"))
                .publisher(req.getParameter("publisher"))
                .publishedDate(req.getParameter("publishedDate"))
                .photoUrl(req.getParameter("photoUrl"))
                .description(req.getParameter("description"))
                .build();

        Long targetId;
        if (book.getId() == null) {
            BookDTO savedBook = bookService.add(book);
            targetId = savedBook.getId();
        } else {
            bookService.update(book, book.getId());
            targetId = book.getId();
        }

        resp.sendRedirect(req.getContextPath() + "/book/details?id=" + targetId);
    }

}
