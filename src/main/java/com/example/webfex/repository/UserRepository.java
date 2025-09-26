package com.example.webfex.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import com.example.webfex.entity.User;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserRepository extends ReactiveCrudRepository<User, Long> {
    Mono<User> findByEmail(String email);
    Flux<User> findByName(String name);
}
