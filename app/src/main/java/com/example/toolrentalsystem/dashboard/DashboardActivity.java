package com.example.toolrentalsystem.dashboard;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.toolrentalsystem.R;
import com.example.toolrentalsystem.auth.LoginActivity;
import com.example.toolrentalsystem.equipment.AddEquipmentActivity;
import com.example.toolrentalsystem.equipment.EquipmentListActivity;
import com.example.toolrentalsystem.calculator.CalculatorActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        Button browseBtn = findViewById(R.id.browseBtn);
        Button addBtn = findViewById(R.id.addBtn);
        Button calcBtn = findViewById(R.id.calcBtn);
        Button logoutBtn = findViewById(R.id.logoutBtn);

        browseBtn.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, EquipmentListActivity.class));
        });

        addBtn.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, AddEquipmentActivity.class));
        });

        calcBtn.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, CalculatorActivity.class));
        });

        logoutBtn.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
