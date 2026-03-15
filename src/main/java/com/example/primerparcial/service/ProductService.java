package com.example.primerparcial.service;

import com.example.primerparcial.model.Product;
import com.example.primerparcial.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    public void createProduct(Product product){
        repository.save(product);
    }

    public List<Product> getProducts(){
        return repository.findAll();
    }

    public Product getProduct(int id){
        return repository.findById(id);
    }

    public boolean deleteProduct(int id){
        return repository.delete(id);
    }

}