package com.example.reservationsystem.ui.user;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.reservationsystem.ReservationApplication;
import com.example.reservationsystem.data.local.UserDao;
import com.example.reservationsystem.data.model.Address;
import com.example.reservationsystem.databinding.ActivityAddressManageBinding;
import com.example.reservationsystem.databinding.DialogAddressEditBinding;
import com.example.reservationsystem.databinding.ItemAddressBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AddressManageActivity extends AppCompatActivity {

    private ActivityAddressManageBinding binding;
    private UserDao userDao;
    private final AddressAdapter addressAdapter = new AddressAdapter();
    private long currentUserId = -1;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddressManageBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        userDao = ReservationApplication.getInstance().getDatabase().userDao();

        android.content.SharedPreferences prefs = getSharedPreferences("login_prefs", Context.MODE_PRIVATE);
        currentUserId = prefs.getLong("current_user_id", -1);

        binding.btnBack.setOnClickListener(v -> finish());
        binding.btnAddAddress.setOnClickListener(v -> showEditDialog(null));

        binding.rvAddresses.setLayoutManager(new LinearLayoutManager(AddressManageActivity.this));
        binding.rvAddresses.setAdapter(addressAdapter);

        loadAddresses();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAddresses();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }

    private void loadAddresses() {
        executor.execute(() -> {
            List<Address> addresses = userDao.getAddressesByUser(currentUserId);
            runOnUiThread(() -> {
                addressAdapter.submitList(addresses);
                if (addresses.isEmpty()) {
                    binding.tvEmpty.setVisibility(View.VISIBLE);
                    binding.rvAddresses.setVisibility(View.GONE);
                } else {
                    binding.tvEmpty.setVisibility(View.GONE);
                    binding.rvAddresses.setVisibility(View.VISIBLE);
                }
            });
        });
    }

    private void showEditDialog(Address address) {
        DialogAddressEditBinding editBinding = DialogAddressEditBinding.inflate(
                LayoutInflater.from(this), null, false);

        // 如果是编辑模式，预填数据
        if (address != null) {
            editBinding.etName.setText(address.getName());
            editBinding.etPhone.setText(address.getPhone());
            editBinding.etDetail.setText(address.getDetail());
        }

        new MaterialAlertDialogBuilder(this)
                .setView(editBinding.getRoot())
                .setPositiveButton("保存", (dialog, which) -> {
                    String name = editBinding.etName.getText().toString().trim();
                    String phone = editBinding.etPhone.getText().toString().trim();
                    String detail = editBinding.etDetail.getText().toString().trim();

                    if (name.isEmpty() || phone.isEmpty() || detail.isEmpty()) {
                        Toast.makeText(AddressManageActivity.this, "请填写完整信息", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    executor.execute(() -> {
                        if (address != null) {
                            address.setName(name);
                            address.setPhone(phone);
                            address.setDetail(detail);
                            userDao.updateAddressEntity(address);
                        } else {
                            userDao.insertAddress(new Address(currentUserId, name, phone, detail));
                        }
                        runOnUiThread(() -> {
                            loadAddresses();
                            Toast.makeText(AddressManageActivity.this, "保存成功", Toast.LENGTH_SHORT).show();
                        });
                    });
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private void deleteAddress(Address address) {
        new MaterialAlertDialogBuilder(this)
                .setTitle("删除地址")
                .setMessage("确定要删除「" + address.getName() + "」这个地址吗？")
                .setPositiveButton("删除", (dialog, which) -> {
                    executor.execute(() -> {
                        userDao.deleteAddress(address);
                        runOnUiThread(() -> {
                            loadAddresses();
                            Toast.makeText(AddressManageActivity.this, "已删除", Toast.LENGTH_SHORT).show();
                        });
                    });
                })
                .setNegativeButton("取消", null)
                .show();
    }

    class AddressAdapter extends RecyclerView.Adapter<AddressAdapter.ViewHolder> {

        private List<Address> addresses = new ArrayList<>();

        void submitList(List<Address> list) {
            addresses = list != null ? list : new ArrayList<>();
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ItemAddressBinding binding = ItemAddressBinding.inflate(
                    LayoutInflater.from(parent.getContext()), parent, false);
            return new ViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            holder.bind(addresses.get(position));
        }

        @Override
        public int getItemCount() {
            return addresses.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            private final ItemAddressBinding binding;

            ViewHolder(ItemAddressBinding binding) {
                super(binding.getRoot());
                this.binding = binding;
            }

            void bind(Address address) {
                binding.tvName.setText(address.getName());
                binding.tvPhone.setText(address.getPhone());
                binding.tvDetail.setText(address.getDetail());
                binding.btnEdit.setOnClickListener(v -> showEditDialog(address));
                binding.btnDelete.setOnClickListener(v -> deleteAddress(address));
            }
        }
    }
}
