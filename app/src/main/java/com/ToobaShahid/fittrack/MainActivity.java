package com.ToobaShahid.fittrack;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    // Last calculated BMI category (TipsFragment reads this)
    public static String lastCategory = "None";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Create notification channel once
        NotificationHelper.createChannel(this);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            switchFragment(item.getItemId());
            return true;
        });

        // Check if opened from ResultActivity's "Health Tips" button
        if (getIntent().getBooleanExtra("open_tips", false)) {
            bottomNav.setSelectedItemId(R.id.nav_tips);
            getIntent().removeExtra("open_tips");
        } else if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.nav_calculator);
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        if (intent.getBooleanExtra("open_tips", false)) {
            BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
            bottomNav.setSelectedItemId(R.id.nav_tips);
            intent.removeExtra("open_tips");
        }
    }

    /**
     * Replaces the fragment container with the selected tab's fragment.
     */
    private void switchFragment(int menuId) {
        Fragment selected = null;

        if (menuId == R.id.nav_calculator) {
            selected = new CalculatorFragment();
        } else if (menuId == R.id.nav_tips) {
            selected = new TipsFragment();
        } else if (menuId == R.id.nav_about) {
            selected = new AboutFragment();
        }

        if (selected != null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, selected)
                    .commit();
        }
    }

    // ---------------- Options Menu ----------------

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_reset) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.dialog_reset_title)
                    .setMessage(R.string.dialog_reset_msg)
                    .setPositiveButton(R.string.yes, (dialog, which) -> {
                        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
                        bottomNav.setSelectedItemId(R.id.nav_calculator);
                        Toast.makeText(this, "Form reset", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton(R.string.no, null)
                    .show();
            return true;

        } else if (id == R.id.action_water_reminder) {
            NotificationHelper.showWaterReminder(this, "User");
            return true;

        } else if (id == R.id.action_about) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.about_title)
                    .setMessage(R.string.about_dialog_msg)
                    .setPositiveButton("OK", null)
                    .show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}