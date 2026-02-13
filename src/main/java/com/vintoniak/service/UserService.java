package com.vintoniak.service;

import com.vintoniak.dto.UserDTO;

public interface UserService {
    UserDTO register(UserDTO userDTO);
    UserDTO login(UserDTO userDTO);
}
