package com.example.continueorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome2);
        TextView txtWelcome = findViewById(R.id.txtWelcome);
        Button btnViewOrder = findViewById(R.id.btnViewOrder);
        CheckBox[] boxes = {
                findViewById(R.id.cbBurger),
                findViewById(R.id.cbSpaghetti),
                findViewById(R.id.cbFriedChicken),
                findViewById(R.id.cbSiomai),
                findViewById(R.id.cbHalohalo),
                findViewById(R.id.cbIcedTea),
                findViewById(R.id.cbCoffee),
                findViewById(R.id.cbWater)
        };
        String[] foods = {"Burger", "Spaghetti", "Fried Chicken", "Siomai",
                "Halo-halo", "Iced Tea", "Coffee", "Water"};
        double[] prices = {65, 75, 90, 50, 55, 35, 40, 20};
        String username = getIntent().getStringExtra("username");
        txtWelcome.setText("Welcome, " + username + "!");
        btnViewOrder.setOnClickListener(view -> {
            StringBuilder items = new StringBuilder();
            double total = 0;
            int count = 0;
            for (int i = 0; i < boxes.length; i++) {
                if (boxes[i].isChecked()) {
                    items.append(foods[i])
                            .append("  -  ₱")
                            .append(String.format("%.2f", prices[i]))
                            .append("\n");
                    total += prices[i];
                    count++;
                }
            }
            if (count == 0) {
                Toast.makeText(this, "Please select at least one food", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(WelcomeActivity.this, SummaryActivity.class);
            intent.putExtra("items", items.toString().trim());
            intent.putExtra("total", total);
            intent.putExtra("username", username);
            startActivity(intent);
        });
    }
}