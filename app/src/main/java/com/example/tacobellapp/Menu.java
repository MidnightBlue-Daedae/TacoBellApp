package com.example.tacobellapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Menu extends AppCompatActivity {

    private static final int CART_REQUEST_CODE = 1;

    TextView Item1A, Item2A, Item3A, sub;
    Button Item1B, Item2B, Item3B, extra1a, extra1b, extra2a, extra2b, extra3a, extra3b;

    Button goToCart;
    TextView numCartText;
    int numCart;
    int numI1, numI2, numI3;
    double cI1, cI2, cI3, subA;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        sub = findViewById(R.id.sub);
        subA = 0.0;
        sub.setText("$0.00");

        Item1A = findViewById(R.id.Item1A);
        Item2A = findViewById(R.id.Item2A);
        Item3A = findViewById(R.id.Item3A);

        Item1B = findViewById(R.id.Item1B);
        Item2B = findViewById(R.id.Item2B);
        Item3B = findViewById(R.id.Item3B);
        extra1a = findViewById(R.id.extra1a);
        extra1b = findViewById(R.id.extra1b);
        extra2a = findViewById(R.id.extra2a);
        extra2b = findViewById(R.id.extra2b);
        extra3a = findViewById(R.id.extra3a);
        extra3b = findViewById(R.id.extra3b);

        // Cart Button
        goToCart = findViewById(R.id.goToCart);

        // Amount in cart
        numCartText = findViewById(R.id.numCart);
        numCart = 0;

        Item1B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numI1++;
                cI1 = 5.99 * numI1;
                subA += 5.99;
                sub.setText(String.format("$%.2f", subA));
            }
        });

        Item2B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numI2++;
                cI2 = 3.19 * numI2;
                subA += 3.19;
                sub.setText(String.format("$%.2f", subA));
            }
        });

        Item3B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numI3++;
                cI3 = 6.49 * numI3;
                subA += 6.49;
                sub.setText(String.format("$%.2f", subA));
            }
        });

        extra1a.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                subA += 0.5;
                sub.setText(String.format("$%.2f", subA));
            }
        });

        extra1b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                subA += 1.5;
                sub.setText(String.format("$%.2f", subA));
            }
        });

        extra2a.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                subA += 0.5;
                sub.setText(String.format("$%.2f", subA));
            }
        });

        extra2b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                subA += 2.5;
                sub.setText(String.format("$%.2f", subA));
            }
        });

        extra3a.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                subA += 1.5;
                sub.setText(String.format("$%.2f", subA));
            }
        });

        extra3b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                subA += 1.5;
                sub.setText(String.format("$%.2f", subA));
            }
        });

        goToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Menu.this, Total.class);

                intent.putExtra("QTY1", numI1);
                intent.putExtra("QTY2", numI2);
                intent.putExtra("QTY3", numI3);
                int totalQTY = numI1 + numI2 + numI3;
                intent.putExtra("TotalQTY", totalQTY);

                // Pass subA so extras are included in the total cost
                intent.putExtra("TotalCost", subA);

                startActivityForResult(intent, CART_REQUEST_CODE);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CART_REQUEST_CODE && resultCode == RESULT_OK) {
            if (data != null && data.getBooleanExtra("CART_CLEARED", false)) {
                numCart = 0;
                numI1 = 0;
                numI2 = 0;
                numI3 = 0;

                cI1 = 0;
                cI2 = 0;
                cI3 = 0;

                subA = 0.0;

                numCartText.setText(String.valueOf(numCart));
                sub.setText("$0.00");
            }
        }
    }
}
