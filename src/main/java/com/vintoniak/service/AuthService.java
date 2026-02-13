package com.vintoniak.service;

import com.vintoniak.dao.UserDao;
import com.vintoniak.dto.UserDTO;
import com.vintoniak.utils.PasswordEncoder;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class AuthService {
    private UserDao userDao;

    public  boolean isEmailExist(String email) {
        return userDao.getBy(email, "email").isPresent();
    }

    public boolean isUsernameExist(String username) {
        return userDao.getBy(username, "username").isPresent();
    }


}
