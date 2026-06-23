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

// MainActivity is the main cash register screen.
// The user can select a product, enter a quantity,
// buy the product, and go to the manager screen.
public class MainActivity extends AppCompatActivity {

    // These variables connect to the views in activity_main.xml.
    ListView listProducts;
    TextView txtProduct;
    TextView txtQuantity;
    TextView txtTotal;

    // This list stores the products shown in the ListView.
    // The ArrayAdapter connects the product list to the ListView.
    ArrayList<Product> products;
    ArrayAdapter<Product> adapter;

    // selectedProduct stores the product the user clicked.
    // quantity stores the numbers entered from the number buttons.
    Product selectedProduct;
    String quantity = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // onCreate() runs when this activity starts.
        // It loads the screen and connects the Java code to the XML layout.
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Connect XML views to Java variables.
        txtProduct = findViewById(R.id.txtProduct);
        txtQuantity = findViewById(R.id.txtQuantity);
        txtTotal = findViewById(R.id.txtTotal);
        listProducts = findViewById(R.id.listProducts);

        // This checks if the product list is empty.
        // If it is empty, the products are added only once.
        // This prevents duplicate products from being added
        // when the activity opens again.
        if (DataManager.products.isEmpty()) {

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

        // Use the shared product list from DataManager.
        // This makes sure MainActivity and RestockActivity
        // are using the same product quantities.
        products = DataManager.products;

        // ArrayAdapter is used to display the product objects
        // inside the ListView.
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                products);

        // Attach the adapter to the ListView.
        listProducts.setAdapter(adapter);

        // When the user clicks a product from the list,
        // that product becomes the selected product.
        listProducts.setOnItemClickListener((parent, view, position, id) -> {

            selectedProduct = products.get(position);
            txtProduct.setText(selectedProduct.getName());

            // Recalculate the total in case quantity was already entered.
            calculateTotal();
        });

        // Number buttons add digits to the quantity.
        // For example, clicking 1 and then 2 makes quantity 12.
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

        // Clear button resets the quantity and total.
        findViewById(R.id.btnClear).setOnClickListener(v -> {

            quantity = "";
            txtQuantity.setText("Quantity: 0");
            txtTotal.setText("Total: $0.00");

        });

        // Buy button completes a purchase.
        // It checks for errors, updates stock,
        // saves the purchase to history, and resets the screen.
        findViewById(R.id.btnBuy).setOnClickListener(v -> {

            // Validation: user must select a product and enter quantity.
            if (selectedProduct == null || quantity.equals("")) {

                Toast.makeText(this,
                        "Please select a product and quantity",
                        Toast.LENGTH_SHORT).show();

            } else {

                // Convert quantity from String to int so math can be done.
                int qty = Integer.parseInt(quantity);

                // Validation: user cannot buy more than available stock.
                if (qty > selectedProduct.getQuantity()) {

                    Toast.makeText(this,
                            "Not enough stock",
                            Toast.LENGTH_SHORT).show();

                } else {

                    // Subtract purchased quantity from product stock.
                    selectedProduct.setQuantity(
                            selectedProduct.getQuantity() - qty);

                    // Calculate total price for this purchase.
                    double total =
                            qty * selectedProduct.getPrice();

                    // Create a purchase history object.
                    // new Date().toString() stores the date and time
                    // when the purchase happened.
                    PurchaseHistory purchase =
                            new PurchaseHistory(
                                    selectedProduct.getName(),
                                    qty,
                                    total,
                                    new Date().toString()
                            );

                    // Add the purchase to the shared history list.
                    DataManager.historyList.add(purchase);

                    // Refresh the ListView so updated stock appears.
                    adapter.notifyDataSetChanged();

                    Toast.makeText(this,
                            "Purchase complete",
                            Toast.LENGTH_SHORT).show();

                    // Reset values so the user can make a new purchase.
                    selectedProduct = null;
                    quantity = "";

                    txtProduct.setText("Product Type");
                    txtQuantity.setText("Quantity: 0");
                    txtTotal.setText("Total: $0.00");
                }
            }
        });

        // Manager button opens ManagerActivity.
        // Intent is used to move from one activity to another.
        findViewById(R.id.btnManager).setOnClickListener(v -> {

            Intent intent =
                    new Intent(MainActivity.this,
                            ManagerActivity.class);

            startActivity(intent);

        });
    }

    // This method adds the number clicked by the user
    // to the quantity String.
    public void addNumber(String number) {

        quantity = quantity + number;

        txtQuantity.setText("Quantity: " + quantity);

        calculateTotal();
    }

    // This method calculates the total price.
    // It only runs if a product is selected and quantity is entered.
    public void calculateTotal() {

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