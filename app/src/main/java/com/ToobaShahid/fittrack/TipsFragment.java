package com.ToobaShahid.fittrack;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class TipsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tips, container, false);

        TextView tvHeader = view.findViewById(R.id.tvTipsHeader);
        TextView tvContent = view.findViewById(R.id.tvTipsContent);

        // Get last category from MainActivity shared field
        String category = "None";
        if (getActivity() instanceof MainActivity) {
            category = ((MainActivity) getActivity()).lastCategory;
        }

        if (category == null || category.equals("None")) {
            tvHeader.setText(R.string.tab_tips);
            tvContent.setText(R.string.tips_no_result);
        } else {
            tvHeader.setText(getString(R.string.tips_header, category));
            int arrayRes = getTipsArrayForCategory(category);
            String[] tips = getResources().getStringArray(arrayRes);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < tips.length; i++) {
                sb.append("• ").append(tips[i]).append("\n\n");
            }
            tvContent.setText(sb.toString().trim());
        }

        return view;
    }

    private int getTipsArrayForCategory(String category) {
        switch (category) {
            case "Underweight": return R.array.tips_underweight;
            case "Overweight": return R.array.tips_overweight;
            case "Obese": return R.array.tips_obese;
            default: return R.array.tips_normal;
        }
    }
}