package com.example.auth_service.repositories;

import com.example.auth_service.models.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {

    User findByEmail(String email);

    Optional<User> findByUsername(String username);

}
