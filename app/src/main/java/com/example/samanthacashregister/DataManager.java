package com.example.samanthacashregister;

import java.util.ArrayList;

// DataManager is used to share data between activities.
// I used this class so MainActivity, HistoryActivity,
// HistoryDetailsActivity and RestockActivity can all
// access the same products and purchase history.
public class DataManager {

    // Stores all products in the cash register.
    // This list is displayed in MainActivity and
    // updated in RestockActivity.
    public static ArrayList<Product> products = new ArrayList<>();

    // Stores all completed purchases.
    // This list is displayed in HistoryActivity
    // using a RecyclerView.
    public static ArrayList<PurchaseHistory> historyList = new ArrayList<>();

}