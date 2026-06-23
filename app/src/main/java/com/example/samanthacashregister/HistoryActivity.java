package com.example.samanthacashregister;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Button;

// This activity displays the purchase history.
// The history is shown using a RecyclerView as required
// by the assignment.
public class HistoryActivity extends AppCompatActivity {

    // RecyclerView used to display all purchases.
    RecyclerView recyclerHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // onCreate() is called when the activity is created.
        // This is where the user interface is loaded and initialized.
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        // Connect the RecyclerView from the XML layout.
        recyclerHistory = findViewById(R.id.recyclerHistory);

        // LinearLayoutManager displays the items
        // in a vertical scrolling list.
        recyclerHistory.setLayoutManager(new LinearLayoutManager(this));

        // Create an adapter object.
        // The adapter connects the purchase history data
        // to the RecyclerView rows.
        HistoryAdapter adapter = new HistoryAdapter();

        // Attach the adapter to the RecyclerView.
        recyclerHistory.setAdapter(adapter);

        // Connect the Back button from XML.
        Button btnBack = findViewById(R.id.btnBack);

        // Close this activity and return to
        // the previous screen (ManagerActivity).
        btnBack.setOnClickListener(v -> {
            finish();
        });
    }
}