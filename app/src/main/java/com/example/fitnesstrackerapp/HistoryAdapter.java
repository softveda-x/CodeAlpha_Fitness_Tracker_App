package com.example.fitnesstrackerapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    private List<FitnessRecord> list;
    private FirebaseFirestore db = FirebaseFirestore.getInstance();

    public HistoryAdapter(List<FitnessRecord> list) {
        this.list = list;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        FitnessRecord record = list.get(position);

        holder.txtActivity.setText(record.activity);
        holder.txtCalories.setText("Calories: " + record.calories);
        holder.txtDuration.setText("Duration: " + record.duration + " min");

        if (record.id != null) {

            holder.btnDelete.setOnClickListener(v -> {

                db.collection("fitness")
                        .document(record.id)
                        .delete()
                        .addOnSuccessListener(aVoid -> {

                            int currentPosition = holder.getAdapterPosition();
                            if (currentPosition != RecyclerView.NO_POSITION) {
                                list.remove(currentPosition);
                                notifyItemRemoved(currentPosition);
                            }

                            Toast.makeText(v.getContext(),
                                    "Deleted",
                                    Toast.LENGTH_SHORT).show();
                        });
            });
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtActivity, txtCalories, txtDuration;
        ImageView btnDelete;

        public ViewHolder(View itemView) {
            super(itemView);

            txtActivity = itemView.findViewById(R.id.txtItemActivity);
            txtCalories = itemView.findViewById(R.id.txtItemCalories);
            txtDuration = itemView.findViewById(R.id.txtItemDuration);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
