package com.example.comfitlife.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.comfitlife.R;

public class SetGoalsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_set_goals);

        Button save = findViewById(R.id.btnSaveGoals);

        save.setOnClickListener(v ->
                startActivity(new Intent(this, NotificationActivity.class))
        );
    }
}
