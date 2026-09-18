package com.example.reservationsystem.ui.shop;

import androidx.appcompat.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.example.reservationsystem.data.model.CartItem;
import com.example.reservationsystem.data.model.MenuItem;
import com.example.reservationsystem.data.model.Shop;
import com.example.reservationsystem.data.repository.MockDataRepository;
import com.example.reservationsystem.databinding.ActivityShopDetailBinding;
import com.example.reservationsystem.databinding.DialogMenuDetailBinding;
import com.example.reservationsystem.ui.order.OrderActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ShopDetailActivity extends AppCompatActivity {

    private ActivityShopDetailBinding binding;
    private MenuAdapter menuAdapter;
    private CartMiniAdapter cartMiniAdapter;

    private Shop shop;
    private List<CartItem> cartItems = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityShopDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        long shopId = getIntent().getLongExtra("shop_id", -1);
        if (shopId == -1) {
            finish();
            return;
        }

        shop = MockDataRepository.getShopById(shopId);
        if (shop == null) {
            Toast.makeText(this, "店铺不存在", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initViews();
        loadShopData();
    }

    private void initViews() {
        // 返回按钮
        binding.btnBack.setOnClickListener(v -> finish());

        // 菜单列表
        menuAdapter = new MenuAdapter(
                this::addToCart,
                this::showMenuDetailDialog
        );
        binding.rvMenu.setLayoutManager(new LinearLayoutManager(ShopDetailActivity.this));
        binding.rvMenu.setAdapter(menuAdapter);

        // 购物车迷你列表
        cartMiniAdapter = new CartMiniAdapter((item, newQuantity) -> {
            if (newQuantity <= 0) {
                cartItems.remove(item);
            } else {
                int index = cartItems.indexOf(item);
                if (index >= 0) {
                    CartItem existing = cartItems.get(index);
                    existing.setQuantity(newQuantity);
                }
            }
            updateCartUI();
        });
        binding.rvCartItems.setLayoutManager(new LinearLayoutManager(ShopDetailActivity.this));
        binding.rvCartItems.setAdapter(cartMiniAdapter);

        // 去结算按钮
        binding.btnSettle.setOnClickListener(v -> {
            if (cartItems.isEmpty()) {
                Toast.makeText(ShopDetailActivity.this, "购物车为空，请先添加菜品", Toast.LENGTH_SHORT).show();
                return;
            }
            CartHolder holder = CartHolder.getInstance();
            holder.setCartItems(new ArrayList<>(cartItems));
            holder.setShopId(shop.getId());
            holder.setShopName(shop.getName());
            holder.setDeliveryFee(shop.getDeliveryFee());

            Intent intent = new Intent(ShopDetailActivity.this, OrderActivity.class);
            intent.putExtra("shop_id", shop.getId());
            intent.putExtra("shop_name", shop.getName());
            startActivity(intent);
        });

        // 购物车图标点击 - 切换显示购物车清单
        binding.ivCartIcon.setOnClickListener(v -> toggleCartList());
    }

    private void loadShopData() {
        if (shop == null) return;

        binding.tvShopName.setText(shop.getName());
        binding.tvDeliveryTime.setText(shop.getDeliveryTime());
        binding.tvNoticeContent.setText(shop.getNotice());

        Glide.with(this)
                .load(shop.getImageResId())
                .centerCrop()
                .into(binding.ivShopThumb);

        menuAdapter.submitList(shop.getMenuItems());
        updateCartUI();
    }

    private void addToCart(MenuItem item) {
        int existingIndex = -1;
        for (int i = 0; i < cartItems.size(); i++) {
            if (cartItems.get(i).getMenuItem().getId() == item.getId()) {
                existingIndex = i;
                break;
            }
        }

        if (existingIndex >= 0) {
            CartItem existing = cartItems.get(existingIndex);
            existing.setQuantity(existing.getQuantity() + 1);
        } else {
            cartItems.add(new CartItem(item, 1, shop.getId()));
        }
        updateCartUI();
        Toast.makeText(this, "已添加" + item.getName(), Toast.LENGTH_SHORT).show();
    }

    private void toggleCartList() {
        if (cartItems.isEmpty()) {
            Toast.makeText(this, "购物车为空", Toast.LENGTH_SHORT).show();
            return;
        }
        binding.rvCartItems.setVisibility(
                binding.rvCartItems.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE);
    }

    private void updateCartUI() {
        cartMiniAdapter.submitList(cartItems);

        double totalPrice = 0;
        int totalCount = 0;
        for (CartItem item : cartItems) {
            totalPrice += item.getSubtotal();
            totalCount += item.getQuantity();
        }
        double deliveryFee = shop != null ? shop.getDeliveryFee() : 0.0;

        binding.tvTotalPrice.setText(String.format(Locale.getDefault(), "¥%.2f", totalPrice));
        binding.tvDeliveryFeeHint.setText("另需配送费¥" + (int) deliveryFee);

        // 更新去结算按钮文字
        if (totalCount > 0) {
            binding.btnSettle.setText("去结算(" + totalCount + ")");
        } else {
            binding.btnSettle.setText("去结算");
            binding.rvCartItems.setVisibility(View.GONE);
        }
    }

    private void showMenuDetailDialog(MenuItem menuItem) {
        DialogMenuDetailBinding dialogBinding = DialogMenuDetailBinding.inflate(getLayoutInflater());
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(dialogBinding.getRoot())
                .setCancelable(true)
                .create();

        dialogBinding.tvDetailName.setText(menuItem.getName());
        dialogBinding.tvDetailPrice.setText(String.format(Locale.getDefault(), "¥%.2f", menuItem.getPrice()));
        dialogBinding.tvDetailSales.setText("月售" + menuItem.getMonthlySales() + "份");
        dialogBinding.tvDetailIngredients.setText(menuItem.getIngredients());
        dialogBinding.tvDetailDescription.setText(menuItem.getDescription());

        Glide.with(this)
                .load(menuItem.getImageResId())
                .centerCrop()
                .into(dialogBinding.ivDetailImage);

        dialogBinding.btnCloseDetail.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }
}
