package com.example.reservationsystem.ui.order;

import androidx.appcompat.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.reservationsystem.ReservationApplication;
import com.example.reservationsystem.data.local.UserDao;
import com.example.reservationsystem.data.model.Address;
import com.example.reservationsystem.data.model.CartItem;
import com.example.reservationsystem.data.model.OrderRecord;
import com.example.reservationsystem.data.model.User;
import com.example.reservationsystem.databinding.ActivityOrderBinding;
import com.example.reservationsystem.ui.shop.CartHolder;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class OrderActivity extends AppCompatActivity {

    private ActivityOrderBinding binding;
    private OrderItemAdapter orderItemAdapter;
    private UserDao userDao;
    private long currentUserId = -1;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOrderBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        userDao = ReservationApplication.getInstance().getDatabase().userDao();

        android.content.SharedPreferences prefs = getSharedPreferences("login_prefs", Context.MODE_PRIVATE);
        currentUserId = prefs.getLong("current_user_id", -1);

        initViews();
        loadOrderData();
        loadUserAddress();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }

    private void initViews() {
        binding.btnBack.setOnClickListener(v -> finish());

        orderItemAdapter = new OrderItemAdapter();
        binding.rvOrderItems.setLayoutManager(new LinearLayoutManager(OrderActivity.this));
        binding.rvOrderItems.setAdapter(orderItemAdapter);

        binding.btnPay.setOnClickListener(v -> performPay());

        // 选择已保存地址
        binding.btnSelectAddress.setOnClickListener(v -> showAddressPicker());
    }

    private void loadOrderData() {
        CartHolder holder = CartHolder.getInstance();
        List<CartItem> cartItems = holder.getCartItems();
        String shopName = holder.getShopName();
        double deliveryFee = holder.getDeliveryFee();

        binding.tvOrderShopName.setText(shopName);
        orderItemAdapter.submitList(cartItems);

        double subtotal = 0;
        for (CartItem item : cartItems) {
            subtotal += item.getSubtotal();
        }
        double total = subtotal + deliveryFee;

        binding.tvSubtotal.setText(String.format(Locale.getDefault(), "¥%.2f", subtotal));
        binding.tvDeliveryFee.setText(String.format(Locale.getDefault(), "¥%.2f", deliveryFee));
        binding.tvOrderTotal.setText(String.format(Locale.getDefault(), "¥%.2f", total));
    }

    private void loadUserAddress() {
        if (currentUserId == -1) return;

        executor.execute(() -> {
            User user = userDao.getUserById(currentUserId);
            runOnUiThread(() -> {
                if (user != null && !user.getAddress().isEmpty()) {
                    binding.etAddress.setText(user.getAddress());
                }
            });
        });
    }

    private void showAddressPicker() {
        executor.execute(() -> {
            List<Address> addresses = userDao.getAddressesByUser(currentUserId);

            runOnUiThread(() -> {
                if (addresses.isEmpty()) {
                    Toast.makeText(OrderActivity.this, "暂无保存的地址，请先去「我的-收货地址」添加", Toast.LENGTH_LONG).show();
                    return;
                }

                String[] addressNames = new String[addresses.size()];
                for (int i = 0; i < addresses.size(); i++) {
                    Address addr = addresses.get(i);
                    addressNames[i] = addr.getName() + " | " + addr.getDetail() + " | " + addr.getPhone();
                }

                new AlertDialog.Builder(OrderActivity.this)
                        .setTitle("选择收货地址")
                        .setItems(addressNames, (dialog, which) -> {
                            Address selected = addresses.get(which);
                            binding.etAddress.setText(selected.getDetail());
                            // 同时保存到用户默认地址
                            executor.execute(() -> userDao.updateAddress(currentUserId, selected.getDetail()));
                            Toast.makeText(OrderActivity.this, "已选择「" + selected.getName() + "」", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("取消", null)
                        .show();
            });
        });
    }

    private void performPay() {
        String address = binding.etAddress.getText().toString().trim();
        if (address.isEmpty()) {
            Toast.makeText(this, "请输入收货地址", Toast.LENGTH_SHORT).show();
            return;
        }

        executor.execute(() -> {
            // 保存地址到用户信息
            if (currentUserId != -1) {
                userDao.updateAddress(currentUserId, address);
            }

            // 保存订单记录到数据库
            saveOrderRecord(address);

            runOnUiThread(() -> {
                Toast.makeText(OrderActivity.this, "订单提交成功！商家正在备餐中...", Toast.LENGTH_LONG).show();
                // 清空购物车
                CartHolder.clear();
                finish();
            });
        });
    }

    private void saveOrderRecord(String address) {
        CartHolder holder = CartHolder.getInstance();
        List<CartItem> cartItems = holder.getCartItems();
        String shopName = holder.getShopName();
        double deliveryFee = holder.getDeliveryFee();

        double subtotal = 0;
        for (CartItem item : cartItems) {
            subtotal += item.getSubtotal();
        }
        double total = subtotal + deliveryFee;

        // 构建菜品摘要
        StringBuilder summary = new StringBuilder();
        for (int i = 0; i < cartItems.size(); i++) {
            CartItem item = cartItems.get(i);
            if (i > 0) summary.append("、");
            summary.append(item.getMenuItem().getName()).append("x").append(item.getQuantity());
        }

        OrderRecord orderRecord = new OrderRecord(
                currentUserId, shopName, summary.toString(), total, deliveryFee, address, "已支付");

        userDao.insertOrder(orderRecord);
    }
}
