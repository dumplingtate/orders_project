package org.example.project.service;

import lombok.RequiredArgsConstructor;
import org.example.project.entity.RefreshToken;
import org.example.project.entity.User;
import org.example.project.repository.RefreshTokenRepository;
import org.example.project.web.dto.JwtRequest;
import org.example.project.web.dto.JwtResponse;
import org.example.project.web.security.JwtTokenService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtTokenService jwtTokenService;
    private final RefreshTokenRepository refreshTokenRepository;


    public JwtResponse login(JwtRequest jwtRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(jwtRequest.getUsername(), jwtRequest.getPassword())
        );

        User user = userService.getByUsername(jwtRequest.getUsername()); //так как на вход идет запрос, то ищем через UserService

        String accessToken = jwtTokenService.generateAccessToken(user.getId(), user.getUsername());
        String refreshToken = jwtTokenService.generateRefreshToken(user.getId(), user.getUsername());

        RefreshToken tokenEntity = new RefreshToken(null, user.getId(), refreshToken, jwtTokenService.getRefreshExpiry());
        refreshTokenRepository.save(tokenEntity);

        return new JwtResponse(user.getId(), user.getUsername(), accessToken, null); // в JSON refreshToken не идет! он в куки!!
    }

    public JwtResponse refresh(String oldRefreshToken) {
        if (!jwtTokenService.isValid(oldRefreshToken)) { //добавить метод в JwtService
            throw new AccessDeniedException("Invalid token");
        } //проверка валидности

        RefreshToken stored = refreshTokenRepository.findByToken(oldRefreshToken)
                .orElseThrow(() -> new AccessDeniedException("Token not found")); //проверка на наличие в БД

        Long userId = jwtTokenService.extractUserId(oldRefreshToken);// на вход идет токен, приходится искать через него
        String username = jwtTokenService.extractUsername(oldRefreshToken); // на вход идет токен, приходится искать через него

        String newAccessToken = jwtTokenService.generateAccessToken(userId, username);
        String newRefreshToken = jwtTokenService.generateRefreshToken(userId, username);

        stored.setToken(newRefreshToken);
        stored.setExpiresAt(jwtTokenService.getRefreshExpiry());
        refreshTokenRepository.save(stored);

        return new JwtResponse(userId, username, newAccessToken, null);// в JSON refreshToken не идет! он в куки!!
    }

    public void logout(String refreshToken) {
        refreshTokenRepository.deleteByToken(refreshToken);
    }

}
