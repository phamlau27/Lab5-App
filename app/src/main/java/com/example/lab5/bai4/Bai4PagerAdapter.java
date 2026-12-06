package com.example.lab5.bai4;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class Bai4PagerAdapter extends FragmentStateAdapter {

    public Bai4PagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            return Bai4Fragment.newInstance(
                    "Elizabeth Johnson",
                    "Project Manager",
                    "elizabethjohnson@example.com",
                    1
            );
        } else {
            return Bai4Fragment.newInstance(
                    "Catherine Johnson",
                    "President of Sales",
                    "catherinejohnson@example.com",
                    2
            );
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}