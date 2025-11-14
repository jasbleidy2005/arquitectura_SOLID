
package com.example.library.service;

import com.example.library.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User registerUser(User user);
    Optional<User> findById(String id);
    List<User> listAll();
}
