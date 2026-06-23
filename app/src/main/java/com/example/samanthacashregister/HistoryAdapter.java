package com.example.samanthacashregister;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {
    // HistoryAdapter connects the purchase history data to the RecyclerView. The adapter is responsible for creating rows and displaying purchase information.
    public class ViewHolder extends RecyclerView.ViewHolder { // ViewHolder stores the views for one row which reuses existing rows instead of creating new ones.

        TextView txtHistoryRow;

        public ViewHolder(View itemView) {
            super(itemView);

            txtHistoryRow = itemView.findViewById(R.id.txtHistoryRow); // Connecting TextView from history_row.xml
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()) //creates a new row
                .inflate(R.layout.history_row, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        PurchaseHistory purchase =
                DataManager.historyList.get(position);

        holder.txtHistoryRow.setText( // Displays purchase information in the history row.
                purchase.toString()
        );

        holder.itemView.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            v.getContext(),
                            HistoryDetailsActivity.class //onclick it displays the purchase history details
                    );

            intent.putExtra("position", position); //Pass the selected purchase position to HistoryDetailsActivity so the correct purchase information can be displayed.

            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return DataManager.historyList.size(); // Returns the number of purchase records in the history list.
    }
}