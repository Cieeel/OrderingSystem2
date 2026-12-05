package com.example.continueorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        TextView txtFood = findViewById(R.id.txtFood);
        TextView txtPrice = findViewById(R.id.txtPrice);
        TextView txtCustomer = findViewById(R.id.txtCustomer);
        Button btnShare = findViewById(R.id.btnShare);

        String items = getIntent().getStringExtra("items");
        double total = getIntent().getDoubleExtra("total", 0);
        String username = getIntent().getStringExtra("username");

        String totalText = String.format("₱%.2f", total);

        txtFood.setText(items);
        txtPrice.setText("Total: " + totalText);
        txtCustomer.setText("Customer: " + username);

        btnShare.setOnClickListener(view -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT,
                    "NU Ordering System\nOrder:\n" + items
                            + "\nTotal: " + totalText
                            + "\nCustomer: " + username);
            startActivity(Intent.createChooser(share, "Share order via"));
        });
    }
}