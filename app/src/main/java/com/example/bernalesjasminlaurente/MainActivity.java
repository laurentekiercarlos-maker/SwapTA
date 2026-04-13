package com.example.bernalesjasminlaurente;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {

    private TextView toolbarTitle;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbarTitle = findViewById(R.id.toolbar_title);
        bottomNav = findViewById(R.id.bottom_navigation);
        ImageView ivBack = findViewById(R.id.iv_back);

        // Functionality for the back button in the toolbar
        ivBack.setOnClickListener(v -> {
            // Logic: If the user is not on the Home screen, navigate back to Home.
            // If already on Home, finish the activity (which returns to the Login screen).
            if (bottomNav.getSelectedItemId() != R.id.navigation_home) {
                bottomNav.setSelectedItemId(R.id.navigation_home);
            } else {
                finish();
            }
        });

        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selectedFragment = null;
                String title = "";
                int itemId = item.getItemId();

                if (itemId == R.id.navigation_home) {
                    selectedFragment = new HomeFragment();
                    title = getString(R.string.app_name);
                } else if (itemId == R.id.navigation_browse) {
                    selectedFragment = new BrowseFragment();
                    title = getString(R.string.title_browse);
                } else if (itemId == R.id.navigation_add) {
                    selectedFragment = new AddFragment();
                    title = getString(R.string.title_add);
                } else if (itemId == R.id.navigation_messages) {
                    selectedFragment = new MessagesFragment();
                    title = getString(R.string.title_messages);
                } else if (itemId == R.id.navigation_profile) {
                    selectedFragment = new ProfileFragment();
                    title = getString(R.string.title_profile);
                }

                if (selectedFragment != null) {
                    toolbarTitle.setText(title);
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.fragment_container, selectedFragment)
                            .commit();
                }
                return true;
            }
        });

        // Set default fragment
        if (savedInstanceState == null) {
            toolbarTitle.setText(R.string.app_name);
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HomeFragment())
                    .commit();
        }
    }
}