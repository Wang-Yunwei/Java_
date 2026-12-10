package com.example.jdk21_testspringaidemo.controller.auth.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
  // 实际开发中建议从配置文件读取，且密钥长度至少 256 位
  private static final String SECRET = "your-very-long-secret-key-for-hs256-algorithm-1234567890";
  private static final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
  private static final long EXPIRATION_MS = 86400000; // 24小时

  // 生成
  public String generateToken(String username) {
    return Jwts.builder()
        .subject(username) // 主题
        .issuedAt(new Date()) // JWT创建时间
        .expiration(new Date(System.currentTimeMillis() + EXPIRATION_MS)) // 失效时间
        .signWith(KEY) // 签约
        .compact();
  }

  // 解析
  public String extractUsername(String token) {
    return Jwts.parser().verifyWith(KEY).build().parseSignedClaims(token).getPayload().getSubject();
  }
}
