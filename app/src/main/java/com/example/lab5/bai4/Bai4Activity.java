package com.example.lab5.bai4;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.example.lab5.R;

public class Bai4Activity extends AppCompatActivity {

    private ViewPager2 viewPager2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bai4_activity_viewpager);

        viewPager2 = findViewById(R.id.viewPager2);
        Bai4PagerAdapter adapter = new Bai4PagerAdapter(this);
        viewPager2.setAdapter(adapter);

        // Set screen slide animation transformer
        viewPager2.setPageTransformer(new ZoomOutPageTransformer());
    }
}