package com.cts.app.api;

import com.cts.app.dto.AuthRequestDto;
import com.cts.app.dto.AuthResponseDto;
import com.cts.app.dto.UserDto;
import com.cts.app.model.UserEntity;
import com.cts.app.repository.UserRepository;
import com.cts.app.security.JwtUtil;
import com.cts.app.security.UserDetailsServiceImpl;
import com.cts.app.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }



    @PostMapping
    public AuthResponseDto createUser(@RequestBody UserDto userDto){
        return userService.createUser(userDto);

    }

    @PostMapping("/authenticate")
    public AuthResponseDto authenticateUser(@RequestBody AuthRequestDto credentials){
        return userService.authenticateUser(credentials);
    }




    // Login


}
