package com.example.hostel;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import android.os.Bundle;
import android.view.Menu;

import com.example.hostel.LogsFragment;
import com.example.hostel.StudentsFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        Menu menu = bottomNav.getMenu();

        // Add items programmatically
        menu.add(Menu.NONE, 1, Menu.NONE, "Home").setIcon(android.R.drawable.ic_menu_view);
        menu.add(Menu.NONE, 2, Menu.NONE, "Search").setIcon(android.R.drawable.ic_menu_search);

        // Load default fragment
        loadFragment(new StudentsFragment());

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == 1) {
                loadFragment(new StudentsFragment());
                return true;
            } else if (id == 2) {
                loadFragment(new LogsFragment());
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment)
                .commit();
    }
}
