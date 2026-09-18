package com.example.reservationsystem.ui.order;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.reservationsystem.data.model.CartItem;
import com.example.reservationsystem.databinding.ItemOrderBinding;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class OrderItemAdapter extends RecyclerView.Adapter<OrderItemAdapter.OrderItemViewHolder> {

    private List<CartItem> items = new ArrayList<>();

    public void submitList(List<CartItem> list) {
        items = list != null ? list : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public OrderItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemOrderBinding binding = ItemOrderBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new OrderItemViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderItemViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class OrderItemViewHolder extends RecyclerView.ViewHolder {
        private final ItemOrderBinding binding;

        OrderItemViewHolder(ItemOrderBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(CartItem item) {
            binding.tvOrderItemName.setText(item.getMenuItem().getName());
            binding.tvOrderItemQuantity.setText("x" + item.getQuantity());
            binding.tvOrderItemPrice.setText(String.format(Locale.getDefault(), "¥%.2f", item.getMenuItem().getPrice()));

            Glide.with(binding.getRoot().getContext())
                    .load(item.getMenuItem().getImageResId())
                    .centerCrop()
                    .into(binding.ivOrderItemImage);
        }
    }
}
