package com.example.samanthacashregister;

public class Product {

    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) { //creating a product object
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { //getter method for name

        return name;
    }

    public double getPrice() { //getter method for price

        return price;
    }

    public int getQuantity() { //getter method for quantity

        return quantity;
    }

    public void setQuantity(int quantity) { //setter method for quantity for updating value for purchases and restocks
        this.quantity = quantity;
    }

    @Override
    public String toString() { //converts the product object to a string
        return name + "\n$" + price + "                         Qty: " + quantity;
    }
}