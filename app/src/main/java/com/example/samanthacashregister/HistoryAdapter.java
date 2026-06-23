package com.example.samanthacashregister;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

// HistoryAdapter connects the purchase history data
// to the RecyclerView. The adapter is responsible for
// creating rows and displaying purchase information.
public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    // ViewHolder stores the views for one row.
    // This improves performance because RecyclerView
    // can reuse existing rows instead of creating new ones.
    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtHistoryRow;

        public ViewHolder(View itemView) {
            super(itemView);

            // Connect TextView from history_row.xml
            txtHistoryRow = itemView.findViewById(R.id.txtHistoryRow);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        // Inflate the custom row layout.
        // This method creates a new row when needed.
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.history_row, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        // Get one purchase record from the history list.
        PurchaseHistory purchase =
                DataManager.historyList.get(position);

        // Display purchase information in the row.
        holder.txtHistoryRow.setText(
                purchase.toString()
        );

        // When the user clicks a history item,
        // open HistoryDetailsActivity.
        holder.itemView.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            v.getContext(),
                            HistoryDetailsActivity.class
                    );

            // Send the selected row position
            // to the details activity.
            intent.putExtra("position", position);

            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {

        // Returns the number of purchase records
        // in the history list.
        return DataManager.historyList.size();
    }
}