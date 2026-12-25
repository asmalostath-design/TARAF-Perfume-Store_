package com.example.taraf;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class PerfumeAdapter extends
        RecyclerView.Adapter<PerfumeAdapter.PerfumeViewHolder> {

    private final List<Perfume> perfumeList = new ArrayList<>();

    private final boolean isGrid;

    private final OnPerfumeClickListener listener;

    // Click listener interface
    public interface OnPerfumeClickListener {

        void onPerfumeClick(Perfume perfume);
    }

    // Constructor
    public PerfumeAdapter(boolean isGrid,
                          OnPerfumeClickListener listener) {

        this.isGrid = isGrid;
        this.listener = listener;
    }

    // Update perfume list
    public void setPerfumes(List<Perfume> perfumes) {

        perfumeList.clear();

        if (perfumes != null) {
            perfumeList.addAll(perfumes);
        }

        notifyDataSetChanged();
    }

    // Create item layout
    @NonNull
    @Override
    public PerfumeViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        int layout;

        if (isGrid) {

            layout = R.layout.item_perfume_grid;

        } else {

            layout = R.layout.item_perfume_list;
        }

        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(layout, parent, false);

        return new PerfumeViewHolder(view);
    }

    // Bind perfume data
    @Override
    public void onBindViewHolder(
            @NonNull PerfumeViewHolder holder,
            int position) {

        Perfume perfume = perfumeList.get(position);

        // Display perfume name
        holder.tvPerfumeName.setText(
                perfume.getName()
        );

        // Display perfume price
        holder.tvPerfumePrice.setText(
                formatPrice(perfume.getPrice())
        );

        // Display category in List View
        if (holder.tvPerfumeCategory != null) {

            holder.tvPerfumeCategory.setText(
                    perfume.getCategory()
            );
        }

        // Display perfume image
        loadImage(
                holder.imgPerfume,
                perfume.getImage()
        );

        // Handle perfume click
        holder.itemView.setOnClickListener(v -> {

            listener.onPerfumeClick(perfume);

        });
    }

    // Format price
    public static String formatPrice(double price) {

        if (price == Math.floor(price)) {

            return String.format(
                    Locale.US, "$%.0f", price
            );

        } else {

            return String.format(
                    Locale.US, "$%.2f", price
            );
        }
    }

    // Load perfume image
    public static void loadImage(
            ImageView imageView,
            String image) {

        Object imageSource = R.drawable.ic_image;

        if (image != null && !image.isEmpty()) {

            switch (image) {

                case "perfume_rose":
                    imageSource = R.drawable.perfume_rose;
                    break;

                case "perfume_oud":
                    imageSource = R.drawable.perfume_oud;
                    break;

                case "perfume_musk":
                    imageSource = R.drawable.perfume_musk;
                    break;

                case "perfume_amber":
                    imageSource = R.drawable.perfume_amber;
                    break;

                default:
                    imageSource = image;
                    break;
            }
        }

        Glide.with(imageView)
                .load(imageSource)
                .placeholder(R.drawable.ic_image)
                .error(R.drawable.ic_image)
                .centerCrop()
                .into(imageView);
    }

    // Return number of perfumes
    @Override
    public int getItemCount() {

        return perfumeList.size();
    }

    // ViewHolder
    public static class PerfumeViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgPerfume;

        TextView tvPerfumeName;
        TextView tvPerfumePrice;
        TextView tvPerfumeCategory;

        public PerfumeViewHolder(
                @NonNull View itemView) {

            super(itemView);

            imgPerfume = itemView.findViewById(
                    R.id.imgPerfume
            );

            tvPerfumeName = itemView.findViewById(
                    R.id.tvPerfumeName
            );

            tvPerfumePrice = itemView.findViewById(
                    R.id.tvPerfumePrice
            );

            tvPerfumeCategory = itemView.findViewById(
                    R.id.tvPerfumeCategory
            );
        }
    }
}