package com.connect.appconnect.validation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.connect.appconnect.services.UserService;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

@Component
public class ExistsByUserNameValidation implements ConstraintValidator <ExistsByUserName, String> {

    @Autowired
    private UserService service;

    @Override
    public boolean isValid(String username, ConstraintValidatorContext context) {
        // Si por alguna razón el servicio no se inyectó, 
    // evitamos que la app explote y dejamos que la DB maneje el error
        if (service == null) {
        return true; 
    }
        return !service.existsByUserName(username);  
    }

}
