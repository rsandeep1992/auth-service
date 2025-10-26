package com.example.auth_service.dtos;

import com.example.auth_service.models.User;
import lombok.Data;

@Data
public class UserRequestDTO {

    private String firstName;
    private String lastName;
    private String email;
    private String mobileNumber;
    private String password;

    public User toUser() {
        User user = new User();
        user.setEmail(this.email);
        user.setFirstName(this.firstName);
        user.setLastName(this.lastName);
        user.setMobileNumber(this.mobileNumber);
        user.setUsername(this.email);
        user.setRole("USER");

        return user;
    }

}
