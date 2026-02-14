package com.connect.appconnect.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.connect.appconnect.entities.User;
import com.connect.appconnect.services.UserService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;


@CrossOrigin(origins="http://localhost:4200") 
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService service;

    @GetMapping
    public List <User> list(){

        return service.findAll();  
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping//en "?" iba Map //esto es privado solo para usuario autorizado
    public ResponseEntity<?> create(@Valid @RequestBody User user, BindingResult result){
        /* valid valida las anotacione size notblanketc
            requestbody todma el json y lo convierte en objeto java
            bindingresult enculeve el resultado
        
        */
        if (result.hasFieldErrors()) {
            return validation(result); 
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(user));

    } 

    //metodos de validacion se pueden importar desde otra clase y demas
    private ResponseEntity<?> validation(BindingResult result) {// dentro del "?" puede ir Map<String, String> por que es repsonse entity es eso  un ma´p
        Map<String, String> errors = new HashMap<>();
        result.getFieldErrors().forEach(err ->{
            errors.put(err.getField(), "El campoooooo: " + err.getField() +" "+ err.getDefaultMessage());
        });
        //return ResponseEntity.badRequest().body(errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    @PostMapping("/registrer")//eston solo es para users y se reutiliza codigo
    public ResponseEntity<?> Registrer(@Valid @RequestBody User user, BindingResult result){
        user.setAdmin(false);
        return create(user, result);
        //aunque en post se ponga "admin" solo crear user
    } 
}
 




