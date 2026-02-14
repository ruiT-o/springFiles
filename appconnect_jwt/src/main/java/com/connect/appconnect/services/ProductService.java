package com.connect.appconnect.services;

import java.util.List;
import java.util.Optional;

import com.connect.appconnect.entities.Product;

public interface ProductService { //son interfaces por que si un dia crea una interfaz similar con los mismos metodos o un metodo adicional solo cambio asi si queiro hacer pruebas  

    List<Product> findAll();

    Optional<Product> findById (Long id);

    Product save(Product product);

    Optional <Product> update(Long id, Product product);

    Optional <Product> delete(Long id);
}
