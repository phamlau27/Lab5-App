package com.example.lab5.bai6;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.lab5.R;

public class Bai6Fragment extends Fragment {

    private static final String ARG_TITLE = "title";
    private static final String ARG_DESC = "desc";
    private static final String ARG_POSITION = "position";

    private TextView tvTitle, tvDesc;
    private ImageView ivOnboarding;
    private Button btnAction;

    public static Bai6Fragment newInstance(String title, String desc, int position) {
        Bai6Fragment fragment = new Bai6Fragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, title);
        args.putString(ARG_DESC, desc);
        args.putInt(ARG_POSITION, position);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.bai6_fragment_onboarding, container, false);

        tvTitle = view.findViewById(R.id.tv_title);
        tvDesc = view.findViewById(R.id.tv_desc);
        ivOnboarding = view.findViewById(R.id.iv_onboarding);
        btnAction = view.findViewById(R.id.btn_action);

        if (getArguments() != null) {
            tvTitle.setText(getArguments().getString(ARG_TITLE));
            tvDesc.setText(getArguments().getString(ARG_DESC));
            int pos = getArguments().getInt(ARG_POSITION);

            if (pos == 2) {
                btnAction.setVisibility(View.VISIBLE);
                btnAction.setOnClickListener(v -> {
                    if (getActivity() != null) {
                        getActivity().finish();
                    }
                });
            } else {
                btnAction.setVisibility(View.GONE);
            }
        }

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        startStaggeredAnimation();
    }

    public void startStaggeredAnimation() {
        if (tvTitle == null || tvDesc == null || ivOnboarding == null) return;

        tvTitle.setAlpha(0f);
        tvTitle.setTranslationY(40f);

        tvDesc.setAlpha(0f);
        tvDesc.setTranslationY(40f);

        ivOnboarding.setAlpha(0f);
        ivOnboarding.setTranslationY(40f);

        if (btnAction != null && btnAction.getVisibility() == View.VISIBLE) {
            btnAction.setAlpha(0f);
            btnAction.setTranslationY(40f);
        }

        // Staggered entry (100ms difference)
        tvTitle.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(400)
                .setStartDelay(0)
                .start();

        tvDesc.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(400)
                .setStartDelay(100)
                .start();

        ivOnboarding.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(400)
                .setStartDelay(200)
                .start();

        if (btnAction != null && btnAction.getVisibility() == View.VISIBLE) {
            btnAction.animate()
                    .alpha(1f)
                    .translationY(0f)
                    .setDuration(400)
                    .setStartDelay(300)
                    .start();
        }
    }
}