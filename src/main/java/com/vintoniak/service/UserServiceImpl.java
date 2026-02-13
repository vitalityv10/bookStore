package com.vintoniak.service;

import com.vintoniak.dao.UserDao;
import com.vintoniak.dto.UserDTO;
import com.vintoniak.model.User;
import com.vintoniak.utils.PasswordEncoder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.NoSuchElementException;
import java.util.Optional;

@AllArgsConstructor
@NoArgsConstructor
public class UserServiceImpl implements UserService {
    private UserDao userDao;
    private PasswordEncoder encoder;

    @Override
    public UserDTO register(UserDTO userDTO) {
        User userToRegister = User.builder()
                .username(userDTO.getUsername())
                .password(encoder.encode(userDTO.getPassword()))
                .email(userDTO.getEmail())
                .build();
        User registeredUser = userDao.save(userToRegister);
        return UserDTO.toUserDTO(registeredUser);
    }

    @Override
    public UserDTO login(UserDTO userDTO) {
        Optional<User> userToLogin = userDao
                .getBy(userDTO.getUsername(), "username");

        if(userToLogin.isPresent()){
            User user = userToLogin.get();
            if(user.getPassword().equals(encoder.encode(userDTO.getPassword()))){
                return UserDTO.toUserDTO(user);
            } throw new IllegalStateException("Invalid username or password");
        }
        throw new NoSuchElementException("User not found");
    }
}
