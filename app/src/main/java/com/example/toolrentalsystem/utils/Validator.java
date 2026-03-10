package com.example.toolrentalsystem.utils;

import android.util.Patterns;

public class Validator {

    public static boolean isValidEmail(String email) {
        return email != null && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    public static boolean isValidPassword(String password) {
        // Example: Password must be at least 6 characters
        return password != null && password.length() >= 6;
    }
}
