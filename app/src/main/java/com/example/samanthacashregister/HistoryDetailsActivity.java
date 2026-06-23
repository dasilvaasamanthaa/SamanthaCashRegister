package com.example.samanthacashregister;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HistoryDetailsActivity extends AppCompatActivity { // onCreate() runs when this activity is opened.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history_details);
// Connecting the TextViews from the XML layout.
        TextView txtProduct = findViewById(R.id.txtProduct);
        TextView txtQuantity = findViewById(R.id.txtQuantity);
        TextView txtTotal = findViewById(R.id.txtTotal);
        TextView txtDate = findViewById(R.id.txtDate);

        int position = getIntent().getIntExtra("position", 0); // Get the position of the selected purchase

        PurchaseHistory purchase = DataManager.historyList.get(position); // Use the position to get the correct purchase

        txtProduct.setText("Product: " + // Display the product name
                purchase.getProductName());

        txtQuantity.setText("Quantity: " + // Display the quantity purchased
                purchase.getQuantity());

        txtTotal.setText("Total: $" + // Display the total price of the purchase
                purchase.getTotalPrice());

        txtDate.setText("Date: " + // Display the purchase date
                purchase.getPurchaseDate());
    }
}