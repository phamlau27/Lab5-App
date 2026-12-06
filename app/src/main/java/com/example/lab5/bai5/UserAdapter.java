package com.example.lab5.bai5;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.TransitionManager;

import com.example.lab5.R;

import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    public interface OnDeleteClickListener {
        void onDelete(User user, int position);
    }

    private final List<User> userList;
    private final RecyclerView recyclerView;
    private final OnDeleteClickListener onDeleteClickListener;

    public UserAdapter(List<User> userList, RecyclerView recyclerView, OnDeleteClickListener onDeleteClickListener) {
        this.userList = userList;
        this.recyclerView = recyclerView;
        this.onDeleteClickListener = onDeleteClickListener;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.bai5_item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = userList.get(position);

        holder.tvName.setText(user.getName());
        holder.tvRole.setText(user.getRole());
        holder.tvEmail.setText("Email: " + user.getEmail());
        holder.tvPhone.setText("Phone: " + user.getPhone());
        holder.tvDepartment.setText("Phong ban: " + user.getDepartment());
        holder.tvBio.setText("Ghi chu: " + user.getBio());

        // Sync expanded state
        boolean isExpanded = user.isExpanded();
        holder.llDetails.setVisibility(isExpanded ? View.VISIBLE : View.GONE);
        holder.ivArrow.setRotation(isExpanded ? 180f : 0f);
        holder.tvExpandText.setText(isExpanded ? "Thu gọn" : "Xem thêm");

        // Toggle expand click listener with TransitionManager
        holder.btnToggleExpand.setOnClickListener(v -> {
            boolean nextExpandedState = !user.isExpanded();
            user.setExpanded(nextExpandedState);

            TransitionManager.beginDelayedTransition(recyclerView);

            holder.llDetails.setVisibility(nextExpandedState ? View.VISIBLE : View.GONE);
            holder.ivArrow.animate().rotation(nextExpandedState ? 180f : 0f).setDuration(250).start();
            holder.tvExpandText.setText(nextExpandedState ? "Thu gọn" : "Xem thêm");
        });

        // Delete button listener
        holder.btnDelete.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && onDeleteClickListener != null) {
                onDeleteClickListener.onDelete(user, pos);
            }
        });
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvRole, tvEmail, tvPhone, tvDepartment, tvBio, tvExpandText;
        ImageView ivArrow;
        ImageButton btnDelete;
        LinearLayout btnToggleExpand, llDetails;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvRole = itemView.findViewById(R.id.tv_role);
            tvEmail = itemView.findViewById(R.id.tv_email);
            tvPhone = itemView.findViewById(R.id.tv_phone);
            tvDepartment = itemView.findViewById(R.id.tv_department);
            tvBio = itemView.findViewById(R.id.tv_bio);
            tvExpandText = itemView.findViewById(R.id.tv_expand_text);
            ivArrow = itemView.findViewById(R.id.iv_arrow);
            btnDelete = itemView.findViewById(R.id.btn_delete);
            btnToggleExpand = itemView.findViewById(R.id.btn_toggle_expand);
            llDetails = itemView.findViewById(R.id.ll_details);
        }
    }
}