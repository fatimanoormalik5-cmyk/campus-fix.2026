# CampusFix – Campus Issue Reporting and Maintenance System

## Project Overview

CampusFix is an Android application developed using Java and XML. It allows users to view and manage campus maintenance complaints through an organized dashboard.

This project was originally developed for Assignment 2 and extended with additional Android development features for Assignment 3.

## Technologies Used

- Java
- XML
- Android Studio
- RecyclerView
- Material Design Components
- ArrayList (Local Data Source)

## Assignment 3 Features

### 1. RecyclerView and Custom Adapter
Displays campus complaints using RecyclerView and a custom ComplaintAdapter.

### 2. Data Source Integration
Uses a local ArrayList to store and display sample complaint information through ComplaintData.java.

### 3. Options Menu
Provides application-level options:
- Home
- My Profile
- Settings
- Logout

### 4. Context Menu
Provides item-specific actions:
- Edit Complaint
- Delete Complaint

### 5. Popup Menu
Provides additional complaint options:
- View Details
- Mark as Resolved

### 6. Tab Navigation
Organizes complaints into three sections:
- All Issues
- Pending
- Resolved

### 7. Navigation Drawer
Provides navigation to:
- Dashboard
- My Profile
- Settings
- Logout

## Assignment 2 Features

The application also retains its original screens:
- Splash Screen
- Landing Screen
- Login Screen
- Registration Screen
- Forgot Password Screen
- Reset Password Screen
- Student Profile Screen

## Data Source

The application uses local Java ArrayLists to store sample complaint data. A backend or cloud database is not required for this implementation.

## Navigation Flow

Splash Screen → Landing Screen → Login / Register → Dashboard

The Dashboard provides access to complaint management, tabs, menus, and the navigation drawer.

## Developer

Developed as part of the Android Application Development course.

## Project Purpose

The purpose of CampusFix is to demonstrate Android application development concepts, including adapters, data integration, menus, and navigation components.