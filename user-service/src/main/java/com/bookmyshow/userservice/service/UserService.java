package com.bookmyshow.userservice.service;

import com.bookmyshow.userservice.dto.AuthResponse;
import com.bookmyshow.userservice.dto.LoginRequest;
import com.bookmyshow.userservice.dto.RegisterRequest;
import com.bookmyshow.userservice.entity.User;
import com.bookmyshow.userservice.event.UserRegisterEvent;
import com.bookmyshow.userservice.exception.ApiException;
import com.bookmyshow.userservice.repository.UserRepository;
import com.bookmyshow.userservice.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    private final JwtUtil jwtUtil;

    private static  final String USER_REGISTERED_TOPIC = "user.registered";

    public AuthResponse register(RegisterRequest request){
        log.info("Registration request for email: {}", request.getEmail());

        if(userRepository.existsByEmail(request.getEmail())){
            throw new ApiException(HttpStatus.CONFLICT, "Email already registered.");
        }

        User user = User.builder()
                .email(request.getEmail())
                .name(request.getName())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        User savedUser = userRepository.save(user);

        publishUserRegisterEvent(savedUser);
        return  mapToResponse(savedUser);
    }

    public  AuthResponse login(LoginRequest request){
        log.info("Login attempt for email: {}", request.getEmail());

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ApiException(
                        HttpStatus.UNAUTHORIZED, "User not found."
                ));
        if (passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid email or password.");
        }

        log.info("Login Succesfully");
        return mapToResponse(user);
    }

    private void publishUserRegisterEvent(User user){
        try {
            UserRegisterEvent event=UserRegisterEvent.builder()
                    .email(user.getEmail())
                    .name(user.getName())
                    .userId(user.getId())
                    .build();

            kafkaTemplate.send(USER_REGISTERED_TOPIC, objectMapper.writeValueAsString((event)));
            log.info("Published user.registered wvent for {}", user.getEmail());
        }catch (Exception e){
            log.error("Failed to publish user.regirtered event: {}", e.getMessage());
        }
    }

    private AuthResponse mapToResponse(User user){
        return AuthResponse.builder()
                .name(user.getName())
                .email(user.getEmail())
                .userId(user.getId())
                .accessToken(jwtUtil.generateAccessToken(user.getEmail(), user.getId()))
                .build();
    }
}

