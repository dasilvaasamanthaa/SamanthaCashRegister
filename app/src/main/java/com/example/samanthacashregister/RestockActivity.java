package com.example.samanthacashregister;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RestockActivity extends AppCompatActivity {

    ListView listProducts;
    EditText txtAmount;
    Button btnRestock;
    Button btnCancel;
    Product selectedProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restock);

        listProducts = findViewById(R.id.listProducts);
        txtAmount = findViewById(R.id.txtAmount);
        btnRestock = findViewById(R.id.btnRestock);
        btnCancel = findViewById(R.id.btnCancel);


        ArrayAdapter<Product> adapter = // ArrayAdapter displays the product list in the ListView
                new ArrayAdapter<Product>(
                        this,
                        android.R.layout.simple_list_item_1,
                        DataManager.products
                );

        listProducts.setAdapter(adapter);   // the manager selects a product it is saved in selectedProduct.

        listProducts.setOnItemClickListener((parent, view, position, id) -> {
            selectedProduct = DataManager.products.get(position);
        });

        btnRestock.setOnClickListener(v -> {

            if (selectedProduct == null) { //checks if a product is actually selected
                Toast.makeText(this,
                        "Select a product",
                        Toast.LENGTH_SHORT).show();
            }
            else {

                int amount = //getting the restock amount
                        Integer.parseInt(
                                txtAmount.getText().toString()
                        );

                selectedProduct.setQuantity(
                        selectedProduct.getQuantity() + amount //adding the restock amount to the current quanity
                );

                adapter.notifyDataSetChanged(); // Refresh the list so the new quantity appears

                Toast.makeText(this,
                        "Restocked",
                        Toast.LENGTH_SHORT).show();
            }

            });
        btnCancel.setOnClickListener(v -> {
            finish(); //closes this activity and goes back to the previous screen
        });
    }
}