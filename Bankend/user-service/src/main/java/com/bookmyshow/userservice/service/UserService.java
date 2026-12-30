package com.bookmyshow.userservice.service;

import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bookmyshow.userservice.dto.AuthResponse;
import com.bookmyshow.userservice.dto.LoginRequest;
import com.bookmyshow.userservice.dto.RegisterRequest;
import com.bookmyshow.userservice.entity.User;
import com.bookmyshow.userservice.event.UserRegisteredEvent;
import com.bookmyshow.userservice.exception.ApiException;
import com.bookmyshow.userservice.repository.UserRepository;
import com.bookmyshow.userservice.security.JwtUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper; // For converting event to JSON
    private final JwtUtil jwtUtil;

    private static final String USER_REGISTERED_TOPIC = "user.registered";

    public AuthResponse register(RegisterRequest request) {
        // Implement registration logic here
        log.info("Registration request for email: {}", request.getEmail());

        if(userRepository.existsByEmail(request.getEmail())) {
            throw new ApiException(HttpStatus.CONFLICT, "Email already registered");
        }

        // User user = User.builder()
        //         .name(request.getName())
        //         .email(request.getEmail())
        //         .password(request.getPassword()) // In real applications, hash the password
        //         .build();

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword())); 

        User savedUser = userRepository.save(user);

        publishUserRegisteredEvent(savedUser);
        return mapToAuthResponse(savedUser);
    }

    public AuthResponse login(LoginRequest request) {
        // Implement login logic here
        log.info("Login attempt for email: {}", request.getEmail());

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ApiException(
                    HttpStatus.UNAUTHORIZED, "User not found"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }
        
        log.info("Login successful for email: {}", request.getEmail());
        return mapToAuthResponse(user);
    }

    private void publishUserRegisteredEvent(User user) {
        try{
            UserRegisteredEvent event = new UserRegisteredEvent();
            event.setUserId(user.getId());
            event.setName(user.getName());
            event.setEmail(user.getEmail());

            kafkaTemplate.send(USER_REGISTERED_TOPIC, objectMapper.writeValueAsString(event));
            log.info("Published user.registered event for user: {}", user.getEmail());

        }catch(Exception e){
            log.error("Failed to publish user.registered event for user: {}", user.getEmail(), e.getMessage());
        }
    }

    private AuthResponse mapToAuthResponse(User user) {
        AuthResponse response = new AuthResponse();
        response.setUserId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setAccessToken(jwtUtil.generateAccessToken(user.getEmail(), user.getId()));

        return response;

    }
    
    
}
