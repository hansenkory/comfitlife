package com.example.comfitlife.activities;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.comfitlife.R;   // ✔ FIX

public class ForgotPasswordActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        Button btnCreate = findViewById(R.id.btnCreateNewPassword);
        btnCreate.setOnClickListener(v -> finish());
    }
}
