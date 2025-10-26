package com.example.auth_service.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@Table(name = "users")
public class User extends BaseModel {

    private String username;

    private String firstName;

    private String lastName;

    private String email;

    private String mobileNumber;

    private String role;

    private String password;

}
