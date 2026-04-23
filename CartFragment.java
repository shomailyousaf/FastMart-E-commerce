package com.example.assignment2_23l_0502;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.telephony.SmsManager;
import android.widget.Toast;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import android.Manifest;
public class CartFragment extends Fragment {

    RecyclerView recyclerView;
    CartAdapter adapter;
    TextView total;
    Button checkout;
    private static final int SMS_PERMISSION_CODE = 1;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_cart, container, false);

        recyclerView = view.findViewById(R.id.recycler_cart);
        total = view.findViewById(R.id.total_price);
        checkout = view.findViewById(R.id.btn_checkout);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new CartAdapter(getContext(), CartManager.cartList, total);
        recyclerView.setAdapter(adapter);

        updateTotal();
        checkout.setOnClickListener(v -> {

            if (CartManager.cartList.isEmpty()) {
                Toast.makeText(getContext(), "Cart is empty", Toast.LENGTH_SHORT).show();
                return;
            }

            if (ContextCompat.checkSelfPermission(getContext(), Manifest.permission.SEND_SMS)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(getActivity(),
                        new String[]{Manifest.permission.SEND_SMS},
                        SMS_PERMISSION_CODE);

            } else {
                sendSMS();
            }
        });
        return view;
    }

    void updateTotal() {
        int sum = 0;

        for (Product p : CartManager.cartList) {
            sum += Integer.parseInt(p.price.replaceAll("[^0-9]", "")) * p.quantity;
        }

        total.setText("Rs " + sum);
    }
    @Override
    public void onResume() {
        super.onResume();

        if (adapter != null) {
            adapter.notifyDataSetChanged(); // refresh list
            updateTotal();
        }
    }
    private void sendSMS() {

        String phoneNumber = "03001234567";

        StringBuilder message = new StringBuilder();
        int totalPrice = 0;

        message.append("Order Details:\n");

        for (Product p : CartManager.cartList) {
            int price = Integer.parseInt(p.price.replaceAll("[^0-9]", ""));
            int itemTotal = price * p.quantity;

            message.append(p.name)
                    .append(" x")
                    .append(p.quantity)
                    .append(" = Rs ")
                    .append(itemTotal)
                    .append("\n");

            totalPrice += itemTotal;
        }

        message.append("\nTotal: Rs ").append(totalPrice);

        try {
            SmsManager smsManager = SmsManager.getDefault();
            smsManager.sendTextMessage(phoneNumber, null, message.toString(), null, null);

            Toast.makeText(getContext(), "Order SMS Sent", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(getContext(), "SMS Failed", Toast.LENGTH_SHORT).show();
        }
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == SMS_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                sendSMS();
            } else {
                Toast.makeText(getContext(), "Permission Denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}