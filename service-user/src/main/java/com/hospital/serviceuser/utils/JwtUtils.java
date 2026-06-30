package com.hospital.serviceuser.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component  // 交给Spring管理，其他地方可以直接@Autowired注入
public class JwtUtils {

    // 从配置文件读取密钥（后面在application.yml里配）
    @Value("${jwt.secret:abcdefghijklmnopqrstuvwxyz1234567890}")
    private String secret;

    // 从配置文件读取过期时间（毫秒）
    @Value("${jwt.expiration:7200000}")  // 默认2小时
    private Long expiration;

    /**
     * 生成JWT令牌
     * @param username 用户名（存进令牌里，后续解析出来就知道是谁）
     */
    public String generateToken(String username) {
        // 把字符串密钥转为加密专用的Key对象
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        return Jwts.builder()
                .subject(username)                      // 令牌存放的用户名
                .issuedAt(new Date())                  // 签发时间
                .expiration(new Date(System.currentTimeMillis() + expiration)) // 过期时间
                .signWith(key)                         // 用密钥签名
                .compact();                            // 压缩成字符串
    }

    /**
     * 解析JWT令牌，提取用户名
     * @param token 令牌字符串
     * @return 用户名，如果解析失败（过期或伪造）返回null
     */
    public String parseToken(String token) {
        try {
            SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
            Claims claims = Jwts.parser()
                    .verifyWith(key)           // 校验签名是否正确
                    .build()
                    .parseSignedClaims(token) // 解析
                    .getPayload();
            return claims.getSubject();       // 返回存放的用户名
        } catch (Exception e) {
            // 令牌过期或被篡改，打印日志但不抛异常，返回null
            System.out.println("令牌解析失败: " + e.getMessage());
            return null;
        }
    }
}