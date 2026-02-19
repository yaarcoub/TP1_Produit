package com.FirstStart.FirstStart.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity


public class Produit {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long Id ;

    private  String name;

    private  double price ;

    public Produit() {
    }

    public Produit(String Nom){
        this.name = Nom ;
    }


    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
