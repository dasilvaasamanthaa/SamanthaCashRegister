package com.example.samanthacashregister;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

// ManagerActivity is the manager screen.
// From this screen, the user can open history,
// open the restock page, or go back to the cash register.
public class ManagerActivity extends AppCompatActivity {

    Button btnHistory;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // onCreate() runs when this activity opens.
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manager);

        // Connect the History button from XML.
        btnHistory = findViewById(R.id.btnHistory);

        // Open HistoryActivity when the History button is clicked.
        // Intent is used to move from one activity to another.
        btnHistory.setOnClickListener(v -> {
            Intent intent = new Intent(ManagerActivity.this, HistoryActivity.class);
            startActivity(intent);
        });

        // Connect the Restock button from XML.
        Button btnRestock = findViewById(R.id.btnRestock);

        // Open RestockActivity when the Restock button is clicked.
        btnRestock.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ManagerActivity.this,
                    RestockActivity.class
            );

            startActivity(intent);

        });

        // Connect the Back button from XML.
        btnBack = findViewById(R.id.btnBack);

        // finish() closes this activity and returns
        // to the previous screen, which is MainActivity.
        btnBack.setOnClickListener(v -> {
            finish();
        });

    }
}