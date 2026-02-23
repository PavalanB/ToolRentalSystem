package com.example.toolrentalsystem;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.toolrentalsystem.auth.RegisterActivity;
import com.example.toolrentalsystem.dashboard.AdminDashboardActivity;
import com.example.toolrentalsystem.dashboard.DashboardActivity;
import com.example.toolrentalsystem.database.DatabaseHelper;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private String captchaText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText email = findViewById(R.id.email);
        EditText password = findViewById(R.id.password);
        EditText captchaInput = findViewById(R.id.captchaInput);

        Button loginBtn = findViewById(R.id.loginBtn);
        ImageButton refreshCaptchaBtn = findViewById(R.id.refreshCaptchaBtn);
        ImageView captchaImage = findViewById(R.id.captchaImage);
        TextView goRegister = findViewById(R.id.goRegister);

        DatabaseHelper db = new DatabaseHelper(this);

        // Generate Captcha
        generateCaptcha(captchaImage);

        // Refresh Captcha
        refreshCaptchaBtn.setOnClickListener(v -> generateCaptcha(captchaImage));

        // Login Button
        loginBtn.setOnClickListener(view -> {

            String e = email.getText().toString().trim();
            String p = password.getText().toString().trim();
            String c = captchaInput.getText().toString().trim();

            if (e.isEmpty() || p.isEmpty() || c.isEmpty()) {
                Toast.makeText(this,
                        "Fill all fields",
                        Toast.LENGTH_SHORT).show();
            }
            else if (!c.equalsIgnoreCase(captchaText)) {
                Toast.makeText(this,
                        "Captcha Incorrect",
                        Toast.LENGTH_SHORT).show();
                generateCaptcha(captchaImage);
            }
            // Admin Hardcoded Login
            else if (e.equals("admin@gmail.com") && p.equals("admin123")) {
                Intent intent = new Intent(MainActivity.this, AdminDashboardActivity.class);
                startActivity(intent);
                finish();
            }
            else if (db.checkUser(e, p)) {

                Intent intent = new Intent(MainActivity.this,
                        DashboardActivity.class);
                startActivity(intent);
                finish();
            }
            else {
                Toast.makeText(this,
                        "Invalid Credentials",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Go to Register Screen
        goRegister.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void generateCaptcha(ImageView imageView) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 6; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        captchaText = sb.toString();

        Bitmap bitmap = Bitmap.createBitmap(300, 120,
                Bitmap.Config.ARGB_8888);

        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();

        paint.setTextSize(60);
        paint.setColor(Color.BLACK);
        paint.setFakeBoldText(true);

        canvas.drawColor(Color.LTGRAY);
        canvas.drawText(captchaText, 40, 80, paint);

        imageView.setImageBitmap(bitmap);
    }
}
