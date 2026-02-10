package com.ganesh.Usermanagement.JWT;

import com.ganesh.Usermanagement.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtUtils {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private Long jwtExpiration;


    public String generateToken(User user) {
        Map<String,Object> claims = new HashMap<>();
        claims.put("UserId",user.getId());
        return Jwts.builder()
                .addClaims(claims)
                .setSubject(user.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(getSecreteKey())
                .compact();
    }



    private Key getSecreteKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }

    public Long extractUserId(String jwttoken) {

        String userIdstr =  extractCliams(jwttoken, claims -> claims.get("UserId",String.class));

        return (userIdstr != null) ? Long.parseLong(userIdstr) : null;
    }

    public String extractUsername(String jwttoken){

        return extractCliams(jwttoken,Claims :: getSubject);
    }

    private <T> T extractCliams(String jwttoken, Function<Claims,T> claimResolver){
        final Claims claims = extractAllClaims(jwttoken);

        return  claimResolver.apply(claims);
    }

    private Claims extractAllClaims(String jwttoken) {

        return Jwts.parser()
                .verifyWith((SecretKey) getSecreteKey())
                .build()
                .parseSignedClaims(jwttoken)
                .getPayload();
    }

    public boolean verifyToken(String jwttoken, User userDetails) {

        final Long userIdfromToken = extractUserId(jwttoken);
        final Long userIdfromDetails = userDetails.getId();

        return (userIdfromToken != null && userIdfromToken.equals(userIdfromDetails) && isTokenExpired(jwttoken));

    }

    private boolean isTokenExpired(String jwttoken) {

        return getTokenExpiration(jwttoken).before(new Date());
    }

    private Date getTokenExpiration(String jwttoken){

        return extractCliams(jwttoken,Claims::getExpiration);
    }
}
