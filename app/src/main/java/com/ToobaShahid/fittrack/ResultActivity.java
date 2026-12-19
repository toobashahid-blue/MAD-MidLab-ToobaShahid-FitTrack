package com.ToobaShahid.fittrack;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        TextView tvBmiValue = findViewById(R.id.tvBmiValue);
        TextView tvCategory = findViewById(R.id.tvCategory);
        TextView tvHealthyRange = findViewById(R.id.tvHealthyRange);
        TextView tvWaterIntake = findViewById(R.id.tvWaterIntake);
        Button btnTips = findViewById(R.id.btnTips);
        Button btnShare = findViewById(R.id.btnShare);
        Button btnRecalculate = findViewById(R.id.btnRecalculate);

        // Get intent extras
        String name = getIntent().getStringExtra("name");
        double bmi = getIntent().getDoubleExtra("bmi", 0.0);
        String category = getIntent().getStringExtra("category");
        int colorRes = getIntent().getIntExtra("colorRes", R.color.primary_blue);
        double minHealthy = getIntent().getDoubleExtra("minHealthy", 0.0);
        double maxHealthy = getIntent().getDoubleExtra("maxHealthy", 0.0);
        double waterL = getIntent().getDoubleExtra("waterL", 0.0);

        tvWelcome.setText("Hello, " + name + "!");
        tvBmiValue.setText(String.valueOf(bmi));
        tvCategory.setText(category);
        tvCategory.setTextColor(ContextCompat.getColor(this, colorRes));

        tvHealthyRange.setText("Healthy Weight Range: " + minHealthy + " kg – " + maxHealthy + " kg");
        tvWaterIntake.setText("Daily Water Intake: " + waterL + " Litres");

        btnRecalculate.setOnClickListener(v -> finish());

        btnShare.setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, "My BMI is " + bmi + " (" + category + ") – via FitTrack");
            startActivity(Intent.createChooser(share, "Share Result"));
        });

        btnTips.setOnClickListener(v -> {
            MainActivity.lastCategory = getIntent().getStringExtra("category");
            // Go back to MainActivity and select Tips tab
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            intent.putExtra("open_tips", true);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
    }
}