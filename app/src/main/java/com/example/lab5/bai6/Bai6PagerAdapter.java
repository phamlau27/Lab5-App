package com.example.lab5.bai6;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class Bai6PagerAdapter extends FragmentStateAdapter {

    public Bai6PagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return Bai6Fragment.newInstance(
                        "Chào mừng đến với UIT App",
                        "Trải nghiệm ứng dụng di động mượt mà với các hiệu ứng Animation hiện đại.",
                        0
                );
            case 1:
                return Bai6Fragment.newInstance(
                        "Đồ họa Vector Động",
                        "Tích hợp AnimatedVectorDrawable cho nút bấm, icon mượt mà và linh hoạt.",
                        1
                );
            case 2:
            default:
                return Bai6Fragment.newInstance(
                        "Sẵn sàng Khám phá",
                        "Hãy bắt đầu trải nghiệm ngay các tính năng ấn tượng trong môn học Android!",
                        2
                );
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}