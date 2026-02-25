package com.connect.appconnect.security;

import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;
import com.connect.appconnect.services.JwtSecretService;

@Component
public class TokenJwtConfig {

    public static SecretKey SECRET_KEY;

    public static final String PREFIX_TOKEN = "Bearer ";
    public static final String HEADER_AUTHORIZATION = "Authorization";
    public static final String CONTENT_TYPE = "application/json";

    //@Autowired
    public TokenJwtConfig(JwtSecretService jwtSecretService) {
        SECRET_KEY = jwtSecretService.getOrCreateSecretKey();
    }
}