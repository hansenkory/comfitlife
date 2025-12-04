package com.example.comfitlife.activities;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.comfitlife.R;

import android.text.SpannableString;
import android.text.Spannable;
import android.text.style.ForegroundColorSpan;

public class DashboardActivity extends AppCompatActivity {

    // Deklarasi view
    TextView txtName, txtGoals, txtDailyScore;
    LinearLayout cardWater, cardSleep, cardWorkout, cardPlan, cardProgress, cardRecipe;
    ImageView btnSettings;
    ProgressBar progressRing;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        initViews();
        setupEvents();
        setGoalColor();
        animateProgressRing(30); // default progress
    }

    // INISIALISASI SEMUA VIEW
    private void initViews() {
        txtName = findViewById(R.id.txtName);
        txtGoals = findViewById(R.id.txtGoals);
        txtDailyScore = findViewById(R.id.txtDailyScore);

        progressRing = findViewById(R.id.progressRing);

        cardWater = findViewById(R.id.cardWater);
        cardSleep = findViewById(R.id.cardSleep);
        cardWorkout = findViewById(R.id.cardWorkout);
        cardPlan = findViewById(R.id.cardPlan);
        cardProgress = findViewById(R.id.cardProgress);
        cardRecipe = findViewById(R.id.cardRecipe);

        btnSettings = findViewById(R.id.btnSettings);

        // Set nama user
        String nama = getIntent().getStringExtra("nama");
        if (nama != null) txtName.setText("Hi, " + nama);
    }

    private void setupEvents() {

        if (btnSettings != null)
            btnSettings.setOnClickListener(v -> showSettingDialog());

        if (cardWater != null)
            cardWater.setOnClickListener(v -> showWaterDialog());

        if (cardSleep != null)
            cardSleep.setOnClickListener(v -> showSleepDialog());

        if (cardWorkout != null)
            cardWorkout.setOnClickListener(v ->
                    startActivity(new Intent(this, SetGoalsActivity.class)));

        if (cardPlan != null)
            cardPlan.setOnClickListener(v ->
                    startActivity(new Intent(this, TodayPlanActivity.class)));

        if (cardProgress != null)
            cardProgress.setOnClickListener(v ->
                    startActivity(new Intent(this, ProgressActivity.class)));

        if (cardRecipe != null)
            cardRecipe.setOnClickListener(v ->
                    startActivity(new Intent(this, RecipeLibraryActivity.class)));
    }

    // =================================================================
    // COLOR GOALS
    // =================================================================
    private void setGoalColor() {
        if (txtGoals == null) return;

        String text = "Goals: 2350";
        SpannableString span = new SpannableString(text);

        span.setSpan(
                new ForegroundColorSpan(android.graphics.Color.parseColor("#23935D")),
                7,
                text.length(),
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        txtGoals.setText(span);
    }

    // =================================================================
    // ANIMASI PROGRESS RING
    // =================================================================
    private void animateProgressRing(int value) {
        progressRing.setProgress(value);
        txtDailyScore.setText(value + "%");
    }

    // =================================================================
    // POPUP SETTINGS
    // =================================================================
    private void showSettingDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_settings, null);
        builder.setView(view);

        AlertDialog dialog = builder.create();
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

        TextView txtEmail = view.findViewById(R.id.txtEmail);
        ImageView imgCopy = view.findViewById(R.id.imgCopyEmail);
        Switch switchNotif = view.findViewById(R.id.switchNotif);

        txtEmail.setText("account@example.com");

        imgCopy.setOnClickListener(v -> {
            String email = txtEmail.getText().toString();
            android.content.ClipboardManager clipboard =
                    (android.content.ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
            clipboard.setPrimaryClip(android.content.ClipData.newPlainText("email", email));
            Toast.makeText(this, "Email disalin", Toast.LENGTH_SHORT).show();
        });

        switchNotif.setChecked(true);

        view.findViewById(R.id.btnLogout).setOnClickListener(v -> {
            Toast.makeText(this, "Logout berhasil", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        view.findViewById(R.id.btnClose).setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    // =================================================================
    // POPUP WATER
    // =================================================================
    private void showWaterDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_water, null);
        builder.setView(view);

        AlertDialog dialog = builder.create();
        dialog.show();

        EditText edtWater = view.findViewById(R.id.edtWaterValue);

        view.findViewById(R.id.btnSaveWater).setOnClickListener(v -> {
            String value = edtWater.getText().toString().trim();
            if (value.isEmpty()) {
                edtWater.setError("Jumlah air belum diisi!");
                return;
            }
            Toast.makeText(this, "Air tersimpan: " + value + " ml", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });
    }

    // =================================================================
    // POPUP SLEEP
    // =================================================================
    private void showSleepDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_sleep, null);
        builder.setView(view);

        AlertDialog dialog = builder.create();
        dialog.show();

        EditText edtSleep = view.findViewById(R.id.edtSleepValue);

        view.findViewById(R.id.btnCloseSleep).setOnClickListener(v -> dialog.dismiss());

        view.findViewById(R.id.btnSaveSleep).setOnClickListener(v -> {
            String value = edtSleep.getText().toString().trim();
            if (value.isEmpty()) {
                edtSleep.setError("Masukkan jam tidur!");
                return;
            }
            Toast.makeText(this, "Tidur tersimpan: " + value + " jam", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });
    }
}
