package com.connect.appconnect.services;

import javax.crypto.SecretKey;

public interface JwtSecretService {
    SecretKey getOrCreateSecretKey();
}