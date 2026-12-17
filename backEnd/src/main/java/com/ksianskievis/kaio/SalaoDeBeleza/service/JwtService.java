package com.ksianskievis.kaio.SalaoDeBeleza.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelUser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class JwtService {

    @Value("${jwt.secret.key}")
    private String key;

    public String generateToken(ModelUser user) {
        try {
            Instant tempo = Instant.now().plusSeconds(7200);
            Algorithm algorithm = Algorithm.HMAC256(key);
            return JWT
                    .create()
                    .withIssuer("SalaoDeBeleza")
                    .withExpiresAt(tempo)
                    .withSubject(user.getEmail())
                    .sign(algorithm);

        }catch (JWTCreationException e){
            throw new RuntimeException("Erro ao Criar Token",e);
        }
    }

    public String validateToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(key);
            return JWT
                    .require(algorithm)
                    .withIssuer("SalaoDeBeleza")
                    .build()
                    .verify(token)
                    .getSubject();
        }catch (JWTVerificationException e){
            return "";
        }
    }
}
