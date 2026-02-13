package com.vintoniak.controller;

import com.vintoniak.dao.UserDao;
import com.vintoniak.dto.UserDTO;
import com.vintoniak.model.User;
import com.vintoniak.service.AuthService;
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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserService userService;
    private AuthService authService;

    @Override
    public void init() throws ServletException {
        UserDao userDao = new UserDao(User.class, new TransactionUtil());

        this.authService = new AuthService(userDao);
        this.userService = new UserServiceImpl(userDao,  new PasswordEncoder());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/templates/register.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (!authService.isEmailExist(email) &&  !authService.isUsernameExist(username)) {
            UserDTO userDTO = UserDTO.builder()
                    .username(username)
                    .email(email)
                    .password(password)
                    .build();
            userService.register(userDTO);
            resp.sendRedirect(req.getContextPath() + "/login");
        }  else {
            req.setAttribute("errorMessage", "Помилка реєстрації: ");
            req.getRequestDispatcher("/WEB-INF/templates/register.ftl").forward(req, resp);
        }
    }
}
