package com.example.assignment2_23l_0502;
import android.content.Context;
import android.content.SharedPreferences;
import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class FavouritesAdapter extends RecyclerView.Adapter<FavouritesAdapter.ViewHolder> {

    Context context;
    ArrayList<Product> list;

    public FavouritesAdapter(Context context, ArrayList<Product> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_favourite, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Product product = list.get(position);

        holder.name.setText(product.name);
        holder.price.setText(product.price);
        holder.img.setImageResource(product.image);

        holder.more.setOnClickListener(v -> {

            new AlertDialog.Builder(context)
                    .setMessage("Do you want to delete this product from favourites?")
                    .setPositiveButton("Yes", (d, w) -> {

                        SharedPreferences sp = context.getSharedPreferences("user.preferences", Context.MODE_PRIVATE);
                        sp.edit().remove("fav_" + product.name).apply();

                        list.remove(position);
                        notifyDataSetChanged();

                    })
                    .setNegativeButton("No", null)
                    .show();
        });


        holder.cart.setOnClickListener(v -> {
            Product newProduct = new Product(
                    product.name,
                    product.price,
                    product.oldPrice,
                    product.desc,
                    product.image
            );

            newProduct.quantity = 1;

            CartManager.cartList.add(newProduct);
            Toast.makeText(context, "Added to cart", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView name, price;
        ImageView cart, more,img;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.name);
            price = itemView.findViewById(R.id.price);
            cart = itemView.findViewById(R.id.cart);
            more = itemView.findViewById(R.id.more);
            img = itemView.findViewById(R.id.img);
        }
    }
}
