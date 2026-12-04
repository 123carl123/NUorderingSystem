package com.example.ultra;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

    public class Act3OrderSum extends AppCompatActivity {

        TextView txtEspresso, txtCappuccino, txtLatte;
        TextView txtMocha, txtAmericano, txtTotal;

        Button btnConfirmOrder, btnBackMenu;

        int espressoQty, cappuccinoQty, latteQty;
        int mochaQty, americanoQty;

        int total = 0;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.act3ordersumm);

            // CONNECT XML IDS

            txtEspresso = findViewById(R.id.txtEspresso);
            txtCappuccino = findViewById(R.id.txtCappuccino);
            txtLatte = findViewById(R.id.txtLatte);
            txtMocha = findViewById(R.id.txtMocha);
            txtAmericano = findViewById(R.id.txtAmericano);
            txtTotal = findViewById(R.id.txtTotal);

            btnConfirmOrder = findViewById(R.id.btnConfirmOrder);
            btnBackMenu = findViewById(R.id.btnBackMenu);

            // GET ORDER QUANTITIES

            Intent intent = getIntent();

            espressoQty = intent.getIntExtra("espressoQty", 0);
            cappuccinoQty = intent.getIntExtra("cappuccinoQty", 0);
            latteQty = intent.getIntExtra("latteQty", 0);
            mochaQty = intent.getIntExtra("mochaQty", 0);
            americanoQty = intent.getIntExtra("americanoQty", 0);

            // DISPLAY ORDER SUMMARY

            displayOrder();

            // CONFIRM ORDER

            btnConfirmOrder.setOnClickListener(v -> {

                if (total == 0) {

                    Toast.makeText(this,
                            "Your cart is empty!",
                            Toast.LENGTH_SHORT).show();

                } else {

                    new android.app.AlertDialog.Builder(this)
                            .setTitle("Confirm Order")
                            .setMessage("Are you sure you want to place your order?\n\nTotal: ₱" + total)
                            .setPositiveButton("YES", (dialog, which) -> {

                                Toast.makeText(this,
                                        "Order placed successfully!",
                                        Toast.LENGTH_LONG).show();

                                finish();

                            })
                            .setNegativeButton("CANCEL", null)
                            .show();
                }
            });

            // BACK TO MENU

            btnBackMenu.setOnClickListener(v -> {
                finish();
            });

        }

        // DISPLAY ORDER FUNCTION

        private void displayOrder() {

            total = 0;

            if (espressoQty > 0) {
                txtEspresso.setText("Espresso x " + espressoQty +
                        " = ₱" + (espressoQty * 80));
                total += espressoQty * 80;
            } else {
                txtEspresso.setVisibility(TextView.GONE);
            }

            if (cappuccinoQty > 0) {
                txtCappuccino.setText("Cappuccino x " + cappuccinoQty +
                        " = ₱" + (cappuccinoQty * 100));
                total += cappuccinoQty * 100;
            } else {
                txtCappuccino.setVisibility(TextView.GONE);
            }

            if (latteQty > 0) {
                txtLatte.setText("Cafe Latte x " + latteQty +
                        " = ₱" + (latteQty * 110));
                total += latteQty * 110;
            } else {
                txtLatte.setVisibility(TextView.GONE);
            }

            if (mochaQty > 0) {
                txtMocha.setText("Cafe Mocha x " + mochaQty +
                        " = ₱" + (mochaQty * 120));
                total += mochaQty * 120;
            } else {
                txtMocha.setVisibility(TextView.GONE);
            }

            if (americanoQty > 0) {
                txtAmericano.setText("Americano x " + americanoQty +
                        " = ₱" + (americanoQty * 90));
                total += americanoQty * 90;
            } else {
                txtAmericano.setVisibility(TextView.GONE);
            }

            txtTotal.setText("Total: ₱" + total);
        }
    }

