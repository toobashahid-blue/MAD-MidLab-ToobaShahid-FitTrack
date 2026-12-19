package com.ToobaShahid.fittrack;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AboutFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_about, container, false);

        Button btnWho = view.findViewById(R.id.btnWho);
        Button btnEmergency = view.findViewById(R.id.btnEmergency);

        // Implicit Intent: Open WHO BMI page in browser
        btnWho.setOnClickListener(v -> {
            Intent browser = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.who.int/news-room/fact-sheets/detail/obesity-and-overweight"));
            startActivity(browser);
        });

        // Implicit Intent: Open dialer with 1122
        btnEmergency.setOnClickListener(v -> {
            Intent dial = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:1122"));
            startActivity(dial);
        });

        return view;
    }
}