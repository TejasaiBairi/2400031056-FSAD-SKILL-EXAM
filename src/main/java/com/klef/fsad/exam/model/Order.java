package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="orders")
public class Order 
{
    @Id
    private int id;
    private String product;
    private double price;

    public Order(){}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}