package com.example.assignment2_23l_0502;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.content.Context;
import android.content.SharedPreferences;



import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;





import java.util.ArrayList;
import java.util.Map;

public class FavouritesFragment extends Fragment {
    RecyclerView recyclerView;
    ArrayList<Product> favList;
    FavouritesAdapter adapter;

    SharedPreferences sp;

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favourites, container, false);

        recyclerView = view.findViewById(R.id.recycler_fav);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        sp = getContext().getSharedPreferences("user.preferences", Context.MODE_PRIVATE);

        loadFavourites();

        adapter = new FavouritesAdapter(getContext(), favList);
        recyclerView.setAdapter(adapter);

        return view;
    }
    void loadFavourites(){

        favList = new ArrayList<>();

        Map<String, ?> all = sp.getAll();

        for(Map.Entry<String, ?> entry : all.entrySet()){

            if(entry.getKey().startsWith("fav_")){

                String name = entry.getKey().replace("fav_", "");
                String[] data = entry.getValue().toString().split("\\|");

                String price = data[0];
                String desc = data[1];

                int image;

                if(name.equalsIgnoreCase("Shoes")){
                    image = R.drawable.shoes;
                }
                else if(name.equalsIgnoreCase("Watch")){
                    image = R.drawable.watch;
                }
                else if(name.equalsIgnoreCase("Bag")){
                    image = R.drawable.bag;
                }
                else{
                    image = R.drawable.headphone;
                }

                favList.add(new Product(name, price, "", desc, image));
            }
        }
    }
}