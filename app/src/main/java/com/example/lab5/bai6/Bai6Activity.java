package com.example.lab5.bai6;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.lab5.R;

public class Bai6Activity extends AppCompatActivity {

    private ImageView ivAvdLike, ivAvdPlayPause, ivAvdLoading;
    private ViewPager2 viewPager;
    private View dot0, dot1, dot2;
    private TextView btnSkip;

    private boolean isLiked = false;
    private boolean isPlaying = false;
    private boolean isCompleted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bai6_activity_avd_onboarding);

        ivAvdLike = findViewById(R.id.iv_avd_like);
        ivAvdPlayPause = findViewById(R.id.iv_avd_play_pause);
        ivAvdLoading = findViewById(R.id.iv_avd_loading);

        viewPager = findViewById(R.id.viewPagerOnboarding);
        dot0 = findViewById(R.id.dot0);
        dot1 = findViewById(R.id.dot1);
        dot2 = findViewById(R.id.dot2);
        btnSkip = findViewById(R.id.btn_skip);

        setupAVD();
        setupOnboarding();

        btnSkip.setOnClickListener(v -> {
            finish();
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }

    private void setupAVD() {
        // 1. Nút Like (Trái tim phình to & đổi màu đỏ -> xám)
        ivAvdLike.setOnClickListener(v -> {
            if (!isLiked) {
                ivAvdLike.setImageResource(R.drawable.avd_heart_like);
                startAnimatable(ivAvdLike.getDrawable());
                isLiked = true;
                Toast.makeText(this, "Đã Thích! (Phình to & Đổi màu đỏ)", Toast.LENGTH_SHORT).show();
            } else {
                ivAvdLike.setImageResource(R.drawable.avd_heart_unlike);
                startAnimatable(ivAvdLike.getDrawable());
                isLiked = false;
                Toast.makeText(this, "Bỏ Thích! (Đổi về màu xám)", Toast.LENGTH_SHORT).show();
            }
        });

        // 2. Nút Play ↔ Pause (Biến hình morphing pathData)
        ivAvdPlayPause.setOnClickListener(v -> {
            if (!isPlaying) {
                ivAvdPlayPause.setImageResource(R.drawable.avd_play_to_pause);
                startAnimatable(ivAvdPlayPause.getDrawable());
                isPlaying = true;
                Toast.makeText(this, "Play ➔ Pause (Morphing)", Toast.LENGTH_SHORT).show();
            } else {
                ivAvdPlayPause.setImageResource(R.drawable.avd_pause_to_play);
                startAnimatable(ivAvdPlayPause.getDrawable());
                isPlaying = false;
                Toast.makeText(this, "Pause ➔ Play (Morphing)", Toast.LENGTH_SHORT).show();
            }
        });

        // 3. Đang tải → Hoàn tất (Loading ring -> Checkmark xanh)
        ivAvdLoading.setOnClickListener(v -> {
            if (!isCompleted) {
                ivAvdLoading.setImageResource(R.drawable.avd_loading_to_check);
                startAnimatable(ivAvdLoading.getDrawable());
                isCompleted = true;
                Toast.makeText(this, "Hoàn tất! (Hiện dấu tích)", Toast.LENGTH_SHORT).show();
            } else {
                ivAvdLoading.setImageResource(R.drawable.avd_check_to_loading);
                startAnimatable(ivAvdLoading.getDrawable());
                isCompleted = false;
                Toast.makeText(this, "Đang tải lại...", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startAnimatable(Drawable drawable) {
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
            animatable.start();
        }
    }

    private void setupOnboarding() {
        Bai6PagerAdapter adapter = new Bai6PagerAdapter(this);
        viewPager.setAdapter(adapter);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);

                // Indicator dots trượt/giãn nở/đổi màu theo positionOffset ngón tay vuốt
                updateDots(position, positionOffset);

                // Nút "Bỏ qua" (Skip) mờ dần khi vuốt đến trang cuối
                if (position == 1) {
                    btnSkip.setAlpha(1.0f - positionOffset);
                    btnSkip.setVisibility(View.VISIBLE);
                } else if (position >= 2) {
                    btnSkip.setAlpha(0.0f);
                    btnSkip.setVisibility(View.GONE);
                } else {
                    btnSkip.setAlpha(1.0f);
                    btnSkip.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                // Trigger staggered entry animation (so le 100ms) khi chọn trang
                Fragment fragment = getSupportFragmentManager().findFragmentByTag("f" + position);
                if (fragment instanceof Bai6Fragment) {
                    ((Bai6Fragment) fragment).startStaggeredAnimation();
                }
            }
        });
    }

    private void updateDots(int position, float positionOffset) {
        float p0 = 0f, p1 = 0f, p2 = 0f;

        if (position == 0) {
            p0 = 1.0f - positionOffset;
            p1 = positionOffset;
            p2 = 0f;
        } else if (position == 1) {
            p0 = 0f;
            p1 = 1.0f - positionOffset;
            p2 = positionOffset;
        } else if (position >= 2) {
            p0 = 0f;
            p1 = 0f;
            p2 = 1.0f;
        }

        setDotState(dot0, p0);
        setDotState(dot1, p1);
        setDotState(dot2, p2);
    }

    private void setDotState(View dot, float factor) {
        int minWidthDp = 8;
        int maxWidthDp = 24;
        int widthDp = (int) (minWidthDp + (maxWidthDp - minWidthDp) * factor);

        float density = getResources().getDisplayMetrics().density;
        android.view.ViewGroup.LayoutParams params = dot.getLayoutParams();
        params.width = (int) (widthDp * density);
        dot.setLayoutParams(params);

        dot.setAlpha(0.4f + 0.6f * factor);
    }
}