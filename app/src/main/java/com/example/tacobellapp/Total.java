package com.example.tacobellapp;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Total extends AppCompatActivity {

    TextView A1, A2, A3;
    EditText orderName;
    Button backToMenu, clearCart, totalCost, submitOrder;
    TextView totalCostNum, totalWords;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_total);

        A1 = findViewById(R.id.Amount1);
        A2 = findViewById(R.id.Amount2);
        A3 = findViewById(R.id.Amount3);
        orderName = findViewById(R.id.orderName);

        // Buttons
        backToMenu = findViewById(R.id.backToMenu);
        clearCart = findViewById(R.id.clearCart);
        totalCost = findViewById(R.id.totalCost);
        submitOrder = findViewById(R.id.submitOrder);

        // TOTAL COST
        totalCostNum = findViewById(R.id.totalCostNum);
        totalWords = findViewById(R.id.totalWords);

        Intent incomingIntent = getIntent();
        int q1 = incomingIntent.getIntExtra("QTY1", 0);
        int q2 = incomingIntent.getIntExtra("QTY2", 0);
        int q3 = incomingIntent.getIntExtra("QTY3", 0);
        int totalA = incomingIntent.getIntExtra("TotalQTY", 0);

        A1.setText(String.valueOf(q1));
        A2.setText(String.valueOf(q2));
        A3.setText(String.valueOf(q3));

        double total = incomingIntent.getDoubleExtra("TotalCost", 0.0);
        total *= 1.06;
        String formattedTotal = String.format("$%.2f", total);
        totalCostNum.setText(formattedTotal);

        backToMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        clearCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                A1.setText("0");
                A2.setText("0");
                A3.setText("0");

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

        submitOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String customerName = orderName.getText().toString().trim();

                if (customerName.isEmpty()) {
                    orderName.setError("Please enter a name for the order");
                    return;
                }

                String[] email = new String[]{"daeyonarichardson@gmail.com"};
                String subject = "Order Completed for " + customerName;
                String body = "Order for: " + customerName + "\n\n"
                        + "Your order is now complete. You had a total of " + totalA + " Items. "
                        + "That includes " + q1 + " Cheesy Gordita Crunches, "
                        + q2 + " Mountain Dew Baja Blasts, and "
                        + q3 + " Crunchwrap Supremes. "
                        + "This came to a total amount of " + formattedTotal + ".";

                Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
                emailIntent.setData(Uri.parse("mailto:"));
                emailIntent.putExtra(Intent.EXTRA_EMAIL, email);
                emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
                emailIntent.putExtra(Intent.EXTRA_TEXT, body);

                try {
                    startActivity(emailIntent);
                } catch (ActivityNotFoundException e) {
                    Toast.makeText(Total.this, "No email app found", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}

