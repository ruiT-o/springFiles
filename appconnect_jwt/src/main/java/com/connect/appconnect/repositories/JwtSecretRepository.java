package com.connect.appconnect.repositories; // ajusta el paquete

import org.springframework.data.jpa.repository.JpaRepository;
import com.connect.appconnect.entities.JwtSecret;

public interface JwtSecretRepository extends JpaRepository<JwtSecret, Long> {
}