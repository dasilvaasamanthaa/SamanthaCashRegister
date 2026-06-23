package com.example.samanthacashregister;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ManagerActivity extends AppCompatActivity { // ManagerActivity is the manager screen.

    Button btnHistory;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manager);

        btnHistory = findViewById(R.id.btnHistory); // Connect the History button from XML

        btnHistory.setOnClickListener(v -> { // Opens the HistoryActivity when the History button is clicked.
            Intent intent = new Intent(ManagerActivity.this, HistoryActivity.class);
            startActivity(intent); // Intent is used to move from one activity to another.
        });

        Button btnRestock = findViewById(R.id.btnRestock);//Connect the Restock button from XML

        btnRestock.setOnClickListener(v -> { //Open RestockActivity when the Restock button is clicked

            Intent intent = new Intent(
                    ManagerActivity.this,
                    RestockActivity.class
            );

            startActivity(intent); // Intent is used to move from one activity to another.

        });

        btnBack = findViewById(R.id.btnBack); //Connect back button from the XML
        btnBack.setOnClickListener(v -> {
            finish();  // finish() closes this activity and returns to the previous screen
        });

    }
}