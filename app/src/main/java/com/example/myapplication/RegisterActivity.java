package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etName;
    EditText etEmail;
    EditText etStudentId;
    EditText etPassword;
    EditText etConfirmPassword;

    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etStudentId = findViewById(R.id.etStudentId);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String studentId = etStudentId.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword =
                    etConfirmPassword.getText().toString().trim();

            if (name.isEmpty() ||
                    email.isEmpty() ||
                    studentId.isEmpty() ||
                    password.isEmpty() ||
                    confirmPassword.isEmpty()) {

                Toast.makeText(
                        RegisterActivity.this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                ).show();

            } else if (!password.equals(confirmPassword)) {

                Toast.makeText(
                        RegisterActivity.this,
                        "Passwords do not match",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        RegisterActivity.this,
                        "Account created successfully",
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent = new Intent(
                        RegisterActivity.this,
                        LoginActivity.class
                );

                startActivity(intent);

                finish();
            }
        });
    }
}