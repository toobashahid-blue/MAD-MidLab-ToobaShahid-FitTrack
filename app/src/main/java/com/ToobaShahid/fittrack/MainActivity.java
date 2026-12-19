package com.ToobaShahid.fittrack;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    // Last calculated BMI category store karne ke liye
    public static String lastCategory = "None";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            switchFragment(item.getItemId());
            return true;
        });

        // Default tab on first launch
        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.nav_calculator);
        }

        // Agar ResultActivity se "Health Tips" par click karke aaye hain to Tips tab kholein
        if (getIntent().getBooleanExtra("open_tips", false)) {
            bottomNav.setSelectedItemId(R.id.nav_tips);
        }
    }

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
}