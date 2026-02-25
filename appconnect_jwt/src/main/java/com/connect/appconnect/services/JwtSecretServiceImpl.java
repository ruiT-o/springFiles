package com.connect.appconnect.services;

import java.util.Base64;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.connect.appconnect.entities.JwtSecret;
import com.connect.appconnect.repositories.JwtSecretRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtSecretServiceImpl implements JwtSecretService {

    @Autowired
    private JwtSecretRepository repository;

    @Override
    public SecretKey getOrCreateSecretKey() {
        return repository.findById(1L)
            .map(s -> Keys.hmacShaKeyFor(
                Base64.getDecoder().decode(s.getSecretKey())
            ))
            .orElseGet(() -> {
                SecretKey key = Jwts.SIG.HS256.key().build();
                String encoded = Base64.getEncoder().encodeToString(key.getEncoded());

                JwtSecret secret = new JwtSecret();
                secret.setSecretKey(encoded);
                repository.save(secret);

                return key;
            });
    }
}