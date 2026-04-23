package com.example.assignment2_23l_0502;

import android.app.AlertDialog;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.assignment2_23l_0502.CartManager;
import com.example.assignment2_23l_0502.Product;
public class ProductDetailActivity extends AppCompatActivity {
    ImageView ivProduct;
    TextView tvName, tvModel, tvPrice, tvDescription;
    Button btnBuyNow;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_detail);
        ivProduct = findViewById(R.id.ivProduct);
        tvName = findViewById(R.id.tvName);
        tvModel = findViewById(R.id.tvModel);
        tvPrice = findViewById(R.id.tvPrice);
        tvDescription = findViewById(R.id.tvDescription);
        btnBuyNow = findViewById(R.id.btnBuyNow);

        String name = getIntent().getStringExtra("product.name");
        String price = getIntent().getStringExtra("product.price");
        String description = getIntent().getStringExtra("product.desc");
        int image = getIntent().getIntExtra("product.image", 0);



        tvName.setText(name);

        tvPrice.setText(price);
        tvDescription.setText(description);
        ivProduct.setImageResource(image);

        btnBuyNow.setOnClickListener(v -> showBuyDialog(name));
    }

    private void showBuyDialog(String productName)
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle("Confirm Purchase");
        builder.setMessage("Do you want to buy this product?");

        builder.setPositiveButton("Yes", (dialog, which) -> {


            Product p = new Product(
                    tvName.getText().toString(),
                    tvPrice.getText().toString(),
                    "",
                    tvDescription.getText().toString(),
                    getIntent().getIntExtra("product.image", 0)
            );

            p.quantity = 1;

            CartManager.cartList.add(p);



        });

        builder.setNegativeButton("Cancel", null);

        builder.show();
    }
}