package com.listes.bookme.auth.service;


import com.listes.bookme.auth.dto.LoginRequest;
import com.listes.bookme.auth.dto.RegisterRequest;
import com.listes.bookme.auth.entity.USER_ROLE;
import com.listes.bookme.auth.entity.User;
import com.listes.bookme.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder encoder;


    public String register(String  username, String email, String password) {
    User user = User.builder()
            .username(username)
            .email(email)
            .password(encoder.encode(password))
            .role(USER_ROLE.USER)
            .build();

    userRepository.save(user);
    return jwtService.generateToken(user);
    }

    public String login(String  email, String password) {
        User user = userRepository.findByEmail((email))
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtService.generateToken(user);


    }

}
