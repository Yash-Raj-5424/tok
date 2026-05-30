package com.chat.tok.auth;

import com.chat.tok.domain.dto.LoginRequest;
import com.chat.tok.domain.dto.RegisterRequest;
import com.chat.tok.domain.entity.User;
import com.chat.tok.exception.UserNotFoundException;
import com.chat.tok.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(RegisterRequest req){

        if(userRepository.existsByEmail(req.email())){
            throw new RuntimeException("Email already exists");
        }

        userRepository.save(
                User.builder()
                        .username(req.username())
                        .email(req.email())
                        .password(passwordEncoder.encode(req.password()))
                        .build()
        );
    }

    public String login(LoginRequest req){
        User user = userRepository.findByEmail(req.email())
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + req.email()));

        if(!passwordEncoder.matches(req.password(), user.getPassword())){
            throw new RuntimeException("Invalid password");
        }

        return user.getId().toString();
    }
}
