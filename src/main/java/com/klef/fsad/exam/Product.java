package com.klef.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name = "product_table")
public class Product 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    private String domain;

    private double price;

    // Default Constructor
    public Product() {}

    // Parameterized Constructor
    public Product(String name, String domain, double price) 
    {
        this.name = name;
        this.domain = domain;
        this.price = price;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}