package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    private static final String SECRET_KEY = "trae-demo-secret-key-2024";
    private static final long TOKEN_EXPIRATION = 86400000;

    @Autowired
    private UserMapper userMapper;

    @PostConstruct
    public void init() {
        log.info("UserService初始化完成");
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        String username = request.getUsername();
        String password = request.getPassword();

        log.info("用户登录请求: username={}", username);

        User user = userMapper.selectOne(
                new QueryWrapper<User>().eq("username", username)
        );
        
        if (user == null) {
            log.warn("用户不存在: username={}", username);
            throw new RuntimeException("用户名或密码错误");
        }

        if (!user.getPassword().equals(password)) {
            log.warn("密码错误: username={}", username);
            throw new RuntimeException("用户名或密码错误");
        }

        if (user.getStatus() != 1) {
            log.warn("用户已被禁用: username={}", username);
            throw new RuntimeException("用户已被禁用");
        }

        String token = generateToken(user);

        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setUsername(user.getUsername());
        response.setRealName(user.getRealName());
        response.setLoginTime(java.time.LocalDateTime.now());
        response.setExpiresIn(TOKEN_EXPIRATION / 1000);

        log.info("用户登录成功: username={}", username);
        return response;
    }

    @Override
    public boolean validateToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(SECRET_KEY)
                    .parseClaimsJws(token)
                    .getBody();
            return !claims.getExpiration().before(new Date());
        } catch (Exception e) {
            log.warn("Token验证失败: {}", e.getMessage());
            return false;
        }
    }

    @Override
    public String getUsernameFromToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(SECRET_KEY)
                    .parseClaimsJws(token)
                    .getBody();
            return claims.getSubject();
        } catch (Exception e) {
            log.warn("从Token获取用户名失败: {}", e.getMessage());
            return null;
        }
    }

    private String generateToken(User user) {
        Date now = new Date();
        Date expiration = new Date(now.getTime() + TOKEN_EXPIRATION);

        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("realName", user.getRealName());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(user.getUsername())
                .setIssuedAt(now)
                .setExpiration(expiration)
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }
}
