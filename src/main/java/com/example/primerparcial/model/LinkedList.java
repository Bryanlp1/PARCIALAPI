package com.example.primerparcial.model;

import java.util.ArrayList;
import java.util.List;

public class LinkedList {

    private Node head;

    public void add(Product product){

        Node newNode = new Node(product);

        if(head == null){
            head = newNode;
            return;
        }

        Node current = head;

        while(current.next != null){
            current = current.next;
        }

        current.next = newNode;
    }

    public List<Product> getAll(){

        List<Product> products = new ArrayList<>();

        Node current = head;

        while(current != null){
            products.add(current.data);
            current = current.next;
        }

        return products;
    }

    public Product findById(int id){

        Node current = head;

        while(current != null){

            if(current.data.getId() == id){
                return current.data;
            }

            current = current.next;
        }

        return null;
    }

    public boolean delete(int id){

        if(head == null){
            return false;
        }

        if(head.data.getId() == id){
            head = head.next;
            return true;
        }

        Node current = head;

        while(current.next != null){

            if(current.next.data.getId() == id){
                current.next = current.next.next;
                return true;
            }

            current = current.next;
        }

        return false;
    }
}