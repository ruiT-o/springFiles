package com.connect.appconnect.repositories;

import org.springframework.data.repository.CrudRepository;

import com.connect.appconnect.entities.Product;

public interface ProductRepository extends CrudRepository<Product , Long>{

}
