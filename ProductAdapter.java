package com.example.assignment2_23l_0502;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import androidx.recyclerview.widget.GridLayoutManager;
public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    Context context;
    ArrayList<Product> list;
    ImageView heart;

    public ProductAdapter(Context context, ArrayList<Product> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override

    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Product product = list.get(position);

        holder.name.setText(product.name);
        holder.price.setText(product.price);
        holder.productHidden.setText(product.name);
        holder.img.setImageResource(product.image);

        holder.itemView.setOnClickListener(v -> {

            android.content.Intent intent = new android.content.Intent(context, ProductDetailActivity.class);

            intent.putExtra("product.name", product.name);
            intent.putExtra("product.price", product.price);
            intent.putExtra("product.desc", product.desc);
            intent.putExtra("product.image", product.image);

            context.startActivity(intent);
        });

        SharedPreferences sp = context.getSharedPreferences("user.preferences", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();


        boolean isFav = sp.contains("fav_" + product.name);
        holder.heart.setImageResource(
                isFav ? R.drawable.favourities_icon : R.drawable.heart_icon
        );


        holder.heart.setOnClickListener(v -> {

            if (sp.contains("fav_" + product.name)) {
                editor.remove("fav_" + product.name);
                holder.heart.setImageResource(R.drawable.heart_icon);

                Toast.makeText(context, "Removed from favourites", Toast.LENGTH_SHORT).show();

            } else {
                editor.putString("fav_" + product.name, product.price + "|" + product.desc);
                holder.heart.setImageResource(R.drawable.favourities_icon);

                Toast.makeText(context, context.getString(R.string.add_to_favourites), Toast.LENGTH_SHORT).show();
            }

            editor.apply();
        });
    }
    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView name, price, productHidden;
        ImageView heart,img;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.name);
            price = itemView.findViewById(R.id.price);
            heart = itemView.findViewById(R.id.heart);
            productHidden = itemView.findViewById(R.id.product);
            img = itemView.findViewById(R.id.img);
        }
    }
}
