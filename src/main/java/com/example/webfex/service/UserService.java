package com.example.webfex.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.webfex.entity.User;
import com.example.webfex.repository.UserRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    // Get all users
    @Cacheable("users")
    public Flux<User> getAllUsers() {
        return userRepository.findAll();
    }

    // create user
    public Mono<User> createUser(User user) {
        return userRepository.save(user);
    }

    // update user
    public Mono<User> updateUser(User user) {
        return userRepository.findById(user.getId())
                .flatMap(existingUser -> {
                    existingUser.setName(user.getName());
                    existingUser.setEmail(user.getEmail());
                    return userRepository.save(existingUser);
                });
    }

    // delete user
    public Mono<Void> deleteUser(Long id) {
        return userRepository.deleteById(id);
    }

}
