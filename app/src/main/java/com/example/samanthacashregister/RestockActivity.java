package com.example.samanthacashregister;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// RestockActivity is used by the manager to add more quantity
// to an existing product.
public class RestockActivity extends AppCompatActivity {

    ListView listProducts;
    EditText txtAmount;
    Button btnRestock;
    Button btnCancel;
    Product selectedProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // Load the restock screen.
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restock);

        // Connect XML views to Java variables.
        listProducts = findViewById(R.id.listProducts);
        txtAmount = findViewById(R.id.txtAmount);
        btnRestock = findViewById(R.id.btnRestock);
        btnCancel = findViewById(R.id.btnCancel);

        // ArrayAdapter displays the product list in the ListView.
        ArrayAdapter<Product> adapter =
                new ArrayAdapter<Product>(
                        this,
                        android.R.layout.simple_list_item_1,
                        DataManager.products
                );

        listProducts.setAdapter(adapter);

        // When the manager selects a product,
        // it is saved in selectedProduct.
        listProducts.setOnItemClickListener((parent, view, position, id) -> {
            selectedProduct = DataManager.products.get(position);
        });

        // Restock button adds the entered amount
        // to the selected product quantity.
        btnRestock.setOnClickListener(v -> {

            // Check if a product was selected.
            if (selectedProduct == null) {
                Toast.makeText(this,
                        "Select a product",
                        Toast.LENGTH_SHORT).show();
            }
            else {

                // Get the number entered by the user.
                int amount =
                        Integer.parseInt(
                                txtAmount.getText().toString()
                        );

                // Add the amount to the old stock quantity.
                selectedProduct.setQuantity(
                        selectedProduct.getQuantity() + amount
                );

                // Refresh the list so the new quantity appears.
                adapter.notifyDataSetChanged();

                Toast.makeText(this,
                        "Restocked",
                        Toast.LENGTH_SHORT).show();
            }

        });

        // Cancel button closes this activity
        // and returns to the manager screen.
        btnCancel.setOnClickListener(v -> {
            finish();
        });
    }
}