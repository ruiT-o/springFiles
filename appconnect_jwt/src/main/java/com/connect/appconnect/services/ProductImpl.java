package com.connect.appconnect.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.connect.appconnect.entities.Product;
import com.connect.appconnect.repositories.ProductRepository;

@Service
public class ProductImpl implements ProductService {

    @Autowired
    private ProductRepository repository;//le inyecta todos los metodos crud

    @Transactional(readOnly =  true)
    @Override
    public List<Product> findAll() {
    
        return (List<Product>) repository.findAll();
    }

    @Transactional(readOnly =  true)
    @Override
    public Optional<Product> findById(Long id) {
        
        return repository.findById(id);
    }   

    @Override
    @Transactional
    public Product save(Product product) {
        
        return repository.save(product);
    }

    @Transactional
    @Override
    public Optional <Product> update(Long id, Product product) {

        Optional<Product> productOptional = repository.findById(id);
        // productOptional.ifPresent(productdb -> {

        //     productdb.setName(product.getName());
        //     productdb.setDescription(product.getDescription());
        //     productdb.setPrice(product.getPrice());

        //     return repository.save(productdb);//save devuleve un producto y no un optional
        // }); 
        // return productOptional;

        //se hace con if si se quiere que se devuelva algo 

         if(productOptional.isPresent()) {

            Product productdb = productOptional.orElseThrow();// por si su valor es null

            productdb.setName(product.getName());
            productdb.setDescription(product.getDescription());
            productdb.setPrice(product.getPrice());

            return Optional.of(repository.save(productdb));//save devuleve un producto y no un optional
        }

        return productOptional; //si no esta presente solo me devuoeve el producto optional 
    }

    @Override
    @Transactional
    public Optional<Product> delete(Long id) {
        Optional<Product> productOptional = repository.findById(id);
        productOptional.ifPresent(productdb -> {

            repository.delete(productdb);

        });
        return productOptional;
    }

 

    
}
