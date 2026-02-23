package com.kodnest.SpringBootJWT.controller;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.SecretKey;
import java.util.Date;

@RestController
@RequestMapping("/api")
public class JWTController {

    private final SecretKey SINGING_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS512);

    @GetMapping("/generate-token")
    public String generateToken(@RequestParam String username,
                                @RequestParam String role, HttpServletResponse response) {
        String token = Jwts.builder() // We are creating a variable called token and then creating the token
                .setSubject(username) // It will srt the subject of JWT Token as username (Subject = Identity of user)
                .claim("role", role) // This is the extra data JWT payload --> Storing role inside token
                .setIssuedAt(new Date()) // Set creation time of token
                .setExpiration(new Date(System.currentTimeMillis() + 3600000)) // Giving expiry time of Token. Token valid for 1 Hour
                .signWith(SINGING_KEY) // sign the token using SINGING_KEY created above
                .compact(); // to convert the token into string


        Cookie cookie = new Cookie("authToken", token); // Creating the cookie
        cookie.setHttpOnly(true); // JavaScript cannot access this cookie
        cookie.setPath("/"); // Client can send cookie
        cookie.setMaxAge(600); // When cookie will expire

        response.addCookie(cookie); // Send cookie to user

//        return "Token generated successfully: " + token;

        return "JWT Stored inside cookie";
    }
}
