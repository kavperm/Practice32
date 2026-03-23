package com.example.practice32;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class SecondActivity extends AppCompatActivity {

    private ActionBar actionBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true); // показывает кнопку "назад"
            actionBar.setTitle("Чаи");
        }

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selectedFragment = null;
                int id = item.getItemId();

                if (id == R.id.bottom_teas) {
                    selectedFragment = new TeasFragment();
                    if (actionBar != null) actionBar.setTitle("Чаи");
                } else if (id == R.id.bottom_accessories) {
                    selectedFragment = new AccessoriesFragment();
                    if (actionBar != null) actionBar.setTitle("Аксессуары");
                } else if (id == R.id.bottom_offers) {
                    selectedFragment = new OffersFragment();
                    if (actionBar != null) actionBar.setTitle("Акции");
                }

                if (selectedFragment != null) {
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.second_content_frame, selectedFragment)
                            .commit();
                }
                return true;
            }
        });

        // Показываем фрагмент по умолчанию
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.second_content_frame, new TeasFragment())
                    .commit();
            bottomNav.setSelectedItemId(R.id.bottom_teas);
        }
    }

    // Обработка нажатия на стрелку "назад"
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}