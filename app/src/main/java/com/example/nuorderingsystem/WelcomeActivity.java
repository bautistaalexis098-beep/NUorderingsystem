
package com.example.nuorderingsystem;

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
        setContentView(R.layout.activity_welcome);

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        Button btnViewOrder = findViewById(R.id.btnViewOrder);

        CheckBox[] boxes = {
                findViewById(R.id.cbMatcha),
                findViewById(R.id.cbAmericano),
                findViewById(R.id.cbFrappuccino),
                findViewById(R.id.cbMacchiato),
                findViewById(R.id.cbFries),
                findViewById(R.id.cbFootlong),
                findViewById(R.id.cbPancake),
                findViewById(R.id.cbClubhouse),
                findViewById(R.id.cbCheeseStick),
                findViewById(R.id.cbTonkatsu)
        };

        String[] foods = {
                "Iced Matcha Latte",
                "Iced Americano",
                "Iced Frappuccino",
                "Iced Macchiato",
                "Fries",
                "Footlong",
                "Pancake",
                "Clubhouse",
                "Cheese Stick",
                "Tonkatsu with Rice"
        };

        double[] prices = {
                110, 80, 110, 80,
                45, 85, 60, 60, 40, 110
        };

        String username = getIntent().getStringExtra("username");

        if (username == null || username.trim().isEmpty()) {
            username = "Student";
        }

        final String currentUsername = username;
        txtWelcome.setText("Welcome, " + currentUsername + "!");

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
                Toast.makeText(
                        this,
                        "Please select at least one food or drink",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Intent intent = new Intent(
                    WelcomeActivity.this,
                    SummaryActivity.class
            );

            intent.putExtra("items", items.toString().trim());
            intent.putExtra("total", total);
            intent.putExtra("username", currentUsername);

            startActivity(intent);
        });
    }
}
