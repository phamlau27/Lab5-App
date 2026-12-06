package com.example.lab5.bai5;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab5.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Bai5Activity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private UserAdapter adapter;
    private List<User> userList;
    private List<User> fullList;
    private int nextUserId = 1;
    private boolean isFiltered = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bai5_activity_recycler);

        recyclerView = findViewById(R.id.recycler_view);
        Button btnAdd = findViewById(R.id.btn_add);
        Button btnRemove = findViewById(R.id.btn_remove);
        Button btnSort = findViewById(R.id.btn_sort);
        Button btnFilter = findViewById(R.id.btn_filter);

        initSampleData();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Custom / DefaultItemAnimator with tuned durations for smooth add/remove transitions
        DefaultItemAnimator itemAnimator = new DefaultItemAnimator();
        itemAnimator.setAddDuration(350);
        itemAnimator.setRemoveDuration(350);
        itemAnimator.setMoveDuration(350);
        itemAnimator.setChangeDuration(350);
        recyclerView.setItemAnimator(itemAnimator);

        adapter = new UserAdapter(userList, recyclerView, new UserAdapter.OnDeleteClickListener() {
            @Override
            public void onDelete(User user, int position) {
                // Lock duplicate click operations while item is animating deletion
                if (recyclerView.getItemAnimator() != null && recyclerView.getItemAnimator().isRunning()) {
                    Toast.makeText(Bai5Activity.this, "Đang xử lý animation, vui lòng chờ...", Toast.LENGTH_SHORT).show();
                    return;
                }
                userList.remove(position);
                fullList.remove(user);
                adapter.notifyItemRemoved(position);
                Toast.makeText(Bai5Activity.this, "Đã xóa: " + user.getName(), Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            if (isAnimating()) return;
            User newUser = new User(
                    nextUserId,
                    "Thành viên mới #" + nextUserId,
                    "Developer",
                    "dev" + nextUserId + "@uit.edu.vn",
                    "090" + (100000 + nextUserId),
                    "Công nghệ Phần mềm",
                    "Tài khoản được thêm mới tự động vào danh sách."
            );
            nextUserId++;
            userList.add(0, newUser);
            fullList.add(0, newUser);
            adapter.notifyItemInserted(0);
            recyclerView.scrollToPosition(0);
        });

        btnRemove.setOnClickListener(v -> {
            if (isAnimating()) return;
            if (!userList.isEmpty()) {
                User removed = userList.remove(0);
                fullList.remove(removed);
                adapter.notifyItemRemoved(0);
                Toast.makeText(Bai5Activity.this, "Đã xóa đầu: " + removed.getName(), Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(Bai5Activity.this, "Danh sách đang trống!", Toast.LENGTH_SHORT).show();
            }
        });

        btnSort.setOnClickListener(v -> {
            if (isAnimating()) return;
            Collections.sort(userList, new Comparator<User>() {
                @Override
                public int compare(User u1, User u2) {
                    return u1.getName().compareToIgnoreCase(u2.getName());
                }
            });
            adapter.notifyDataSetChanged();
            Toast.makeText(Bai5Activity.this, "Đã sắp xếp A-Z", Toast.LENGTH_SHORT).show();
        });

        btnFilter.setOnClickListener(v -> {
            if (isAnimating()) return;
            if (!isFiltered) {
                userList.clear();
                for (User u : fullList) {
                    if (u.getRole().toLowerCase().contains("manager") || u.getRole().toLowerCase().contains("lead")) {
                        userList.add(u);
                    }
                }
                isFiltered = true;
                btnFilter.setText("Hủy Lọc");
                Toast.makeText(Bai5Activity.this, "Đã lọc danh sách Manager / Lead", Toast.LENGTH_SHORT).show();
            } else {
                userList.clear();
                userList.addAll(fullList);
                isFiltered = false;
                btnFilter.setText("Lọc / Đặt lại");
                Toast.makeText(Bai5Activity.this, "Đã hiển thị toàn bộ danh sách", Toast.LENGTH_SHORT).show();
            }
            adapter.notifyDataSetChanged();
        });
    }

    private boolean isAnimating() {
        if (recyclerView.getItemAnimator() != null && recyclerView.getItemAnimator().isRunning()) {
            Toast.makeText(this, "Đang chạy animation...", Toast.LENGTH_SHORT).show();
            return true;
        }
        return false;
    }

    private void initSampleData() {
        fullList = new ArrayList<>();
        userList = new ArrayList<>();

        fullList.add(new User(nextUserId++, "Elizabeth Johnson", "Project Manager", "elizabethjohnson@example.com", "0912345678", "Quản lý Dự án", "Quản lý các dự án phần mềm ứng dụng di động."));
        fullList.add(new User(nextUserId++, "Catherine Johnson", "President of Sales", "catherinejohnson@example.com", "0922334455", "Kinh doanh", "Phụ trách tăng trưởng doanh thu sản phẩm."));
        fullList.add(new User(nextUserId++, "Alexander Smith", "Tech Lead", "alex.smith@example.com", "0933445566", "Kỹ thuật", "Định hướng kiến trúc phần mềm và hỗ trợ team."));
        fullList.add(new User(nextUserId++, "Beatrix Potter", "UI/UX Designer", "beatrix.p@example.com", "0944556677", "Thiết kế", "Thiết kế trải nghiệm người dùng và chuyển động animation."));
        fullList.add(new User(nextUserId++, "David Miller", "Android Developer", "david.m@example.com", "0955667788", "Phát triển App", "Chuyên sâu về Jetpack Compose, ViewPager2 và Animation."));

        userList.addAll(fullList);
    }
}