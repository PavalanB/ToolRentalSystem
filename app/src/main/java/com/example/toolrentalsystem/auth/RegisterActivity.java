package com.example.toolrentalsystem.auth;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.toolrentalsystem.R;
import com.example.toolrentalsystem.database.DatabaseHelper;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText email = findViewById(R.id.regEmail);
        EditText password = findViewById(R.id.regPassword);
        Button registerBtn = findViewById(R.id.registerBtn);
        TextView goBack = findViewById(R.id.goBack);

        DatabaseHelper db = new DatabaseHelper(this);

        registerBtn.setOnClickListener(v -> {

            if(email.getText().toString().isEmpty() ||
                    password.getText().toString().isEmpty()) {

                Toast.makeText(this,
                        "Fill all fields",
                        Toast.LENGTH_SHORT).show();
            }
            else {
                boolean inserted = db.insertUser(
                        email.getText().toString(),
                        password.getText().toString());

                if(inserted) {
                    Toast.makeText(this,
                            "Registered Successfully",
                            Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this,
                            "User already exists",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        goBack.setOnClickListener(v -> finish());
    }
}
