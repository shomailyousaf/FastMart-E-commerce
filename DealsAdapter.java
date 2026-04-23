package com.example.assignment2_23l_0502;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class DealsAdapter extends RecyclerView.Adapter<DealsAdapter.ViewHolder> {

    Context context;
    ArrayList<Product> list;

    public DealsAdapter(Context context, ArrayList<Product> list){
        this.context = context;
        this.list = list;
    }

    public class ViewHolder extends RecyclerView.ViewHolder{

        ImageView img, heart;
        TextView name, price, oldPrice, desc;

        public ViewHolder(View itemView){
            super(itemView);

            img = itemView.findViewById(R.id.img);
            heart = itemView.findViewById(R.id.heart);
            name = itemView.findViewById(R.id.name);
            price = itemView.findViewById(R.id.price);
            oldPrice = itemView.findViewById(R.id.old_price);
            desc = itemView.findViewById(R.id.desc);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view = LayoutInflater.from(context).inflate(R.layout.item_deal, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position){

        Product product = list.get(position);

        holder.name.setText(product.name);
        holder.price.setText(product.price);
        holder.oldPrice.setText(product.oldPrice);
        holder.desc.setText(product.desc);
        holder.img.setImageResource(product.image);

        holder.oldPrice.setPaintFlags(
                holder.oldPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG
        );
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
            } else {
                editor.putString("fav_" + product.name, product.price + "|" + product.desc);
                holder.heart.setImageResource(R.drawable.favourities_icon);
            }

            editor.apply();
        });
    }

    @Override
    public int getItemCount(){
        return list.size();
    }
}