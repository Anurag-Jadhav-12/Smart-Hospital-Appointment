package com.hack.platform.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
  private final Key key;
  private final int expiryMinutes;

  public JwtService(@Value("${app.jwt.secret}") String secret,
                    @Value("${app.jwt.expiryMinutes}") int expiryMinutes) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    this.expiryMinutes = expiryMinutes;
  }

  public String generateToken(String subjectEmail) {
    Instant now = Instant.now();
    Instant exp = now.plus(expiryMinutes, ChronoUnit.MINUTES);

    return Jwts.builder()
      .subject(subjectEmail)
      .issuedAt(Date.from(now))
      .expiration(Date.from(exp))
      .signWith(key)
      .compact();
  }

  public String validateAndGetSubject(String token) {
    return Jwts.parser()
      .verifyWith((javax.crypto.SecretKey) key)
      .build()
      .parseSignedClaims(token)
      .getPayload()
      .getSubject();
  }
}