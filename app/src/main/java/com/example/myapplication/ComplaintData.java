package com.example.myapplication;

import java.util.ArrayList;

public class ComplaintData {

    public static ArrayList<Complaint> getComplaints() {

        ArrayList<Complaint> complaints = new ArrayList<>();

        complaints.add(new Complaint(
                "Broken Classroom Chairs",
                "Several chairs are damaged in Room 101.",
                "Pending"
        ));

        complaints.add(new Complaint(
                "Water Supply Problem",
                "No clean drinking water is available.",
                "In Progress"
        ));

        complaints.add(new Complaint(
                "Electricity Issue",
                "Classroom lights are not working.",
                "Resolved"
        ));

        complaints.add(new Complaint(
                "Washroom Maintenance",
                "Washroom taps need repair.",
                "Pending"
        ));

        complaints.add(new Complaint(
                "Classroom Cleaning",
                "Classroom needs proper cleaning.",
                "Resolved"
        ));

        return complaints;
    }
}