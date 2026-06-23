package com.example.samanthacashregister;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Button;

public class HistoryActivity extends AppCompatActivity { // This activity displays the purchase history.

    RecyclerView recyclerHistory; // RecyclerView used to display all purchases.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        recyclerHistory = findViewById(R.id.recyclerHistory); // Connecting the RecyclerView from the XML layout.

        recyclerHistory.setLayoutManager(new LinearLayoutManager(this)); //displays the item in a vertical scrolling list.

        HistoryAdapter adapter = new HistoryAdapter(); //Creating an adapter object,the adapter connects the purchase history data to the RecyclerView rows.

        recyclerHistory.setAdapter(adapter); //setting the adapter to the RecyclerView.

        Button btnBack = findViewById(R.id.btnBack); //connecting the Back button from XML.

        btnBack.setOnClickListener(v -> { //closing this activity and returning to the previous screen (ManagerActivity).
            finish();
        });
    }
}