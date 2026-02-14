package com.connect.appconnect.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.connect.appconnect.entities.User;

public interface UserRepository extends CrudRepository<User, Long>{

    //esto es la crear la anotacion personalizada 
    //username en minusculas
    @Query("SELECT count(u) > 0 FROM User u WHERE u.username = :username")//esto es por que cree mal el metodo por qu esta en mayusculaByUserName
    boolean existsByUserName(@Param("username") String username);

    Optional<User> findByUsername(String username); //peronalizdo y ya me crea el sql por eso el metodo comienza con findBy y el paramatero tal y como se escribe en el entity
}
