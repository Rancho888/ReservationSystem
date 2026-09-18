package com.example.reservationsystem.ui.shop;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.reservationsystem.data.model.MenuItem;
import com.example.reservationsystem.databinding.ItemMenuBinding;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.MenuViewHolder> {

    private List<MenuItem> items = new ArrayList<>();
    private final OnMenuItemClickListener onAddToCart;
    private final OnMenuItemClickListener onItemClick;

    public interface OnMenuItemClickListener {
        void onMenuItemClick(MenuItem item);
    }

    public MenuAdapter(OnMenuItemClickListener onAddToCart, OnMenuItemClickListener onItemClick) {
        this.onAddToCart = onAddToCart;
        this.onItemClick = onItemClick;
    }

    public void submitList(List<MenuItem> list) {
        items = list != null ? list : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemMenuBinding binding = ItemMenuBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new MenuViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class MenuViewHolder extends RecyclerView.ViewHolder {
        private final ItemMenuBinding binding;

        MenuViewHolder(ItemMenuBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(MenuItem item) {
            binding.tvMenuName.setText(item.getName());
            binding.tvIngredients.setText(item.getIngredients());
            binding.tvMenuSales.setText("月售" + item.getMonthlySales());
            binding.tvMenuPrice.setText(String.format(Locale.getDefault(), "¥%.2f", item.getPrice()));

            Glide.with(binding.getRoot().getContext())
                    .load(item.getImageResId())
                    .centerCrop()
                    .into(binding.ivMenuImage);

            binding.btnAddToCart.setOnClickListener(v -> onAddToCart.onMenuItemClick(item));
            binding.getRoot().setOnClickListener(v -> onItemClick.onMenuItemClick(item));
        }
    }
}
