package com.connect.appconnect.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.connect.appconnect.entities.Role;
import com.connect.appconnect.entities.User;
import com.connect.appconnect.repositories.RoleRepository;
import com.connect.appconnect.repositories.UserRepository;


@Service
public class UserImpl  implements UserService{

    @Autowired
    private UserRepository repository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)   
    @Override
    public List<User> findAll() {
        
        return (List<User>) repository.findAll();
    }

    @Transactional
    @Override
    public User save(User user) {
        // para cada tregistro asi sea admin todos son user  
        //requisito de nivel de accseso basico roleuser
        System.out.println("¿Es admin según el JSON?: " + user.isAdmin());

        Optional<Role> optionalRoleUser = roleRepository.findByName("ROLE_USER");
        List<Role> roles = new ArrayList<>();

        optionalRoleUser.ifPresent(role -> roles.add(role));//añade el rol a la lista de roles

        if(user.isAdmin()){ //is admin es igual a getadmin por que es el atributo de user en la entidad 
            System.out.println("¡Entró al IF de ADMIN!"); // <--- Debug
            Optional<Role> optionalRoleAdmin = roleRepository.findByName("ROLE_ADMIN");
            optionalRoleAdmin.ifPresent(role -> roles.add(role));
        }

        user.setRoles(roles); //aqui se le asigna todos los tipos de roles que puede tener el usuario ya vistos antes
        //encriptando
        String passwordEncoded = passwordEncoder.encode(user.getPassword());  //se encripta la contraseña
        user.setPassword(passwordEncoded);//se pasa la contraseña ya encriptada
        //user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);// loq ue retorna es a la base de datos el usuario modificado 
    }

    //para anotacion personalizda 
    @Override
    public boolean existsByUserName(String username) {
        // TODO Auto-generated method stub
        return repository.existsByUserName(username); 
    }


    
}
