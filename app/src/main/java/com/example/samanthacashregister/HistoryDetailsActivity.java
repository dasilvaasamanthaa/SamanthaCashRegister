package com.example.samanthacashregister;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

// This activity displays the details of a selected purchase.
// It shows the product name, quantity, total price, and purchase date.
public class HistoryDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // onCreate() runs when this activity is opened.
        // It loads the layout and displays the purchase information.
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history_details);

        // Connect TextViews from the XML layout.
        TextView txtProduct = findViewById(R.id.txtProduct);
        TextView txtQuantity = findViewById(R.id.txtQuantity);
        TextView txtTotal = findViewById(R.id.txtTotal);
        TextView txtDate = findViewById(R.id.txtDate);

        // Get the position of the selected purchase
        // that was sent from HistoryActivity using an Intent.
        int position = getIntent().getIntExtra("position", 0);

        // Use the position to get the correct purchase
        // from the history list.
        PurchaseHistory purchase =
                DataManager.historyList.get(position);

        // Display the product name.
        txtProduct.setText("Product: " +
                purchase.getProductName());

        // Display the quantity purchased.
        txtQuantity.setText("Quantity: " +
                purchase.getQuantity());

        // Display the total price of the purchase.
        txtTotal.setText("Total: $" +
                purchase.getTotalPrice());

        // Display the purchase date.
        txtDate.setText("Date: " +
                purchase.getPurchaseDate());
    }
}