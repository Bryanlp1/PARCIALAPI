package com.example.primerparcial.model;

public class Node {

    public Product data;
    public Node next;

    public Node(Product data){
        this.data = data;
        this.next = null;
    }
}