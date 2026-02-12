package com.example.loginproces.activities;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.loginproces.R;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Ensure you have created activity_login.xml in res/layout
        setContentView(R.layout.activity_login);
    }
}