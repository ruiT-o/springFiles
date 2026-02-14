package com.connect.appconnect.services;

import java.util.List;

import com.connect.appconnect.entities.User;

public interface UserService {
    
    List <User> findAll();

    User save (User user);

    //para anotacion personalizada
    boolean existsByUserName(String username);
}
