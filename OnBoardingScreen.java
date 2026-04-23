package com.example.assignment2_23l_0502;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.LinearLayout;
import android.content.Intent;
import android.view.View;
import android.os.Bundle;
public class OnBoardingScreen extends AppCompatActivity {


    LinearLayout getStartedLayout;
    SharedPreferences sharedpref;
    SharedPreferences.Editor editor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_on_boarding_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();

        getStartedLayout.setOnClickListener(v ->  {




            editor.putBoolean("onboarding.display", true);
            editor.apply();
            Intent intent = new Intent(OnBoardingScreen.this, LoginOrSignup.class);
            startActivity(intent);
            finish();


        });
    }
    void init()
    {
        getStartedLayout = findViewById(R.id.layout_get_started);
        sharedpref = getSharedPreferences("fastmart.settings", MODE_PRIVATE);
        editor = sharedpref.edit();

    }
}
