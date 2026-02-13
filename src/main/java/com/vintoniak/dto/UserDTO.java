package com.vintoniak.dto;

import com.vintoniak.model.User;
import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTO {
    //valid
    private String username;

    //valid
    private String password;
    private String email;

    public static UserDTO toUserDTO(User user) {
        return new UserDTO(
                user.getUsername(),
                user.getPassword(),
                user.getEmail()
        );
    }

}
