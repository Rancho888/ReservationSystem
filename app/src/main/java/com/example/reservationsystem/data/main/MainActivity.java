package com.example.reservationsystem.data.main;

import androidx.appcompat.app.AlertDialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.reservationsystem.R;
import com.example.reservationsystem.data.repository.AiRepository;
import com.example.reservationsystem.data.repository.MockDataRepository;
import com.example.reservationsystem.databinding.ActivityMainBinding;
import com.example.reservationsystem.databinding.DialogAiInputBinding;
import com.example.reservationsystem.databinding.DialogAiResultBinding;
import com.example.reservationsystem.ui.shop.ShopAdapter;
import com.example.reservationsystem.ui.shop.ShopDetailActivity;
import com.example.reservationsystem.ui.user.UserCenterActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private ShopAdapter shopAdapter;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 设置FAB AI图标
        binding.fabAiAssistant.setImageTintList(null);
        binding.fabAiAssistant.setImageResource(R.drawable.ai_avatar_mascot);

        initRecyclerView();
        initAiAssistant();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }

    private void initRecyclerView() {
        shopAdapter = new ShopAdapter(shop -> {
            Intent intent = new Intent(MainActivity.this, ShopDetailActivity.class);
            intent.putExtra("shop_id", shop.getId());
            startActivity(intent);
        });

        binding.rvShopList.setLayoutManager(new LinearLayoutManager(MainActivity.this));
        binding.rvShopList.setAdapter(shopAdapter);

        // 加载模拟数据
        shopAdapter.submitList(MockDataRepository.getShops());
        // 设置Banner图片（作为RecyclerView Header）
        shopAdapter.setBannerImage(R.drawable.banner_new_store);

        // 下拉刷新
        binding.srlShopList.setOnRefreshListener(() -> {
            binding.srlShopList.setRefreshing(false);
            shopAdapter.submitList(MockDataRepository.getShops());
            Toast.makeText(MainActivity.this, "已刷新", Toast.LENGTH_SHORT).show();
        });

        // 用户中心入口
        binding.ivUserCenter.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, UserCenterActivity.class));
        });
    }

    private void initAiAssistant() {
        binding.fabAiAssistant.setOnClickListener(v -> showAiInputDialog());
    }

    private void showAiInputDialog() {
        DialogAiInputBinding inputBinding = DialogAiInputBinding.inflate(
                LayoutInflater.from(this), null, false);

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setView(inputBinding.getRoot())
                .setPositiveButton("询问", (d, which) -> {
                    String query = inputBinding.etQuery.getText().toString().trim();
                    if (!query.isEmpty()) {
                        askAi(query);
                    } else {
                        Toast.makeText(MainActivity.this, "请输入您的问题", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("取消", null)
                .create();

        dialog.show();

        // 设置按钮颜色
        dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setTextColor(getColor(R.color.primary_blue));

        // 快捷标签点击事件
        inputBinding.chipSpicy.setOnClickListener(v -> inputBinding.etQuery.setText("推荐辣的"));
        inputBinding.chipCheap.setOnClickListener(v -> inputBinding.etQuery.setText("推荐实惠便宜的"));
        inputBinding.chipQuick.setOnClickListener(v -> inputBinding.etQuery.setText("推荐送餐快的"));
    }

    private void askAi(String query) {
        AlertDialog progressDialog = new MaterialAlertDialogBuilder(this)
                .setView(createLoadingView())
                .setCancelable(false)
                .create();
        progressDialog.show();

        executor.execute(() -> {
            String result = AiRepository.getAiRecommendation(query);

            runOnUiThread(() -> {
                progressDialog.dismiss();
                showAiResultDialog(result);
            });
        });
    }

    private View createLoadingView() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(LinearLayout.VERTICAL);
        linearLayout.setGravity(Gravity.CENTER);
        linearLayout.setPadding(64, 56, 64, 56);

        ProgressBar progressBar = new ProgressBar(this);
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(getColor(R.color.accent_orange)));
        linearLayout.addView(progressBar);

        TextView textView = new TextView(this);
        textView.setText("🤖 AI 正在思考中，请稍候...");
        textView.setTextSize(16);
        textView.setPadding(0, 20, 0, 0);
        textView.setGravity(Gravity.CENTER);
        textView.setTextColor(getColor(R.color.text_primary));
        linearLayout.addView(textView);

        return linearLayout;
    }

    private void showAiResultDialog(String reply) {
        DialogAiResultBinding resultBinding = DialogAiResultBinding.inflate(
                LayoutInflater.from(this), null, false);
        resultBinding.tvAiReply.setText(reply);

        new MaterialAlertDialogBuilder(this)
                .setView(resultBinding.getRoot())
                .setPositiveButton("好的", (d, w) -> {})
                .create()
                .show();
    }
}
