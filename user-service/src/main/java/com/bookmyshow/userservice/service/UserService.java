package com.bookmyshow.userservice.service;

import com.bookmyshow.userservice.dto.AuthResponse;
import com.bookmyshow.userservice.dto.RegisterRequest;
import com.bookmyshow.userservice.entity.User;
import com.bookmyshow.userservice.exception.ApiException;
import com.bookmyshow.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public AuthResponse register(RegisterRequest request){
        log.info("Registration request for email: {}", request.getEmail());

        if(userRepository.existsByEmail(request.getEmail())){
            throw new ApiException(HttpStatus.CONFLICT, "Email already registered.");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        return
    }
}
