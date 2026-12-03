package com.example.myapplication;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ComplaintAdapter extends RecyclerView.Adapter<ComplaintAdapter.ComplaintViewHolder> {

    ArrayList<Complaint> complaintList;
    Activity activity;

    public ComplaintAdapter(Activity activity, ArrayList<Complaint> complaintList) {
        this.activity = activity;
        this.complaintList = complaintList;
    }

    @NonNull
    @Override
    public ComplaintViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_complaint, parent, false);

        return new ComplaintViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ComplaintViewHolder holder, int position) {

        Complaint complaint = complaintList.get(position);

        holder.tvTitle.setText(complaint.getTitle());
        holder.tvDescription.setText(complaint.getDescription());
        holder.tvStatus.setText(complaint.getStatus());

        holder.itemView.setTag(position);

        activity.registerForContextMenu(holder.itemView);

        holder.itemView.setOnLongClickListener(v -> {

            activity.openContextMenu(v);

            return true;
        });

        // Popup Menu

        holder.tvMenu.setOnClickListener(v -> {

            PopupMenu popupMenu = new PopupMenu(activity, holder.tvMenu);

            popupMenu.getMenuInflater().inflate(
                    R.menu.menu_complaint_popup,
                    popupMenu.getMenu()
            );

            popupMenu.setOnMenuItemClickListener(item -> {

                int currentPosition = holder.getAdapterPosition();

                if (currentPosition == RecyclerView.NO_POSITION) {
                    return false;
                }

                Complaint selectedComplaint = complaintList.get(currentPosition);

                if (item.getItemId() == R.id.popupViewDetails) {

                    new AlertDialog.Builder(activity)
                            .setTitle(selectedComplaint.getTitle())
                            .setMessage(
                                    "Description: " + selectedComplaint.getDescription()
                                            + "\n\nStatus: " + selectedComplaint.getStatus()
                            )
                            .setPositiveButton("OK", null)
                            .show();

                    return true;

                } else if (item.getItemId() == R.id.popupMarkResolved) {

                    selectedComplaint.setStatus("Resolved");

                    notifyItemChanged(currentPosition);

                    Toast.makeText(
                            activity,
                            "Complaint marked as Resolved",
                            Toast.LENGTH_SHORT
                    ).show();

                    return true;
                }

                return false;
            });

            popupMenu.show();
        });
    }

    @Override
    public int getItemCount() {
        return complaintList.size();
    }

    public static class ComplaintViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle;
        TextView tvDescription;
        TextView tvStatus;
        TextView tvMenu;

        public ComplaintViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitle = itemView.findViewById(R.id.tvComplaintTitle);
            tvDescription = itemView.findViewById(R.id.tvComplaintDescription);
            tvStatus = itemView.findViewById(R.id.tvComplaintStatus);
            tvMenu = itemView.findViewById(R.id.tvComplaintMenu);
        }
    }
}