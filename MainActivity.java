package com.example.assignment2_23l_0502;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.fragment.app.Fragment;
import android.content.Intent;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
public class MainActivity extends AppCompatActivity {
    BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        loadFragment(new HomeFragment());

        bottomNav.setOnItemSelectedListener(item -> {

            if(item.getItemId() == R.id.nav_home){
                loadFragment(new HomeFragment());
            }
            else if(item.getItemId() == R.id.nav_search){
                loadFragment(new SearchFragment());
            }
            else if(item.getItemId() == R.id.nav_fav){
                loadFragment(new FavouritesFragment());
            }
            else if(item.getItemId() == R.id.nav_cart){
                loadFragment(new CartFragment());
            }
            else if(item.getItemId() == R.id.nav_profile){
                loadFragment(new AccountFragment());
            }

            return true;
        });
    }
    void init()
    {

        bottomNav = findViewById(R.id.bottom_nav);
    }
    void loadFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

}