package com.ToobaShahid.fittrack;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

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
    }

    /**
     * Replaces the fragment container with the selected tab's fragment.
     */
    private void switchFragment(int menuId) {
        Fragment selected = null;

        if (menuId == R.id.nav_calculator) {
            selected = new com.ToobaShahid.fittrack.CalculatorFragment();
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