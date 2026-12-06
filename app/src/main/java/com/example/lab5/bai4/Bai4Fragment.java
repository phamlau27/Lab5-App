package com.example.lab5.bai4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.lab5.R;

public class Bai4Fragment extends Fragment {

    private static final String ARG_NAME = "name";
    private static final String ARG_TITLE = "title";
    private static final String ARG_EMAIL = "email";
    private static final String ARG_PAGE = "page";

    public static Bai4Fragment newInstance(String name, String title, String email, int page) {
        Bai4Fragment fragment = new Bai4Fragment();
        Bundle args = new Bundle();
        args.putString(ARG_NAME, name);
        args.putString(ARG_TITLE, title);
        args.putString(ARG_EMAIL, email);
        args.putInt(ARG_PAGE, page);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.bai4_fragment_page, container, false);

        TextView tvName = view.findViewById(R.id.tv_name);
        TextView tvTitle = view.findViewById(R.id.tv_title);
        TextView tvEmail = view.findViewById(R.id.tv_email);
        TextView tvPageIndicator = view.findViewById(R.id.tv_page_indicator);

        if (getArguments() != null) {
            tvName.setText(getArguments().getString(ARG_NAME));
            tvTitle.setText(getArguments().getString(ARG_TITLE));
            tvEmail.setText(getArguments().getString(ARG_EMAIL));
            int page = getArguments().getInt(ARG_PAGE);
            tvPageIndicator.setText("Page " + page + " / 2");
        }

        return view;
    }
}