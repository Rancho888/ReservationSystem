package com.example.reservationsystem.ui.shop;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.reservationsystem.data.model.CartItem;
import com.example.reservationsystem.databinding.ItemCartMiniBinding;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CartMiniAdapter extends RecyclerView.Adapter<CartMiniAdapter.CartMiniViewHolder> {

    private List<CartItem> items = new ArrayList<>();
    private final OnQuantityChangeListener onQuantityChange;

    public interface OnQuantityChangeListener {
        void onQuantityChanged(CartItem item, int newQuantity);
    }

    public CartMiniAdapter(OnQuantityChangeListener listener) {
        this.onQuantityChange = listener;
    }

    public void submitList(List<CartItem> list) {
        items = list != null ? list : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CartMiniViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCartMiniBinding binding = ItemCartMiniBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new CartMiniViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CartMiniViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class CartMiniViewHolder extends RecyclerView.ViewHolder {
        private final ItemCartMiniBinding binding;

        CartMiniViewHolder(ItemCartMiniBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(CartItem item) {
            binding.tvCartItemName.setText(item.getMenuItem().getName());
            binding.tvCartItemPrice.setText(String.format(Locale.getDefault(), "¥%.2f", item.getMenuItem().getPrice()));
            binding.tvQuantity.setText(String.valueOf(item.getQuantity()));

            binding.btnPlus.setOnClickListener(v -> onQuantityChange.onQuantityChanged(item, item.getQuantity() + 1));

            binding.btnMinus.setOnClickListener(v -> {
                if (item.getQuantity() > 1) {
                    onQuantityChange.onQuantityChanged(item, item.getQuantity() - 1);
                } else {
                    onQuantityChange.onQuantityChanged(item, 0); // 0表示删除
                }
            });
        }
    }
}
