
package com.example.library.service.impl;

import com.example.library.model.User;
import com.example.library.repository.UserRepository;
import com.example.library.service.UserService;

import java.util.List;
import java.util.Optional;

/** Servicio de usuarios. */
public class DefaultUserService implements UserService {
    private final UserRepository repo;

    public DefaultUserService(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public User registerUser(User user) {
        return repo.save(user);
    }

    @Override
    public Optional<User> findById(String id) {
        return repo.findById(id);
    }

    @Override
    public List<User> listAll() {
        return repo.findAll();
    }
}

