package com.example.toolrentalsystem.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.toolrentalsystem.R;
import com.example.toolrentalsystem.database.DatabaseHelper;
import com.example.toolrentalsystem.utils.Validator;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText emailField = findViewById(R.id.regEmail);
        EditText passwordField = findViewById(R.id.regPassword);
        Button registerBtn = findViewById(R.id.registerBtn);
        TextView goBack = findViewById(R.id.goBack);

        DatabaseHelper db = new DatabaseHelper(this);

        registerBtn.setOnClickListener(v -> {
            String email = emailField.getText().toString().trim();
            String password = passwordField.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            } else if (!Validator.isValidEmail(email)) {
                Toast.makeText(this, "Invalid email format", Toast.LENGTH_SHORT).show();
            } else if (!Validator.isValidPassword(password)) {
                Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            } else {
                boolean inserted = db.insertUser(email, password);

                if (inserted) {
                    Toast.makeText(this, "Registered Successfully", Toast.LENGTH_SHORT).show();
                    
                    // FIX: Navigate to LoginActivity instead of just finishing
                    Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                    startActivity(intent);
                    finish(); 
                } else {
                    Toast.makeText(this, "User already exists", Toast.LENGTH_SHORT).show();
                }
            }
        });

        goBack.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
