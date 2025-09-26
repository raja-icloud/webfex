package com.example.webfex.controllers;

import org.springframework.web.bind.annotation.RestController;

import lombok.Data;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import org.springframework.web.bind.annotation.GetMapping;

@Data
class User {
    private String username;
    private String password;
}

@RestController
public class TestController {
    
    @GetMapping("mono")
    public Mono<?> getMsg() {
        User user = new User();
        user.setUsername("user1");
        user.setPassword("password1");

        Mono<User> monoUser = Mono.just(user);
        monoUser.subscribe(u -> System.out.println("User: " + u.getUsername()));


        Mono<User> clone = monoUser.map(u -> {
            User newUser = new User();
            newUser.setUsername(u.getUsername());
            newUser.setPassword(u.getPassword());
            return newUser;
        });
        return clone;
    }

    @GetMapping("flux")
    public Flux<?> getFlux() {
        Flux<User> userFlux = Flux.range(1, 10)
                .map( i -> {
                    User user = new User();
                    user.setUsername("user" + i);
                    user.setPassword("password" + i);
                    return user;
                });
        userFlux.filter(user -> user.getUsername().equals("user5"))
                .subscribe(user -> System.out.println("Filtered User: " + user.getUsername()));
        // find a users named with user5 then add into Mono variable
        Mono<User> userMono = userFlux.filter(user -> user.getUsername().equals("user5")).next();
        userMono.subscribe(user -> System.out.println("Filtered User: " + user.getUsername()));
        return userFlux;
    }
    
    
}
