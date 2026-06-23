package com.example.samanthacashregister;

import java.util.ArrayList;

public class DataManager { // DataManager is used to store data that needs to be shared
// between different activities in the application.

    public static ArrayList<Product> products = new ArrayList<>(); // Stores all products that are in stock and available
    public static ArrayList<PurchaseHistory> historyList = new ArrayList<>(); // Stores all completed purchases.

}