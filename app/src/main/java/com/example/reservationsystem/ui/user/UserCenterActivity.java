package com.example.reservationsystem.ui.user;

import androidx.appcompat.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Outline;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.reservationsystem.R;
import com.example.reservationsystem.ReservationApplication;
import com.example.reservationsystem.data.local.UserDao;
import com.example.reservationsystem.data.model.User;
import com.example.reservationsystem.databinding.ActivityUserCenterBinding;
import com.example.reservationsystem.databinding.DialogAvatarPickerBinding;
import com.example.reservationsystem.ui.login.LoginActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UserCenterActivity extends AppCompatActivity {

    private ActivityUserCenterBinding binding;
    private UserDao userDao;
    private long currentUserId = -1;
    private String currentAvatar = "";
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    // 头像资源映射
    private final Map<Integer, String> avatarMap = new HashMap<Integer, String>() {{
        put(R.id.avatar1, "avatar_casual");
        put(R.id.avatar2, "avatar_bookworm");
        put(R.id.avatar3, "avatar_sporty");
        put(R.id.avatar4, "avatar_foodie");
        put(R.id.avatar5, "avatar_catlover");
        put(R.id.avatar6, "avatar_coffee");
    }};

    // 头像名称 -> drawable resId 映射
    private final Map<String, Integer> avatarResMap = new HashMap<String, Integer>() {{
        put("avatar_casual", R.drawable.avatar_casual);
        put("avatar_bookworm", R.drawable.avatar_bookworm);
        put("avatar_sporty", R.drawable.avatar_sporty);
        put("avatar_foodie", R.drawable.avatar_foodie);
        put("avatar_catlover", R.drawable.avatar_catlover);
        put("avatar_coffee", R.drawable.avatar_coffee);
    }};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityUserCenterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        userDao = ReservationApplication.getInstance().getDatabase().userDao();

        // 设置头像圆形裁剪
        binding.ivAvatar.setClipToOutline(true);
        binding.ivAvatar.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view, Outline outline) {
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
            }
        });

        android.content.SharedPreferences prefs = getSharedPreferences("login_prefs", Context.MODE_PRIVATE);
        currentUserId = prefs.getLong("current_user_id", -1);

        loadUserInfo();
        initClicks();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUserInfo();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }

    private void loadUserInfo() {
        if (currentUserId == -1) return;

        executor.execute(() -> {
            User user = userDao.getUserById(currentUserId);
            runOnUiThread(() -> {
                if (user != null) {
                    binding.tvUsername.setText(user.getUsername());
                    binding.tvPhone.setText(!user.getPhone().isEmpty() ? user.getPhone() : "未设置手机号");
                    binding.tvPhoneDisplay.setText(!user.getPhone().isEmpty() ? user.getPhone() : "未设置");
                    currentAvatar = user.getAvatar();
                    // 加载头像（清除tint避免染色）
                    Integer avatarResId = avatarResMap.get(user.getAvatar());
                    if (avatarResId != null) {
                        binding.ivAvatar.setImageTintList(null);
                        binding.ivAvatar.setImageResource(avatarResId);
                    }
                }
            });
        });
    }

    private void initClicks() {
        // 返回
        binding.btnBack.setOnClickListener(v -> finish());

        // 头像点击 - 弹出选择弹窗
        binding.ivAvatar.setOnClickListener(v -> showAvatarPicker());

        // 地址管理
        binding.llAddressManage.setOnClickListener(v -> startActivity(new Intent(this, AddressManageActivity.class)));

        // 订单记录
        binding.llOrderHistory.setOnClickListener(v -> startActivity(new Intent(this, OrderHistoryActivity.class)));

        // 手机号设置
        binding.llPhoneSetting.setOnClickListener(v -> showPhoneEditDialog());

        // 切换账号
        binding.llSwitchAccount.setOnClickListener(v -> switchAccount());

        // 退出登录
        binding.llLogout.setOnClickListener(v -> logout());
    }

    private void showAvatarPicker() {
        DialogAvatarPickerBinding avatarBinding = DialogAvatarPickerBinding.inflate(
                LayoutInflater.from(this), null, false);

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setView(avatarBinding.getRoot())
                .setNegativeButton("取消", null)
                .create();

        dialog.show();

        // 给弹窗里每个头像设置圆形裁剪
        ImageView[] avatarViews = {
            avatarBinding.avatar1, avatarBinding.avatar2, avatarBinding.avatar3,
            avatarBinding.avatar4, avatarBinding.avatar5, avatarBinding.avatar6
        };
        for (ImageView iv : avatarViews) {
            iv.setClipToOutline(true);
            iv.setOutlineProvider(new ViewOutlineProvider() {
                @Override
                public void getOutline(View view, Outline outline) {
                    outline.setOval(0, 0, view.getWidth(), view.getHeight());
                }
            });
        }

        for (Map.Entry<Integer, String> entry : avatarMap.entrySet()) {
            ImageView iv = avatarBinding.getRoot().findViewById(entry.getKey());
            if (iv != null) {
                String avatarName = entry.getValue();
                iv.setOnClickListener(v -> {
                    selectAvatar(avatarName);
                    dialog.dismiss();
                });
            }
        }
    }

    private void selectAvatar(String avatarName) {
        executor.execute(() -> {
            userDao.updateAvatar(currentUserId, avatarName);
            runOnUiThread(() -> {
                currentAvatar = avatarName;
                Integer resId = avatarResMap.get(avatarName);
                if (resId != null) {
                    binding.ivAvatar.setImageTintList(null);
                    binding.ivAvatar.setImageResource(resId);
                }
                Toast.makeText(UserCenterActivity.this, "头像已更新", Toast.LENGTH_SHORT).show();
            });
        });
    }

    private void showPhoneEditDialog() {
        EditText editText = new EditText(this);
        editText.setHint("请输入手机号");
        editText.setInputType(InputType.TYPE_CLASS_PHONE);
        editText.setPadding(48, 32, 48, 32);
        editText.setTextSize(16);

        // 预填当前手机号
        executor.execute(() -> {
            User user = userDao.getUserById(currentUserId);
            runOnUiThread(() -> {
                if (user != null && !user.getPhone().isEmpty()) {
                    editText.setText(user.getPhone());
                }
            });
        });

        new MaterialAlertDialogBuilder(this)
                .setTitle("设置手机号")
                .setView(editText)
                .setPositiveButton("保存", (dialog, which) -> {
                    String phone = editText.getText().toString().trim();
                    if (phone.isEmpty()) {
                        Toast.makeText(UserCenterActivity.this, "手机号不能为空", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    executor.execute(() -> {
                        userDao.updatePhone(currentUserId, phone);
                        runOnUiThread(() -> {
                            binding.tvPhone.setText(phone);
                            binding.tvPhoneDisplay.setText(phone);
                            Toast.makeText(UserCenterActivity.this, "手机号已更新", Toast.LENGTH_SHORT).show();
                        });
                    });
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private void switchAccount() {
        new AlertDialog.Builder(this)
                .setTitle("切换账号")
                .setMessage("切换账号将返回登录页面，是否继续？")
                .setPositiveButton("确定", (dialog, which) -> {
                    getSharedPreferences("login_prefs", Context.MODE_PRIVATE)
                            .edit().remove("current_user_id").apply();
                    Intent intent = new Intent(UserCenterActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private void logout() {
        new AlertDialog.Builder(this)
                .setTitle("退出登录")
                .setMessage("确定要退出登录吗？")
                .setPositiveButton("退出", (dialog, which) -> {
                    getSharedPreferences("login_prefs", Context.MODE_PRIVATE).edit().clear().apply();
                    Intent intent = new Intent(UserCenterActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("取消", null)
                .show();
    }
}
