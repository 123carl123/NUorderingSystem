package com.example.ultra;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

    public class Act3OrderSum extends AppCompatActivity {

        TextView txtJacket, txtTumbler, txtToteBag, txtShirt, txtTotal;

        Button btnConfirmOrder, btnBackMenu;

        int JacketQty, TumblerQty, ToteBagQty, ShirtQty;

        int total = 0;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.act3ordersumm);

            // CONNECT XML IDS

            txtJacket = findViewById(R.id.txtJacket);
            txtTumbler = findViewById(R.id.txtTumbler);
            txtToteBag = findViewById(R.id.txtToteBag);
            txtShirt = findViewById(R.id.txtShirt);
            txtTotal = findViewById(R.id.txtTotal);

            btnConfirmOrder = findViewById(R.id.btnConfirmOrder);
            btnBackMenu = findViewById(R.id.btnBackMenu);

            // GET ORDER QUANTITIES

            Intent intent = getIntent();

            JacketQty = intent.getIntExtra("JacketQty", 0);
            TumblerQty = intent.getIntExtra("TumblerQty", 0);
            ToteBagQty = intent.getIntExtra("ToteBagQty", 0);
            ShirtQty = intent.getIntExtra("ShirtQty", 0);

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

            if (JacketQty > 0) {
                txtJacket.setText("NU Jacket x " + JacketQty +
                        " = ₱" + (JacketQty * 750));
                total += JacketQty * 750;
            } else {
                txtJacket.setVisibility(TextView.GONE);
            }

            if (TumblerQty > 0) {
                txtTumbler.setText("NU Tumbler x " + TumblerQty +
                        " = ₱" + (TumblerQty * 500));
                total += TumblerQty * 500;
            } else {
                txtTumbler.setVisibility(TextView.GONE);
            }

            if (ToteBagQty > 0) {
                txtToteBag.setText("NU Tote Bag x " + ToteBagQty +
                        " = ₱" + (ToteBagQty * 399));
                total += ToteBagQty * 399;
            } else {
                txtToteBag.setVisibility(TextView.GONE);
            }

            if (ShirtQty > 0) {
                txtShirt.setText("NU T-Shirt x " + ShirtQty +
                        " = ₱" + (ShirtQty * 450));
                total += ShirtQty * 450;
            } else {
                txtShirt.setVisibility(TextView.GONE);
            }

            txtTotal.setText("Total: ₱" + total);
        }
    }

