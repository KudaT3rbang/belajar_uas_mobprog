package com.example.musicinfoactivity_latihan_4;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        loadFragment(new FragmentHome());

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_nav);
        bottomNavigationView.setOnItemSelectedListener(v -> {
            Fragment fragment = null;
            if(v.getItemId() == R.id.nav_home) {
                fragment = new FragmentHome();
            } else if(v.getItemId() == R.id.nav_music) {
                fragment = new FragmentMusic();
            } else if(v.getItemId() == R.id.nav_about) {
                fragment = new FragmentAbout();
            }
            return loadFragment(fragment);
        });
    }

    private boolean loadFragment(Fragment fragment) {
        if(fragment != null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.containers, fragment)
                    .commit();
            return true;
        }
        return false;
    }
}