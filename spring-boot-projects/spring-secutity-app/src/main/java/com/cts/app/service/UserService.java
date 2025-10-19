package com.cts.app.service;

import com.cts.app.dto.AuthRequestDto;
import com.cts.app.dto.AuthResponseDto;
import com.cts.app.dto.UserDto;
import com.cts.app.model.UserEntity;
import com.cts.app.repository.UserRepository;
import com.cts.app.security.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    private final PasswordEncoder passwordEncoder;
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;
    private UserRepository userRepo;

    public UserService(UserRepository userRepo, PasswordEncoder passwordEncoder, UserDetailsService userDetailsService, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponseDto createUser(@RequestBody UserDto userDto){
        UserEntity user = new UserEntity();
        user.setUsername(userDto.username());
        user.setPassword(passwordEncoder.encode(userDto.password()));
        user.setRole(userDto.role());
        var savedUser = userRepo.save(user);
        return new AuthResponseDto("User Created",savedUser.getUsername(),"");

    }

    public AuthResponseDto authenticateUser(AuthRequestDto credentials) {
        UserDetails user = userDetailsService.loadUserByUsername(credentials.username());

        if(passwordEncoder.matches(credentials.password(),user.getPassword())){

            String token = jwtUtil.generateToken(user.getUsername());

            return new AuthResponseDto("Authenticated",user.getUsername(),token);
        }
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid Credentials");

    }
}
