package com.example.lab5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab5.bai1_2.MainActivity;
import com.example.lab5.bai3.Main2Activity;
import com.example.lab5.bai4.Bai4Activity;
import com.example.lab5.bai5.Bai5Activity;
import com.example.lab5.bai6.Bai6Activity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        Button btnBai1 = findViewById(R.id.btn_bai1);
        Button btnBai2 = findViewById(R.id.btn_bai2);
        Button btnBai3 = findViewById(R.id.btn_bai3);
        Button btnBai4 = findViewById(R.id.btn_bai4);
        Button btnBai5 = findViewById(R.id.btn_bai5);
        Button btnBai6 = findViewById(R.id.btn_bai6);

        // Bài 1 & Bài 2 open MainActivity (bai1_2 package)
        btnBai1.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, MainActivity.class);
            startActivity(intent);
        });

        btnBai2.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, MainActivity.class);
            startActivity(intent);
        });

        // Bài 3 opens Main2Activity (bai3 package) with right-to-left transition
        btnBai3.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, Main2Activity.class);
            startActivity(intent);
            overridePendingTransition(R.anim.bai3_slide_in_right, R.anim.bai3_slide_out_left);
        });

        // Bài 4 opens Bai4Activity
        btnBai4.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, Bai4Activity.class);
            startActivity(intent);
        });

        // Bài 5 opens Bai5Activity
        btnBai5.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, Bai5Activity.class);
            startActivity(intent);
        });

        // Bài 6 opens Bai6Activity
        btnBai6.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, Bai6Activity.class);
            startActivity(intent);
        });
    }
}