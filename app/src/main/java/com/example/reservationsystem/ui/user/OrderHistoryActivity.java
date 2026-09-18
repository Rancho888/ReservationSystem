package com.example.reservationsystem.ui.user;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.reservationsystem.R;
import com.example.reservationsystem.ReservationApplication;
import com.example.reservationsystem.data.local.UserDao;
import com.example.reservationsystem.data.model.OrderRecord;
import com.example.reservationsystem.databinding.ActivityOrderHistoryBinding;
import com.example.reservationsystem.databinding.ItemOrderRecordBinding;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class OrderHistoryActivity extends AppCompatActivity {

    private ActivityOrderHistoryBinding binding;
    private UserDao userDao;
    private final OrderAdapter orderAdapter = new OrderAdapter();
    private long currentUserId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOrderHistoryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        userDao = ReservationApplication.getInstance().getDatabase().userDao();

        android.content.SharedPreferences prefs = getSharedPreferences("login_prefs", Context.MODE_PRIVATE);
        currentUserId = prefs.getLong("current_user_id", -1);

        binding.btnBack.setOnClickListener(v -> finish());

        binding.rvOrders.setLayoutManager(new LinearLayoutManager(OrderHistoryActivity.this));
        binding.rvOrders.setAdapter(orderAdapter);

        observeOrders();
    }

    private void observeOrders() {
        userDao.getOrdersByUser(currentUserId).observe(this, new Observer<List<OrderRecord>>() {
            @Override
            public void onChanged(List<OrderRecord> orders) {
                orderAdapter.submitList(orders);
                if (orders == null || orders.isEmpty()) {
                    binding.tvEmpty.setVisibility(View.VISIBLE);
                    binding.rvOrders.setVisibility(View.GONE);
                } else {
                    binding.tvEmpty.setVisibility(View.GONE);
                    binding.rvOrders.setVisibility(View.VISIBLE);
                }
            }
        });
    }

    class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.ViewHolder> {

        private List<OrderRecord> orders = new ArrayList<>();
        private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());

        void submitList(List<OrderRecord> list) {
            orders = list != null ? list : new ArrayList<>();
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ItemOrderRecordBinding binding = ItemOrderRecordBinding.inflate(
                    LayoutInflater.from(parent.getContext()), parent, false);
            return new ViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            holder.bind(orders.get(position));
        }

        @Override
        public int getItemCount() {
            return orders.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            private final ItemOrderRecordBinding binding;

            ViewHolder(ItemOrderRecordBinding binding) {
                super(binding.getRoot());
                this.binding = binding;
            }

            void bind(OrderRecord order) {
                binding.tvShopName.setText(order.getShopName());
                binding.tvItems.setText(order.getItemsSummary());
                binding.tvPrice.setText(String.format(Locale.getDefault(), "¥%.2f", order.getTotalPrice()));
                binding.tvTime.setText(dateFormat.format(new Date(order.getCreateTime())));
                binding.tvStatus.setText(order.getStatus());

                // 根据状态设置颜色
                int colorRes;
                switch (order.getStatus()) {
                    case "已支付":
                        colorRes = R.color.primary_blue;
                        break;
                    case "配送中":
                        colorRes = R.color.accent_orange;
                        break;
                    case "已完成":
                        colorRes = R.color.olive_green;
                        break;
                    case "已取消":
                        colorRes = R.color.gray;
                        break;
                    default:
                        colorRes = R.color.gray;
                        break;
                }
                binding.tvStatus.setBackgroundColor(
                        binding.getRoot().getContext().getColor(colorRes));
            }
        }
    }
}
