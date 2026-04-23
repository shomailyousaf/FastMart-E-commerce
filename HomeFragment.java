package com.example.assignment2_23l_0502;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
public class HomeFragment extends Fragment {

    RecyclerView dealsRecycler;
    RecyclerView recycler;

    ArrayList<Product> dealsList;
    ArrayList<Product> productList;
    DealsAdapter dealsAdapter;
    ProductAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        init(view);
        loadDeals();
        loadProducts();
        dealsRecycler.setLayoutManager(
                new LinearLayoutManager(getContext(), RecyclerView.HORIZONTAL, false)
        );

        dealsAdapter = new DealsAdapter(getContext(), dealsList);
        dealsRecycler.setAdapter(dealsAdapter);
        dealsAdapter.notifyDataSetChanged();
        recycler.setLayoutManager(new GridLayoutManager(getContext(), 2));
        adapter = new ProductAdapter(getContext(), productList);
        recycler.setAdapter(adapter);
        return view;
    }
    void init(View view){
        dealsRecycler = view.findViewById(R.id.recycler_deals);

        recycler = view.findViewById(R.id.recycler_products);
        recycler.setLayoutManager(new GridLayoutManager(getContext(), 2));

    }
    void loadDeals(){
        dealsList = new ArrayList<>();

        dealsList.add(new Product("Shoes", "2000", "3000", "Nice shoes", R.drawable.shoes));
        dealsList.add(new Product("Watch", "1500", "2500", "Stylish watch",R.drawable.watch));
        dealsList.add(new Product("Bag", "1800", "2800", "Leather bag",R.drawable.bag));
    }

    void loadProducts() {
        productList = new ArrayList<>();

        for (int i = 1; i <= 25; i++) {
            productList.add(new Product("Product " + i, "1000", "1500", "Model " + i,R.drawable.headphone));
        }
    }

}