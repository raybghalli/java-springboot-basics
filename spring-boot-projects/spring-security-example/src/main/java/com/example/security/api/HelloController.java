package com.example.security.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/public")
    public String sayHello() {
        return "Hello from SB security!";
    }

    @GetMapping("/admin")
    public String sayHelloAdmin(){
        return "Hello from Admin";
    }

    @GetMapping("/users")
    public String sayHelloUser(){
        return "Hello from User";
    }
}
