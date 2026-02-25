package com.connect.appconnect.controllers;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.connect.appconnect.entities.Product;
import com.connect.appconnect.services.ProductService;

import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

 
@CrossOrigin(origins="http://localhost:5173") 
@RestController
@RequestMapping("api/products")
public class ProductController {

    @Autowired
    private ProductService service;// y product service ya tiene inyectado el crud repository

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<Product> List(){  
        //muestra todos con elrequest mapping

        return service.findAll(); 
    }

    @GetMapping("/{id}")//con {} es el path variable
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity <?> view (@PathVariable Long id) { 

        Optional <Product> productOptional = service.findById(id);
        // return service.findById(id) //esto es si el product optional
        //     .map(product -> ResponseEntity.ok(product)) // Si existe, conviértelo a OK 200
        //     .orElseGet(() -> ResponseEntity.notFound().build()); // Si no, construye el 404
        
            if (productOptional.isPresent()){
            return ResponseEntity.ok(productOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    // @GetMapping("/{id}")
    // public ResponseEntity<?> view(@PathVariable Long id) {
    //     try {
    //         return service.findById(id)
    //                 .map(product -> ResponseEntity.ok(product))
    //                 .orElseGet(() -> ResponseEntity.notFound().build());
    //     } catch (Exception e) { 
    //         // Si la base de datos falla, devolvemos un 500 con un mensaje útil
    //         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
    //                              .body("Error al conectar con la base de datos: " + e.getMessage());
    //     }
    // }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping //el request boduy recolecta los datos del json 
    public ResponseEntity <?> create(@Valid @RequestBody Product product, BindingResult result) {
        if (result.hasFieldErrors()) {
            return validation(result); 
        }
        Product productNew = service.save(product);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(productNew);//dentro de body service.save(product)
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}") //ResponseEntity<Product> eso era valido pero se pone generico
    public ResponseEntity<?> update(@Valid @RequestBody Product product, BindingResult result,@PathVariable Long id){ //valid valida los detalles de los atributos de las entidades el max min, blank, etc. y 
    // requestbody es para recibirpedir  datos user o angular, binding result te dice los errors que pudo haber en los parametros con el max min etc te dice si no cumplen las caracterizticas establecidas
        if (result.hasFieldErrors()) { //hasfield errors son metodos del bindingresult y es booleano
            return validation(result); 
        }
        
        Optional<Product> productOptional = service.update(id, product);
        if(productOptional.isPresent()){ 
            return ResponseEntity.status(HttpStatus. CREATED).body(productOptional.orElseThrow());//body(service.update(id, product).get());
        //manejandolo como optional y no con get()
        }
        return ResponseEntity.notFound().build();

    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity <? > delete(@PathVariable Long id){
        //aqui es optional product y no product como tal por eso el generico y lo mismo por si hay dos tipos o mas datos difrentes que devolver
        Optional<Product> productOptional = service.delete(id);
        if (productOptional. isPresent()) {
            
            return ResponseEntity. ok(productOptional. orElseThrow() );
        }
        
        return ResponseEntity.notFound() .build();
       
    }   
    
    private ResponseEntity<?> validation(BindingResult result) {// dentro del "?" puede ir Map<String, String> por que es repsonse entity es eso  un ma´p
        Map<String, String> errors = new HashMap<>();
        result.getFieldErrors().forEach(err ->{
            errors.put(err.getField(), "El campoooooo: " + err.getField() +" "+ err.getDefaultMessage());
        });
        //return ResponseEntity.badRequest().body(errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}
 