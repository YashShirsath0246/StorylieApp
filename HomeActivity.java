package com.yash.storylie;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    Button btnAll, btnMovies, btnAnime, btnSports, btnKids;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home); // your XML file name

        // Initialize buttons
        btnAll = findViewById(R.id.btnAll);
        btnMovies = findViewById(R.id.btnMovies);
        btnAnime = findViewById(R.id.btnAnime);
        btnSports = findViewById(R.id.btnSports);
        btnKids = findViewById(R.id.btnKids);

        // Click listeners
        btnAll.setOnClickListener(v ->
                showToast("All selected"));

        btnMovies.setOnClickListener(v ->
                showToast("Movies selected"));

        btnAnime.setOnClickListener(v ->
                showToast("Anime selected"));

        btnSports.setOnClickListener(v ->
                showToast("Sports selected"));

        btnKids.setOnClickListener(v ->
                showToast("Kids selected"));
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
