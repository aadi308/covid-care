package com.example.om;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    DrawerLayout drawer;
    NavigationView navigationView;
    Toolbar toolbar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        toolbar = findViewById(R.id.toolbar);
        navigationView = findViewById(R.id.navigationView);
        drawer = findViewById(R.id.drawerLayout);
        setSupportActionBar(toolbar);

        navigationView.bringToFront();
        navigationView.setCheckedItem(R.id.statstics);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar, R.string.open, R.string.close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(this);

    }

    @Override
    public void onBackPressed() {
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }


        @Override
        public boolean onNavigationItemSelected (@NonNull MenuItem item){




            if (item.getItemId() == R.id.statstics) {
                Intent intent1 = new Intent(MainActivity.this, MainActivity.class);
                startActivity(intent1);
            }
            if (item.getItemId() == R.id.test) {
                Intent intent5 = new Intent(MainActivity.this, test.class);
                startActivity(intent5);
            }
            if (item.getItemId() == R.id.help) {
                Intent intent6 = new Intent(MainActivity.this, Help.class);
                startActivity(intent6);
            }


            if (item.getItemId() == R.id.info) {
                Intent intent3 = new Intent(MainActivity.this, information.class);
                startActivity(intent3);
            }
            if (item.getItemId() == R.id.red) {
                Intent intent4 = new Intent(MainActivity.this, red_zone.class);
                startActivity(intent4);
            }

            drawer.closeDrawer(GravityCompat.START);
            return true;
        }
    }


