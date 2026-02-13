package com.vintoniak;

import com.vintoniak.dao.UserDao;
import com.vintoniak.dto.UserDTO;
import com.vintoniak.model.User;
import com.vintoniak.service.UserService;
import com.vintoniak.service.UserServiceImpl;
import com.vintoniak.utils.PasswordEncoder;
import com.vintoniak.utils.TransactionUtil;

public class Main {
    public static void main(String[] args) {
        UserDao userDao= new UserDao(User.class, new TransactionUtil());

        User user = User.builder()
                .username("admin")
                .password("admin")
                .email("admin")
                .build();

        UserService userService = new UserServiceImpl(userDao, new PasswordEncoder());
        UserDTO userDTO = UserDTO.toUserDTO(user);
        userService.register(userDTO);
    }
}
