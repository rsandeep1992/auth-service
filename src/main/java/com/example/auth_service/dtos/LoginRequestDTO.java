package com.example.auth_service.dtos;

import lombok.Data;

@Data
public class LoginRequestDTO {

    public String username;
    public String password;

}
