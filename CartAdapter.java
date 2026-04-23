package com.example.assignment2_23l_0502;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.TextView;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import com.example.assignment2_23l_0502.Product;
public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    Context context;
    ArrayList<Product> list;
    TextView total;

    public CartAdapter(Context context, ArrayList<Product> list, TextView total) {
        this.context = context;
        this.list = list;
        this.total = total;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Product product = list.get(position);

        holder.name.setText(product.name);
        holder.price.setText(product.price);
        holder.qty.setText(String.valueOf(product.quantity));
        holder.img.setImageResource(product.image);

        holder.plus.setOnClickListener(v -> {
            product.quantity++;
            holder.qty.setText(String.valueOf(product.quantity));
            updateTotal();
        });

        holder.minus.setOnClickListener(v -> {
            if(product.quantity > 1){
                product.quantity--;
                holder.qty.setText(String.valueOf(product.quantity));
                updateTotal();
            }
        });

        holder.more.setOnClickListener(v -> {
            list.remove(position);
            notifyDataSetChanged();
            updateTotal();
        });
    }

    void updateTotal(){
        int sum = 0;

        for(Product p : list){
            sum += Integer.parseInt(p.price.replaceAll("[^0-9]", "")) * p.quantity;
        }

        total.setText("Rs " + sum);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView name, price, qty;
        ImageView img, plus, minus, more;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.name);
            price = itemView.findViewById(R.id.price);
            qty = itemView.findViewById(R.id.qty);
            img = itemView.findViewById(R.id.img);
            plus = itemView.findViewById(R.id.plus);
            minus = itemView.findViewById(R.id.minus);
            more = itemView.findViewById(R.id.more);
        }
    }
}
