package com.connect.appconnect.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.connect.appconnect.entities.User;
import com.connect.appconnect.repositories.UserRepository;

//se configura en el springsecurityconfig
@Service
public class JpaUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository repository;

    //la request viene de postamn react angular,etc
    @Transactional(readOnly = true)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       
        Optional<User> useroptional = repository.findByUsername(username);
        //DE AQUI  SALE EL AUTHORITIES
        //DE AQUI  SALE EL AUTHORITIES
        //DE AQUI  SALE EL AUTHORITIES
        //DE AQUI  SALE EL AUTHORITIES
        if(useroptional.isEmpty()){

            throw new UsernameNotFoundException(String
                .format("Useranem %s no existe en el sistema", username)); 
        }
        User user = useroptional.orElseThrow();
        //convertir los roles de entity a una lista
        List<GrantedAuthority> authorities = user.getRoles().stream()
        .map(role -> new SimpleGrantedAuthority(role.getName()))
        .collect(Collectors.toList());

        //este User es de spring security 
        return new org.springframework.security.core.userdetails.
        User(user.getUsername(),
        user.getPassword(),//esta contrasela se encripta y se comparra con la de la base de datos
        user.isEnable(),
        true,
        true,
        true,
        authorities); 
    


    }


    
}
