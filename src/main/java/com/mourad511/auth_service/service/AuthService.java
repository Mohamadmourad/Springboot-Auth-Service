package com.mourad511.auth_service.service;

import java.util.UUID;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.mourad511.auth_service.constants.AuthConstants;
import com.mourad511.auth_service.dto.auth.LoginRequest;
import com.mourad511.auth_service.dto.auth.LoginResponse;
import com.mourad511.auth_service.dto.auth.SignupRequest;
import com.mourad511.auth_service.dto.auth.SignupResponse;
import com.mourad511.auth_service.exception.EmailAlreadyExistException;
import com.mourad511.auth_service.exception.UnauthorizedException;
import com.mourad511.auth_service.exception.UserNotFoundException;
import com.mourad511.auth_service.exception.UsernameAlreadyExistException;
import com.mourad511.auth_service.module.UserEntity;
import com.mourad511.auth_service.repository.AuthJPARepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthJPARepository authJPARepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public SignupResponse signup(SignupRequest request) {
        if (authJPARepository.existsByUsername(request.getUsername())) {
            throw new UsernameAlreadyExistException("Username already exists");
        }
        if (authJPARepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistException("Email already exists");
        }

        String hashedPassword = passwordEncoder.encode(request.getPassword());

        UserEntity user = new UserEntity(
            UUID.randomUUID(), 
            request.getUsername(), 
            request.getEmail(), 
            hashedPassword
        );

        authJPARepository.save(user);

        String authToken = jwtService.generateToken(user.getId());

        return new SignupResponse(AuthConstants.MESSAGE_201, authToken);
    }

    public LoginResponse login(LoginRequest request) {
        UserEntity user = authJPARepository.findByUsernameOrEmail(request.getUsernameOrEmail(), request.getUsernameOrEmail());

        if(user == null){
            throw new UserNotFoundException("User not found");
        }
        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new UnauthorizedException("Invalid password");
        }

        String authToken = jwtService.generateToken(user.getId());

        return new LoginResponse(AuthConstants.MESSAGE_200, authToken);
    }
}
