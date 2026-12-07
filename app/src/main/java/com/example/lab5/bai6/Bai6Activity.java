package com.example.lab5.bai6;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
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
        // 1. Heart Like AVD
        ivAvdLike.setOnClickListener(v -> {
            Drawable drawable = ivAvdLike.getDrawable();
            if (drawable instanceof AnimatedVectorDrawable) {
                AnimatedVectorDrawable avd = (AnimatedVectorDrawable) drawable;
                if (!isLiked) {
                    avd.start();
                    isLiked = true;
                    Toast.makeText(this, "Đã Thích! (AVD Start)", Toast.LENGTH_SHORT).show();
                } else {
                    avd.reset();
                    isLiked = false;
                    Toast.makeText(this, "Bỏ Thích! (AVD Reset)", Toast.LENGTH_SHORT).show();
                }
            } else if (drawable instanceof Animatable) {
                Animatable avd = (Animatable) drawable;
                if (!isLiked) {
                    avd.start();
                    isLiked = true;
                    Toast.makeText(this, "Đã Thích! (AVD Start)", Toast.LENGTH_SHORT).show();
                } else {
                    avd.stop();
                    isLiked = false;
                    Toast.makeText(this, "Bỏ Thích! (AVD Stop)", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 2. Play ↔ Pause AVD
        ivAvdPlayPause.setOnClickListener(v -> {
            Drawable drawable = ivAvdPlayPause.getDrawable();
            if (drawable instanceof AnimatedVectorDrawable) {
                AnimatedVectorDrawable avd = (AnimatedVectorDrawable) drawable;
                if (avd.isRunning()) {
                    avd.stop();
                }
                avd.start();
                isPlaying = !isPlaying;
                Toast.makeText(this, isPlaying ? "Pause (Morphing)" : "Play (Morphing)", Toast.LENGTH_SHORT).show();
            } else if (drawable instanceof Animatable) {
                Animatable avd = (Animatable) drawable;
                if (avd.isRunning()) {
                    avd.stop();
                }
                avd.start();
                isPlaying = !isPlaying;
                Toast.makeText(this, isPlaying ? "Pause (Morphing)" : "Play (Morphing)", Toast.LENGTH_SHORT).show();
            }
        });

        // 3. Loading to Check AVD
        ivAvdLoading.setOnClickListener(v -> {
            Drawable drawable = ivAvdLoading.getDrawable();
            if (drawable instanceof AnimatedVectorDrawable) {
                AnimatedVectorDrawable avd = (AnimatedVectorDrawable) drawable;
                if (!isCompleted) {
                    avd.start();
                    isCompleted = true;
                    Toast.makeText(this, "Hoàn tất! (Loading -> Check)", Toast.LENGTH_SHORT).show();
                } else {
                    avd.reset();
                    isCompleted = false;
                    Toast.makeText(this, "Đang tải... (Reset)", Toast.LENGTH_SHORT).show();
                }
            } else if (drawable instanceof Animatable) {
                Animatable avd = (Animatable) drawable;
                if (!isCompleted) {
                    avd.start();
                    isCompleted = true;
                    Toast.makeText(this, "Hoàn tất! (Loading -> Check)", Toast.LENGTH_SHORT).show();
                } else {
                    avd.stop();
                    isCompleted = false;
                    Toast.makeText(this, "Đang tải... (Reset)", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void setupOnboarding() {
        Bai6PagerAdapter adapter = new Bai6PagerAdapter(this);
        viewPager.setAdapter(adapter);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);

                // Smooth Dot indicator animation based on exact positionOffset
                updateDots(position, positionOffset);

                // Smooth fade out for Skip button when nearing/reaching last page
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
                // Trigger staggered entry animation on current fragment if available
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
        // Morph width from 8dp (inactive) to 24dp (active)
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