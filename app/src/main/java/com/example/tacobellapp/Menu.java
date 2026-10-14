package com.example.tacobellapp;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Menu extends AppCompatActivity {

    private static final int CART_REQUEST_CODE = 1;

    TextView foodItem1A, foodItem2A, foodItem3A, foodItem4A, foodItem5A;
    TextView drinkItem1A, drinkItem2A, drinkItem3A, drinkItem4A, drinkItem5A;
    Button foodItem1B, foodItem2B, foodItem3B, foodItem4B, foodItem5B;
    Button drinkItem1B, drinkItem2B, drinkItem3B, drinkItem4B, drinkItem5B;
    EditText drink;
    Button goToCart, submit;
    TextView numCartText;
    int numCart;
    int numF1, numF2, numF3, numF4, numF5, numD1, numD2, numD3, numD4, numD5;
    double cF1, cF2, cF3, cF4, cF5, cD1, cD2, cD3, cD4, cD5, totalC;

    @SuppressLint("MissingInflatedId")
    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        // All food items
        foodItem1A = findViewById(R.id.foodItem1A);
        foodItem2A = findViewById(R.id.foodItem2A);
        foodItem3A = findViewById(R.id.foodItem3A);
        foodItem4A = findViewById(R.id.foodItem4A);
        foodItem5A = findViewById(R.id.foodItem5A);

        //Buttons for food items
        foodItem1B = findViewById(R.id.foodItem1B);
        foodItem2B = findViewById(R.id.foodItem2B);
        foodItem3B = findViewById(R.id.foodItem3B);
        foodItem4B = findViewById(R.id.foodItem4B);
        foodItem5B = findViewById(R.id.foodItem5B);

        // All drink items
        drinkItem1A = findViewById(R.id.drinkItem1A);
        drinkItem2A = findViewById(R.id.drinkItem2A);
        drinkItem3A = findViewById(R.id.drinkItem3A);
        drinkItem4A = findViewById(R.id.drinkItem4A);
        drinkItem5A = findViewById(R.id.drinkItem5A);

        //Buttons for drink items
        drinkItem1B = findViewById(R.id.drinkItem1B);
        drinkItem2B = findViewById(R.id.drinkItem2B);
        drinkItem3B = findViewById(R.id.drinkItem3B);
        drinkItem4B = findViewById(R.id.drinkItem4B);
        drinkItem5B = findViewById(R.id.drinkItem5B);

        //Question
        drink = findViewById(R.id.drink);
        submit = findViewById(R.id.submit);

        //Cart Button
        goToCart = findViewById(R.id.goToCart);

        //amount in cart
        numCartText = findViewById(R.id.numCart);
        numCart = 0;

        foodItem1B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numF1++;
                cF1 = 5.99 * numF1;


            }
        });
        foodItem2B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numF2++;
                cF2 = 6.49 * numF2;

            }
        });
        foodItem3B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numF3++;
                cF3 = 6.49 * numF3;

            }
        });
        foodItem4B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numF4++;
                cF4 = 4.99 * numF4;

            }
        });
        foodItem5B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numF5++;
                cF5 = 5.39 * numF5;

            }
        });

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               String userInput = drink.getText().toString();
                if(userInput.equals("Yes") || userInput.equals("yes")){
                    //food item
                    foodItem1A.setVisibility(GONE);
                    foodItem2A.setVisibility(GONE);
                    foodItem3A.setVisibility(GONE);
                    foodItem4A.setVisibility(GONE);
                    foodItem5A.setVisibility(GONE);
                    //food buttons
                    foodItem1B.setVisibility(GONE);
                    foodItem2B.setVisibility(GONE);
                    foodItem3B.setVisibility(GONE);
                    foodItem4B.setVisibility(GONE);
                    foodItem5B.setVisibility(GONE);
                    //drinkItems
                    drinkItem1A.setVisibility(VISIBLE);
                    drinkItem2A.setVisibility(VISIBLE);
                    drinkItem3A.setVisibility(VISIBLE);
                    drinkItem4A.setVisibility(VISIBLE);
                    drinkItem5A.setVisibility(VISIBLE);
                    // drink buttons
                    drinkItem1B.setVisibility(VISIBLE);
                    drinkItem2B.setVisibility(VISIBLE);
                    drinkItem3B.setVisibility(VISIBLE);
                    drinkItem4B.setVisibility(VISIBLE);
                    drinkItem5B.setVisibility(VISIBLE);
                }

            }
        });

        drinkItem1B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numD1++;
                cD1 = numD1 * 3.19;
            }
        });
        drinkItem2B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numD2++;
                cD2 = numD2 * 3.99;
            }
        });
        drinkItem3B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numD3++;
                cD3 = numD3 * 3.99;
            }
        });
        drinkItem4B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numD4++;
                cD4 = numD4 * 3.19;
            }
        });
        drinkItem5B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numCart++;
                numCartText.setText(String.valueOf(numCart));
                numD5++;
                cD5 = numD5 * 4.99;
            }
        });
        goToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Menu.this, Total.class);

                intent.putExtra("FoodQTY1", numF1);
                intent.putExtra("FoodQTY2", numF2);
                intent.putExtra("FoodQTY3", numF3);
                intent.putExtra("FoodQTY4", numF4);
                intent.putExtra("FoodQTY5", numF5);

                intent.putExtra("DrinkQTY1", numD1);
                intent.putExtra("DrinkQTY2", numD2);
                intent.putExtra("DrinkQTY3", numD3);
                intent.putExtra("DrinkQTY4", numD4);
                intent.putExtra("DrinkQTY5", numD5);

                totalC = cF1 + cF2 + cF3 + cF4 + cF5 + cD1 + cD2 + cD3 + cD4 + cD5;
                intent.putExtra("TotalCost", totalC);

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
                numF1 = 0; numF2 = 0; numF3 = 0; numF4 = 0; numF5 = 0;
                numD1 = 0; numD2 = 0; numD3 = 0; numD4 = 0; numD5 = 0;

                cF1 = 0; cF2 = 0; cF3 = 0; cF4 = 0; cF5 = 0;
                cD1 = 0; cD2 = 0; cD3 = 0; cD4 = 0; cD5 = 0;
                totalC = 0.0;

                numCartText.setText(String.valueOf(numCart));
            }
        }
    }
}
