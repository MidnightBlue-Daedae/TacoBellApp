package com.example.tacobellapp;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

public class MainActivity extends AppCompatActivity {

    Button menu;

    @Override
    @SuppressLint("MissingInflatedId")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        menu = findViewById(R.id.menu);
        Button langButton = findViewById(R.id.langButton);

        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent Menu = new Intent(MainActivity.this, Menu.class);
                startActivity(Menu);
            }
        });

        TextView address = findViewById(R.id.address);

        address.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Remove "Address: " so Maps gets a clean address
                String ad = address.getText().toString().replace("Address:", "").trim();
                String encodedAddress = Uri.encode(ad);
                Uri mapUri = Uri.parse("geo:0,0?q=" + encodedAddress);

                Intent mapIntent = new Intent(Intent.ACTION_VIEW, mapUri);

                try {
                    startActivity(mapIntent);
                } catch (ActivityNotFoundException e) {
                    // Fallback to browser if no map app is installed
                    Uri webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=" + encodedAddress);
                    startActivity(new Intent(Intent.ACTION_VIEW, webUri));
                }
            }
        });

        langButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LocaleListCompat currentLocales = AppCompatDelegate.getApplicationLocales();
                String currentLang = currentLocales.toLanguageTags();

                if (currentLang.contains("th")) {
                    // Switch back to English
                    AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags("en"));
                } else {
                    // Switch to Thai
                    AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags("th"));
                }
            }
        });
    }
}