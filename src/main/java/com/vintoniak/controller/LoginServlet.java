package com.vintoniak.controller;

import com.vintoniak.dao.UserDao;
import com.vintoniak.dto.UserDTO;
import com.vintoniak.model.User;
import com.vintoniak.service.UserService;
import com.vintoniak.service.UserServiceImpl;
import com.vintoniak.utils.PasswordEncoder;
import com.vintoniak.utils.TransactionUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
     private UserService userService;

    @Override
    public void init() throws ServletException {
        UserDao userDao = new UserDao(User.class, new TransactionUtil());

        this.userService = new UserServiceImpl(userDao, new PasswordEncoder());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/templates/login.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        UserDTO userDTO = UserDTO.builder()
                .username(username)
                .password(password)
                .build();

        try {
            UserDTO authenticatedUser = userService.login(userDTO);

            req.getSession().setAttribute("user", authenticatedUser);

            resp.sendRedirect(req.getContextPath() + "/hello");
            return;
        } catch (Exception e) {
            req.setAttribute("errorMessage", "Invalid username or password!");
            req.getRequestDispatcher("/WEB-INF/templates/login.ftl").forward(req, resp);
        }
    }
}
