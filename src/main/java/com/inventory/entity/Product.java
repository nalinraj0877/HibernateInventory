package com.inventory.entity;
import jakarta.persistence.*;


@Entity
@Table(name="products")
public class Product {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private int id;

    private String name;
    private String description;
    private double price;
    private int quantity;

    public Product(){}
    public Product(String n,String d,double p,int q){
        name=n; description=d; price=p; quantity=q;
    }

    // getters setters
    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}
