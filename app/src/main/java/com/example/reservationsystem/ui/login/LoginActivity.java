package com.example.reservationsystem.ui.login;

import androidx.appcompat.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.reservationsystem.ReservationApplication;
import com.example.reservationsystem.data.local.UserDao;
import com.example.reservationsystem.data.model.User;
import com.example.reservationsystem.databinding.ActivityLoginBinding;
import com.example.reservationsystem.databinding.DialogForgotPasswordBinding;
import com.example.reservationsystem.databinding.DialogRegisterBinding;
import com.example.reservationsystem.data.main.MainActivity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private UserDao userDao;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 检查记住密码
        loadRememberedCredentials();

        // 登录按钮
        binding.btnLogin.setOnClickListener(v -> performLogin());

        // 注册按钮
        binding.btnRegister.setOnClickListener(v -> showRegisterDialog());

        // 忘记密码
        binding.tvForgotPassword.setOnClickListener(v -> showForgotPasswordDialog());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }

    private void loadRememberedCredentials() {
        android.content.SharedPreferences prefs = getSharedPreferences("login_prefs", Context.MODE_PRIVATE);
        boolean remember = prefs.getBoolean("remember_password", false);
        if (remember) {
            binding.cbRemember.setChecked(true);
            binding.etUsername.setText(prefs.getString("saved_username", ""));
            binding.etPassword.setText(prefs.getString("saved_password", ""));
        }
    }

    private void saveRememberedCredentials() {
        android.content.SharedPreferences prefs = getSharedPreferences("login_prefs", Context.MODE_PRIVATE);
        android.content.SharedPreferences.Editor editor = prefs.edit();
        if (binding.cbRemember.isChecked()) {
            editor.putBoolean("remember_password", true);
            editor.putString("saved_username", binding.etUsername.getText().toString().trim());
            editor.putString("saved_password", binding.etPassword.getText().toString().trim());
        } else {
            editor.putBoolean("remember_password", false);
            editor.remove("saved_username");
            editor.remove("saved_password");
        }
        editor.apply();
    }

    private void performLogin() {
        String username = binding.etUsername.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        if (username.isEmpty()) {
            binding.tilUsername.setError("请输入用户名");
            return;
        }
        if (password.isEmpty()) {
            binding.tilPassword.setError("请输入密码");
            return;
        }

        binding.tilUsername.setError(null);
        binding.tilPassword.setError(null);

        binding.btnLogin.setEnabled(false);

        executor.execute(() -> {
            try {
                if (userDao == null) {
                    userDao = ReservationApplication.getInstance().getDatabase().userDao();
                }
                User user = userDao.login(username, password);

                runOnUiThread(() -> {
                    binding.btnLogin.setEnabled(true);
                    if (user != null) {
                        // 登录成功
                        saveRememberedCredentials();
                        // 保存当前登录用户ID
                        android.content.SharedPreferences prefs = getSharedPreferences("login_prefs", Context.MODE_PRIVATE);
                        prefs.edit().putLong("current_user_id", user.getId()).apply();

                        Toast.makeText(LoginActivity.this, "登录成功，欢迎" + user.getUsername(), Toast.LENGTH_SHORT).show();
                        try {
                            startActivity(new Intent(LoginActivity.this, MainActivity.class));
                            finish();
                        } catch (Exception e) {
                            Toast.makeText(LoginActivity.this, "跳转失败：" + e.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    } else {
                        Toast.makeText(LoginActivity.this, "用户名或密码错误", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    binding.btnLogin.setEnabled(true);
                    Toast.makeText(LoginActivity.this, "登录失败：" + e.getMessage(), Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    private void showRegisterDialog() {
        DialogRegisterBinding dialogBinding = DialogRegisterBinding.inflate(getLayoutInflater());
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(dialogBinding.getRoot())
                .setCancelable(true)
                .create();

        dialogBinding.btnCancelReg.setOnClickListener(v -> dialog.dismiss());

        dialogBinding.btnConfirmReg.setOnClickListener(v -> {
            String username = dialogBinding.etRegUsername.getText().toString().trim();
            String password = dialogBinding.etRegPassword.getText().toString().trim();
            String phone = dialogBinding.etRegPhone.getText().toString().trim();

            if (username.isEmpty()) {
                dialogBinding.tilRegUsername.setError("请输入用户名");
                return;
            }
            if (password.isEmpty()) {
                dialogBinding.tilRegPassword.setError("请输入密码");
                return;
            }

            executor.execute(() -> {
                User existingUser = userDao.getUserByUsername(username);

                if (existingUser != null) {
                    runOnUiThread(() -> Toast.makeText(LoginActivity.this, "用户名已存在", Toast.LENGTH_SHORT).show());
                    return;
                }

                userDao.insertUser(new User(username, password, phone));

                runOnUiThread(() -> {
                    Toast.makeText(LoginActivity.this, "注册成功，请登录", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                    // 自动填充注册信息
                    binding.etUsername.setText(username);
                    binding.etPassword.setText(password);
                });
            });
        });

        dialog.show();
    }

    private void showForgotPasswordDialog() {
        DialogForgotPasswordBinding dialogBinding = DialogForgotPasswordBinding.inflate(getLayoutInflater());
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(dialogBinding.getRoot())
                .setCancelable(true)
                .create();

        dialogBinding.btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialogBinding.btnConfirmReset.setOnClickListener(v -> {
            String username = dialogBinding.etResetUsername.getText().toString().trim();
            String newPassword = dialogBinding.etNewPassword.getText().toString().trim();

            if (username.isEmpty()) {
                dialogBinding.tilResetUsername.setError("请输入用户名");
                return;
            }
            if (newPassword.isEmpty()) {
                dialogBinding.tilNewPassword.setError("请输入新密码");
                return;
            }

            executor.execute(() -> {
                int rows = userDao.updatePassword(username, newPassword);

                runOnUiThread(() -> {
                    if (rows > 0) {
                        Toast.makeText(LoginActivity.this, "密码重置成功", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                    } else {
                        Toast.makeText(LoginActivity.this, "用户名不存在", Toast.LENGTH_SHORT).show();
                    }
                });
            });
        });

        dialog.show();
    }
}
