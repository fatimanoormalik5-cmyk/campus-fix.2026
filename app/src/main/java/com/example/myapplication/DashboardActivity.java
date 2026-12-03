package com.example.myapplication;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    RecyclerView recyclerComplaints;
    TabLayout tabLayout;

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    View btnDrawer;

    ComplaintAdapter complaintAdapter;

    ArrayList<Complaint> complaintList;
    ArrayList<Complaint> allComplaints;

    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        recyclerComplaints = findViewById(R.id.recyclerComplaints);
        tabLayout = findViewById(R.id.tabLayout);

        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        btnDrawer = findViewById(R.id.btnDrawer);

        allComplaints = ComplaintData.getComplaints();

        complaintList = new ArrayList<>(allComplaints);

        complaintAdapter = new ComplaintAdapter(this, complaintList);

        recyclerComplaints.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerComplaints.setAdapter(complaintAdapter);

        // Tab Navigation

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {

            @Override
            public void onTabSelected(TabLayout.Tab tab) {

                if (tab.getPosition() == 0) {
                    filterComplaints("All");
                } else if (tab.getPosition() == 1) {
                    filterComplaints("Pending");
                } else if (tab.getPosition() == 2) {
                    filterComplaints("Resolved");
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });

        // Open Navigation Drawer

        btnDrawer.setOnClickListener(v -> {
            drawerLayout.openDrawer(navigationView);
        });

        // Navigation Drawer Item Clicks

        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.navDashboard) {

                Toast.makeText(this, "Dashboard selected", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.navProfile) {

                startActivity(new Intent(
                        DashboardActivity.this,
                        ProfileActivity.class
                ));

            } else if (id == R.id.navSettings) {

                Toast.makeText(this, "Settings selected", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.navLogout) {

                Intent intent = new Intent(
                        DashboardActivity.this,
                        LandingActivity.class
                );

                startActivity(intent);
                finish();
            }

            drawerLayout.closeDrawer(navigationView);

            return true;
        });
    }

    // Filter Complaints

    private void filterComplaints(String status) {

        complaintList.clear();

        for (Complaint complaint : allComplaints) {

            if (status.equals("All")) {
                complaintList.add(complaint);
            } else if (complaint.getStatus().equalsIgnoreCase(status)) {
                complaintList.add(complaint);
            }
        }

        complaintAdapter.notifyDataSetChanged();
    }

    // Options Menu

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.menu_dashboard, menu);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuHome) {

            Toast.makeText(this, "You are already on Home", Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.menuProfile) {

            startActivity(new Intent(
                    DashboardActivity.this,
                    ProfileActivity.class
            ));

            return true;

        } else if (id == R.id.menuSettings) {

            Toast.makeText(this, "Settings selected", Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.menuLogout) {

            startActivity(new Intent(
                    DashboardActivity.this,
                    LandingActivity.class
            ));

            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Context Menu

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        selectedPosition = (int) v.getTag();

        menu.setHeaderTitle("Complaint Options");

        menu.add(0, 1, 0, "Edit Complaint");
        menu.add(0, 2, 1, "Delete Complaint");
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {

        if (item.getItemId() == 1) {
            editComplaint();
            return true;
        } else if (item.getItemId() == 2) {
            deleteComplaint();
            return true;
        }

        return super.onContextItemSelected(item);
    }

    // Edit Complaint

    private void editComplaint() {

        if (selectedPosition < 0 || selectedPosition >= complaintList.size()) {
            return;
        }

        Complaint complaint = complaintList.get(selectedPosition);

        EditText editText = new EditText(this);
        editText.setText(complaint.getTitle());

        new AlertDialog.Builder(this)
                .setTitle("Edit Complaint")
                .setMessage("Enter the new complaint title:")
                .setView(editText)
                .setPositiveButton("Save", (dialog, which) -> {

                    String newTitle = editText.getText().toString().trim();

                    if (!newTitle.isEmpty()) {

                        complaint.setTitle(newTitle);
                        complaintAdapter.notifyItemChanged(selectedPosition);

                        Toast.makeText(this, "Complaint updated", Toast.LENGTH_SHORT).show();

                    } else {

                        Toast.makeText(this, "Title cannot be empty", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Delete Complaint

    private void deleteComplaint() {

        if (selectedPosition < 0 || selectedPosition >= complaintList.size()) {
            return;
        }

        Complaint complaint = complaintList.get(selectedPosition);

        new AlertDialog.Builder(this)
                .setTitle("Delete Complaint")
                .setMessage("Are you sure you want to delete this complaint?")
                .setPositiveButton("Delete", (dialog, which) -> {

                    allComplaints.remove(complaint);
                    complaintList.remove(complaint);

                    complaintAdapter.notifyDataSetChanged();

                    Toast.makeText(this, "Complaint deleted", Toast.LENGTH_SHORT).show();

                    selectedPosition = -1;
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}