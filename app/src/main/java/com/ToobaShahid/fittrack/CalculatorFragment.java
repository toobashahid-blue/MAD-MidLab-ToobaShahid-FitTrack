package com.ToobaShahid.fittrack;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class CalculatorFragment extends Fragment {

    private EditText etName, etAge, etHeight, etWeight;
    private RadioGroup rgGender;
    private Spinner spActivity;
    private Button btnCalculate, btnReset;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calculator, container, false);

        // 1. Bind Views
        etName = view.findViewById(R.id.etName);
        etAge = view.findViewById(R.id.etAge);
        etHeight = view.findViewById(R.id.etHeight);
        etWeight = view.findViewById(R.id.etWeight);
        rgGender = view.findViewById(R.id.rgGender);
        spActivity = view.findViewById(R.id.spActivity);
        btnCalculate = view.findViewById(R.id.btnCalculate);
        btnReset = view.findViewById(R.id.btnReset);

        // 2. Setup Activity Level Spinner from arrays.xml
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.activity_levels,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spActivity.setAdapter(adapter);

        // 3. Button Click Listeners
        btnCalculate.setOnClickListener(v -> calculateBMI());
        btnReset.setOnClickListener(v -> resetForm());

        // 4. Restore state after rotation if available
        if (savedInstanceState != null) {
            restoreFormState(savedInstanceState);
        }

        return view;
    }

    /**
     * Validates inputs, calculates BMI, healthy weight range, and water intake,
     * then passes results to ResultActivity using Intent extras.
     */
    private void calculateBMI() {
        String name = etName.getText().toString().trim();
        String ageStr = etAge.getText().toString().trim();
        String heightStr = etHeight.getText().toString().trim();
        String weightStr = etWeight.getText().toString().trim();

        // Validation checks
        if (name.length() < 3) {
            etName.setError(getString(R.string.err_name));
            etName.requestFocus();
            return;
        }

        if (ageStr.isEmpty()) {
            etAge.setError("Please enter age");
            return;
        }
        int age = Integer.parseInt(ageStr);
        if (age < 5 || age > 100) {
            etAge.setError(getString(R.string.err_age));
            return;
        }

        if (rgGender.getCheckedRadioButtonId() == -1) {
            Toast.makeText(requireContext(), R.string.err_gender, Toast.LENGTH_SHORT).show();
            return;
        }

        if (heightStr.isEmpty()) {
            etHeight.setError("Please enter height");
            return;
        }
        double heightCm = Double.parseDouble(heightStr);
        if (heightCm < 50 || heightCm > 250) {
            etHeight.setError(getString(R.string.err_height));
            return;
        }

        if (weightStr.isEmpty()) {
            etWeight.setError("Please enter weight");
            return;
        }
        double weightKg = Double.parseDouble(weightStr);
        if (weightKg < 10 || weightKg > 300) {
            etWeight.setError(getString(R.string.err_weight));
            return;
        }

        // BMI formula: weight(kg) / height(m)^2
        double heightM = heightCm / 100.0;
        double bmi = weightKg / (heightM * heightM);
        bmi = Math.round(bmi * 10.0) / 10.0; // 1 decimal place

        // Category & Colour
        String category;
        int colorRes;
        if (bmi < 18.5) {
            category = "Underweight";
            colorRes = R.color.bmi_underweight;
        } else if (bmi < 25) {
            category = "Normal";
            colorRes = R.color.bmi_normal;
        } else if (bmi < 30) {
            category = "Overweight";
            colorRes = R.color.bmi_overweight;
        } else {
            category = "Obese";
            colorRes = R.color.bmi_obese;
        }
        MainActivity.lastCategory = category;

        // Healthy weight range = 18.5 * h^2 to 24.9 * h^2
        double minHealthy = Math.round(18.5 * heightM * heightM * 10.0) / 10.0;
        double maxHealthy = Math.round(24.9 * heightM * heightM * 10.0) / 10.0;

        // Daily water intake = weight * 35 ml (+500 ml if High activity)
        String activity = spActivity.getSelectedItem().toString();
        double waterMl = weightKg * 35;
        if (activity.equalsIgnoreCase("High")) {
            waterMl += 500;
        }
        double waterL = Math.round(waterMl / 100.0) / 10.0; // convert to litres, 1 decimal

        // Pass data to ResultActivity via Explicit Intent
        Intent intent = new Intent(requireContext(), ResultActivity.class);
        intent.putExtra("name", name);
        intent.putExtra("bmi", bmi);
        intent.putExtra("category", category);
        intent.putExtra("colorRes", colorRes);
        intent.putExtra("minHealthy", minHealthy);
        intent.putExtra("maxHealthy", maxHealthy);
        intent.putExtra("waterL", waterL);
        startActivity(intent);
    }

    /**
     * Clears all form fields.
     */
    private void resetForm() {
        etName.setText("");
        etAge.setText("");
        etHeight.setText("");
        etWeight.setText("");
        rgGender.clearCheck();
        spActivity.setSelection(0);
        etName.requestFocus();
    }

    /**
     * Saves all form values before rotation.
     */
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("saved_name", etName.getText().toString());
        outState.putString("saved_age", etAge.getText().toString());
        outState.putString("saved_height", etHeight.getText().toString());
        outState.putString("saved_weight", etWeight.getText().toString());
        outState.putInt("saved_gender", rgGender.getCheckedRadioButtonId());
        outState.putInt("saved_activity", spActivity.getSelectedItemPosition());
    }

    /**
     * Restores form values after rotation.
     */
    private void restoreFormState(Bundle savedInstanceState) {
        etName.setText(savedInstanceState.getString("saved_name", ""));
        etAge.setText(savedInstanceState.getString("saved_age", ""));
        etHeight.setText(savedInstanceState.getString("saved_height", ""));
        etWeight.setText(savedInstanceState.getString("saved_weight", ""));
        int genderId = savedInstanceState.getInt("saved_gender", -1);
        if (genderId != -1) {
            rgGender.check(genderId);
        }
        spActivity.setSelection(savedInstanceState.getInt("saved_activity", 0));
    }
}