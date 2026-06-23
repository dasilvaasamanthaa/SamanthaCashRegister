package com.example.samanthacashregister;

// Product class represents one product in the cash register.
// Each product has a name, price, and quantity in stock.
public class Product {

    // Private variables store the product information.
    // They are private to protect the data from being changed directly.
    private String name;
    private double price;
    private int quantity;

    // Constructor is used to create a Product object.
    // It initializes the name, price, and quantity values.
    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Returns the product name.
    public String getName() {

        return name;
    }

    // Returns the product price.
    public double getPrice() {

        return price;
    }

    // Returns the current quantity in stock.
    public int getQuantity() {

        return quantity;
    }

    // Updates the quantity value.
    // Used when products are purchased or restocked.
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override

    // Converts the Product object into a String.
    // ArrayAdapter automatically calls this method
    // when displaying products in the ListView.
    public String toString() {
        return name + "\n$" + price + "                         Qty: " + quantity;
    }
}