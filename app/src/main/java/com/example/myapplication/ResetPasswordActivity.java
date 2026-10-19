package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {

    EditText etNewPassword;
    EditText etConfirmPassword;

    Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnReset = findViewById(R.id.btnReset);

        btnReset.setOnClickListener(v -> {

            String newPassword =
                    etNewPassword.getText().toString().trim();

            String confirmPassword =
                    etConfirmPassword.getText().toString().trim();

            if (newPassword.isEmpty() ||
                    confirmPassword.isEmpty()) {

                Toast.makeText(
                        ResetPasswordActivity.this,
                        "Please fill both fields",
                        Toast.LENGTH_SHORT
                ).show();

            } else if (!newPassword.equals(confirmPassword)) {

                Toast.makeText(
                        ResetPasswordActivity.this,
                        "Passwords do not match",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        ResetPasswordActivity.this,
                        "Password reset successfully",
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent = new Intent(
                        ResetPasswordActivity.this,
                        LoginActivity.class
                );

                startActivity(intent);

                finish();
            }
        });
    }
}