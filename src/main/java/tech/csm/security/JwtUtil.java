package tech.csm.security;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import tech.csm.util.SecurityConstants;

import javax.crypto.SecretKey;

@Component
public class JwtUtil {

    private static final long JWT_EXPIRATION_MS = 30 * 60 * 1000;

    // 256-bit key required for HS256
    private static final SecretKey SECRET_KEY =
            Keys.hmacShaKeyFor(
                    "employee-project-management-secure-jwt-key-256bit"
                            .getBytes()
            );

    public String generateToken(String username, String role) {

        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + JWT_EXPIRATION_MS);

        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256)
                .compact();
    }




    public boolean isTokenValid(String token) {
        try {
            getAllClaims(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public String extractUsername(String token) {
        return getAllClaims(token).getSubject();
    }
    public String extractRole(String token) {
        return getAllClaims(token).get(SecurityConstants.ROLE_CLAIM, String.class);
    }


    private Claims getAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
