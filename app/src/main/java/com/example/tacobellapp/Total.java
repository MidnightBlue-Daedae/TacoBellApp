package com.example.tacobellapp;

import static androidx.constraintlayout.widget.ConstraintSet.VISIBLE;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Total extends AppCompatActivity {

    TextView foodA1, foodA2, foodA3, foodA4, foodA5;
    TextView drinkA1, drinkA2, drinkA3, drinkA4, drinkA5;
    Button backToMenu, clearCart, totalCost;
    TextView totalCostNum, totalWords;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_total);

        //food items
        foodA1 = findViewById(R.id.foodAmount1);
        foodA2 = findViewById(R.id.foodAmount2);
        foodA3 = findViewById(R.id.foodAmount3);
        foodA4 = findViewById(R.id.foodAmount4);
        foodA5 = findViewById(R.id.foodAmount5);

        //drink items
        drinkA1 = findViewById(R.id.drinkAmount1);
        drinkA2 = findViewById(R.id.drinkAmount2);
        drinkA3 = findViewById(R.id.drinkAmount3);
        drinkA4 = findViewById(R.id.drinkAmount4);
        drinkA5 = findViewById(R.id.drinkAmount5);

        //Buttons
        backToMenu = findViewById(R.id.backToMenu);
        clearCart = findViewById(R.id.clearCart);
        totalCost = findViewById(R.id.totalCost);

        //TOTAL COST
        totalCostNum = findViewById(R.id.totalCostNum);
        totalWords = findViewById(R.id.totalWords);

        Intent incomingIntent = getIntent();
        foodA1.setText(String.valueOf(incomingIntent.getIntExtra("FoodQTY1", 0)));
        foodA2.setText(String.valueOf(incomingIntent.getIntExtra("FoodQTY2", 0)));
        foodA3.setText(String.valueOf(incomingIntent.getIntExtra("FoodQTY3", 0)));
        foodA4.setText(String.valueOf(incomingIntent.getIntExtra("FoodQTY4", 0)));
        foodA5.setText(String.valueOf(incomingIntent.getIntExtra("FoodQTY5", 0)));

        drinkA1.setText(String.valueOf(incomingIntent.getIntExtra("DrinkQTY1", 0)));
        drinkA2.setText(String.valueOf(incomingIntent.getIntExtra("DrinkQTY2", 0)));
        drinkA3.setText(String.valueOf(incomingIntent.getIntExtra("DrinkQTY3", 0)));
        drinkA4.setText(String.valueOf(incomingIntent.getIntExtra("DrinkQTY4", 0)));
        drinkA5.setText(String.valueOf(incomingIntent.getIntExtra("DrinkQTY5", 0)));

        double total = incomingIntent.getDoubleExtra("TotalCost", 0.0);
        totalCostNum.setText(String.format("$%.2f", total));

        backToMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        clearCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                foodA1.setText("0");
                foodA2.setText("0");
                foodA3.setText("0");
                foodA4.setText("0");
                foodA5.setText("0");

                drinkA1.setText("0");
                drinkA2.setText("0");
                drinkA3.setText("0");
                drinkA4.setText("0");
                drinkA5.setText("0");

                totalCostNum.setText("$0.00");

                Intent returnIntent = new Intent();
                returnIntent.putExtra("CART_CLEARED", true);
                setResult(RESULT_OK, returnIntent);

                finish();
            }
        });


        totalCost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                totalWords.setVisibility(View.VISIBLE);
                totalCostNum.setVisibility(View.VISIBLE);
            }
        });
    }
}
