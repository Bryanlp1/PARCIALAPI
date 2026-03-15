package com.example.primerparcial.controller;

import com.example.primerparcial.model.Product;
import com.example.primerparcial.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    
    private final ProductService service;

    public ProductController(ProductService service){
        this.service = service;
    }

    @PostMapping
    public String create(@RequestBody Product product){

        service.createProduct(product);

        return "Producto agregado";
    }

    @GetMapping
    public List<Product> getAll(){
        return service.getProducts();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable int id){
        return service.getProduct(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id){

        boolean deleted = service.deleteProduct(id);

        if(deleted){
            return "Producto eliminado";
        }

        return "Producto no encontrado";
    }

}