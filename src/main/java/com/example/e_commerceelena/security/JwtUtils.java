package com.example.e_commerceelena.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;


@Component
public class JwtUtils {

    private String jwtSecret = "ecommerceElenaRestApiSavarjishostvisSheqmniliGasaghebiTokenistvis64chars";
    private final Key key = Keys.hmacShaKeyFor(jwtSecret.getBytes());

    //dro
    private int accessTokensMs = 900000; //15 tsuti
    private long refreshTokensMs = 604800000; //7 dghe

    //access tokenis generatsia
    public String generateAccessToken(String email){
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(new Date().getTime() + accessTokensMs))
                .signWith(key)
                .compact();
    }

    //refresh Tokenis generatsia sesiis ganaxlebistvis
    public String generateRefreshToken(String email){
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date((new Date()).getTime() + refreshTokensMs))
                .signWith(key)
                .compact();
    }

    public String getUsernameFromToken(String token){
        return Jwts.parserBuilder().setSigningKey(key).build()
                .parseClaimsJws(token).getBody().getSubject();
    }

    public boolean validateJwtToken(String authToken){
        try{
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(authToken);
            return true;
        }catch (ExpiredJwtException e){
            System.out.println("Token is expired: " + e.getMessage());
        }catch (Exception e){
            System.out.println("JWT Validation Error: " + e.getMessage());
        }
        return false;
    }

}
