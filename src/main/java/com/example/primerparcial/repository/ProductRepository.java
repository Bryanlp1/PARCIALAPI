package com.example.primerparcial.repository;

import com.example.primerparcial.model.LinkedList;
import com.example.primerparcial.model.Product;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepository {

    private LinkedList list = new LinkedList();

    public void save(Product product){
        list.add(product);
    }

    public List<Product> findAll(){
        return list.getAll();
    }

    public Product findById(int id){
        return list.findById(id);
    }

    public boolean delete(int id){
        return list.delete(id);
    }

}