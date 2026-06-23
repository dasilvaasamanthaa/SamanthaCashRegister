package com.example.samanthacashregister;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Date;

public class MainActivity extends AppCompatActivity { //main cash register screen

    ListView listProducts;
    TextView txtProduct;
    TextView txtQuantity;
    TextView txtTotal;

    ArrayList<Product> products;// This list stores the products shown in the ListView.

    ArrayAdapter<Product> adapter; // The ArrayAdapter connects the product list to the ListView.

    Product selectedProduct; // selectedProduct stores the product the user clicked.
    String quantity = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Connecting XML views
        txtProduct = findViewById(R.id.txtProduct);
        txtQuantity = findViewById(R.id.txtQuantity);
        txtTotal = findViewById(R.id.txtTotal);
        listProducts = findViewById(R.id.listProducts);

        if (DataManager.products.isEmpty()) {
         //adding the products
            DataManager.products.add(new Product("KitKat", 2.49, 20));
            DataManager.products.add(new Product("Aero", 2.29, 18));
            DataManager.products.add(new Product("Reese's Cups", 2.79, 15));
            DataManager.products.add(new Product("Skittles", 2.99, 12));
            DataManager.products.add(new Product("Doritos", 4.49, 10));
            DataManager.products.add(new Product("Lays Chips", 3.99, 14));
            DataManager.products.add(new Product("Coca-Cola", 2.49, 25));
            DataManager.products.add(new Product("Pepsi", 2.49, 22));
            DataManager.products.add(new Product("Sprite", 2.39, 20));
            DataManager.products.add(new Product("Red Bull", 4.29, 8));
            DataManager.products.add(new Product("Gatorade", 3.49, 16));
            DataManager.products.add(new Product("Nestle Water", 1.49, 30));
        }

        products = DataManager.products; //Use the shared product list from DataManager

        adapter = new ArrayAdapter<>(this, //ArrayAdapter is used to display the product objects
                android.R.layout.simple_list_item_1,
                products);

        listProducts.setAdapter(adapter);  // Attaching the adapter to the ListView

        listProducts.setOnItemClickListener((parent, view, position, id) -> {

            selectedProduct = products.get(position);
            txtProduct.setText(selectedProduct.getName());

            calculateTotal();  // Recalculating the total of the products
        });
     //number buttons add the said number to the quantity
        findViewById(R.id.btn1).setOnClickListener(v -> addNumber("1"));
        findViewById(R.id.btn2).setOnClickListener(v -> addNumber("2"));
        findViewById(R.id.btn3).setOnClickListener(v -> addNumber("3"));
        findViewById(R.id.btn4).setOnClickListener(v -> addNumber("4"));
        findViewById(R.id.btn5).setOnClickListener(v -> addNumber("5"));
        findViewById(R.id.btn6).setOnClickListener(v -> addNumber("6"));
        findViewById(R.id.btn7).setOnClickListener(v -> addNumber("7"));
        findViewById(R.id.btn8).setOnClickListener(v -> addNumber("8"));
        findViewById(R.id.btn9).setOnClickListener(v -> addNumber("9"));
        findViewById(R.id.btn0).setOnClickListener(v -> addNumber("0"));

        findViewById(R.id.btnClear).setOnClickListener(v -> { //clearing previously entered product and quantity

            quantity = "";
            txtQuantity.setText("Quantity: 0");
            txtTotal.setText("Total: $0.00");

        });

        findViewById(R.id.btnBuy).setOnClickListener(v -> { //completes the purchase

            if (selectedProduct == null || quantity.equals("")) {

                Toast.makeText(this,
                        "Please select a product and quantity", //error for blank quantity and product
                        Toast.LENGTH_SHORT).show();

            } else {

                int qty = Integer.parseInt(quantity); //converting qty to an integer for calculations

                if (qty > selectedProduct.getQuantity()) { //error user cannot buy more than available stock

                    Toast.makeText(this,
                            "Not enough stock",
                            Toast.LENGTH_SHORT).show();

                } else {

                    selectedProduct.setQuantity(
                            selectedProduct.getQuantity() - qty);  // Subtract purchased quantity from product stock.

                    double total =
                            qty * selectedProduct.getPrice();  // Calculating the total price for this purchase

                    PurchaseHistory purchase = //creating a purchaseHistory object
                            new PurchaseHistory(
                                    selectedProduct.getName(),
                                    qty,
                                    total,
                                    new Date().toString()
                            );

                    DataManager.historyList.add(purchase); // Adding the purchase to the shared history list

                    adapter.notifyDataSetChanged();  // Refresh the ListView so updated stock appears

                    Toast.makeText(this,
                            "Purchase complete",
                            Toast.LENGTH_SHORT).show();

                    selectedProduct = null; // Resets the values so the user can make a new purchase
                    quantity = "";

                    txtProduct.setText("Product Type");
                    txtQuantity.setText("Quantity: 0");
                    txtTotal.setText("Total: $0.00");
                }
            }
        });

        findViewById(R.id.btnManager).setOnClickListener(v -> {

            Intent intent =
                    new Intent(MainActivity.this, //opens manager activity
                            ManagerActivity.class);

            startActivity(intent); // Intent is used to move from one activity to another.

        });
    }

    public void addNumber(String number) {  //adds the number clicked by the user to the quantity

        quantity = quantity + number;

        txtQuantity.setText("Quantity: " + quantity);

        calculateTotal();
    }

    public void calculateTotal() { //calculating the total price

        if (selectedProduct != null &&
                !quantity.isEmpty()) {

            int qty = Integer.parseInt(quantity);

            double total =
                    qty * selectedProduct.getPrice();

            txtTotal.setText(
                    "Total: $" +
                            String.format("%.2f", total));
        }
    }
}