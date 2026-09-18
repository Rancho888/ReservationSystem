package com.example.reservationsystem.ui.shop;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.reservationsystem.data.model.Shop;
import com.example.reservationsystem.databinding.ItemShopBinding;
import com.example.reservationsystem.databinding.ItemShopHeaderBinding;

import java.util.ArrayList;
import java.util.List;

public class ShopAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int VIEW_TYPE_HEADER = 0;
    private static final int VIEW_TYPE_ITEM = 1;

    private List<Shop> shops = new ArrayList<>();
    private int bannerResId = 0;
    private final OnShopClickListener onItemClick;

    public interface OnShopClickListener {
        void onShopClick(Shop shop);
    }

    public ShopAdapter(OnShopClickListener listener) {
        this.onItemClick = listener;
    }

    public void submitList(List<Shop> list) {
        shops = list != null ? list : new ArrayList<>();
        notifyDataSetChanged();
    }

    public void setBannerImage(int resId) {
        bannerResId = resId;
        notifyItemChanged(0);
    }

    @Override
    public int getItemViewType(int position) {
        return position == 0 ? VIEW_TYPE_HEADER : VIEW_TYPE_ITEM;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_HEADER) {
            ItemShopHeaderBinding binding = ItemShopHeaderBinding.inflate(
                    LayoutInflater.from(parent.getContext()), parent, false);
            return new HeaderViewHolder(binding);
        } else {
            ItemShopBinding binding = ItemShopBinding.inflate(
                    LayoutInflater.from(parent.getContext()), parent, false);
            return new ShopViewHolder(binding);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof HeaderViewHolder) {
            ((HeaderViewHolder) holder).bind(bannerResId);
        } else if (holder instanceof ShopViewHolder) {
            ((ShopViewHolder) holder).bind(shops.get(position - 1));
        }
    }

    @Override
    public int getItemCount() {
        return shops.size() + 1; // +1 for header
    }

    class HeaderViewHolder extends RecyclerView.ViewHolder {
        private final ItemShopHeaderBinding binding;

        HeaderViewHolder(ItemShopHeaderBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(int resId) {
            if (resId != 0) {
                binding.ivBannerHeader.setImageResource(resId);
            }
        }
    }

    class ShopViewHolder extends RecyclerView.ViewHolder {
        private final ItemShopBinding binding;

        ShopViewHolder(ItemShopBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Shop shop) {
            binding.tvShopName.setText(shop.getName());
            binding.tvMonthlySales.setText("月售" + shop.getMonthlySales());
            binding.tvDeliveryInfo.setText("起送¥" + (int) shop.getMinOrderPrice()
                    + " | 配送费¥" + (int) shop.getDeliveryFee());
            binding.tvDeliveryTime.setText(shop.getDeliveryTime());
            binding.tvWelfareDesc.setText(shop.getWelfareDesc());

            Glide.with(binding.getRoot().getContext())
                    .load(shop.getImageResId())
                    .centerCrop()
                    .into(binding.ivShopImage);

            binding.getRoot().setOnClickListener(v -> onItemClick.onShopClick(shop));
        }
    }
}
