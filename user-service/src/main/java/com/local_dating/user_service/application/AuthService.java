package com.local_dating.user_service.application;

import com.local_dating.user_service.presentation.dto.LoginRequestDto;
import com.local_dating.user_service.presentation.dto.TokenResponseDto;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

/** 자체 인증 모드에서 예제 계정을 검증하고 Access Token을 발급하는 유스케이스. */
@Service
@ConditionalOnProperty(name = "app.auth.mode", havingValue = "self")
public class AuthService {
    private static final long ACCESS_TOKEN_TTL_SECONDS = 900;

    private final AuthenticationManager authenticationManager;
    private final JwtEncoder encoder;
    private final String issuer;
    private final String audience;

    public AuthService(AuthenticationManager authenticationManager, JwtEncoder encoder,
                       @Value("${app.auth.issuer}") String issuer,
                       @Value("${app.auth.audience}") String audience) {
        this.authenticationManager = authenticationManager;
        this.encoder = encoder;
        this.issuer = issuer;
        this.audience = audience;
    }

    public TokenResponseDto login(LoginRequestDto request) {
        // BCrypt의 입력 길이 제한을 확인하고 인증 성공 후에만 토큰을 발급한다.
        if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new BadCredentialsException("Invalid credentials");
        }
        var auth = authenticationManager.authenticate(UsernamePasswordAuthenticationToken.unauthenticated(request.username(), request.password()));
        Instant now = Instant.now();
        // 예제 권한이다. 회원 DB를 도입하면 회원 ID 및 실제 권한 정책을 사용한다.
        var claims = JwtClaimsSet.builder().issuer(issuer).subject(auth.getName())
                .audience(List.of(audience)).issuedAt(now).expiresAt(now.plusSeconds(ACCESS_TOKEN_TTL_SECONDS))
                .claim("roles", List.of("USER")).claim("scope", "notes.read notes.write").build();
        String token = encoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
        return new TokenResponseDto(token, "Bearer", ACCESS_TOKEN_TTL_SECONDS);
    }
}
