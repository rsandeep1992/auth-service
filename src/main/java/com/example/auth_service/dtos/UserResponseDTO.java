package com.example.auth_service.dtos;

import com.example.auth_service.models.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDTO {

    public UserResponseDTO(User user) {
        this.username = user.getUsername();
        this.id = user.getId();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.email = user.getEmail();
        this.mobileNumber = user.getMobileNumber();
        this.role = user.getRole();
    }

    private long id;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String mobileNumber;
    private String role;

}
