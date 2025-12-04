package com.example.comfitlife.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.comfitlife.R;   // ✔ PERBAIKAN PENTING

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
    }
}
