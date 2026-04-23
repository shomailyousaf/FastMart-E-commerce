package com.example.assignment2_23l_0502;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Handler;
import android.content.Intent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.content.SharedPreferences;
import android.os.Bundle;
public class Splash extends AppCompatActivity {

    ImageView truck;
    SharedPreferences sharedpref;
    SharedPreferences userPref;
    boolean onboardingShown,loggedIn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        new Handler().postDelayed(() -> {

            if(!onboardingShown)
            {
                startActivity(new Intent(Splash.this, OnBoardingScreen.class));
            }
            else if(loggedIn)
            {
                startActivity(new Intent(Splash.this, MainActivity.class));
            }
            else
            {
                startActivity(new Intent(Splash.this, LoginOrSignup.class));
            }

            finish();

        }, 2000);
    }
    private void init()
    {
        truck = findViewById(R.id.truck_image);

        Animation animation = AnimationUtils.loadAnimation(this, R.anim.truck_move);
        truck.startAnimation(animation);
        sharedpref = getSharedPreferences("fastmart.settings", MODE_PRIVATE);
        userPref = getSharedPreferences("user.preferences", MODE_PRIVATE);
        onboardingShown = sharedpref.getBoolean("onboarding.display", false);
        loggedIn = userPref.getBoolean("user.logged_in", false);
        //onboardingShown = false;
        //loggedIn = false;

    }
}