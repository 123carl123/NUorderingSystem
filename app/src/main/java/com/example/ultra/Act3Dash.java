package com.example.ultra;


import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import android.app.AlertDialog;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;


public class Act3Dash extends AppCompatActivity {

    EditText edtSearch;
    Button btnJacket, btnTumbler, btnToteBag, btnShirt, btnViewCart;
    LinearLayout linearLayout1, linearLayout2, linearLayout3, linearLayout4, linearLayout5;
    int JacketQty = 0;
    int TumblerQty = 0;
    int ToteBagQty = 0;
    int ShirtQty = 0;

    int total = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.act3orderdash);

        edtSearch = findViewById(R.id.edtSearch);

        btnJacket = findViewById(R.id.btnJacket);
        btnTumbler = findViewById(R.id.btnTumbler);
        btnToteBag = findViewById(R.id.btnToteBag);
        btnShirt = findViewById(R.id.btnShirt);
        btnViewCart = findViewById(R.id.btnViewCart);

        linearLayout1 = findViewById(R.id.linearLayout1);
        linearLayout2 = findViewById(R.id.linearLayout2);
        linearLayout3 = findViewById(R.id.linearLayout3);
        linearLayout4 = findViewById(R.id.linearLayout4);

        btnJacket.setOnClickListener(v -> {
            JacketQty++;
            Toast.makeText(this, "NU Jacket added to cart!", Toast.LENGTH_SHORT).show();
        });

        btnTumbler.setOnClickListener(v -> {
            TumblerQty++;
            Toast.makeText(this, "NU Tumbler added to cart!", Toast.LENGTH_SHORT).show();
        });

        btnToteBag.setOnClickListener(v -> {
            ToteBagQty++;
            Toast.makeText(this, "NU Tote Bag added to cart!", Toast.LENGTH_SHORT).show();
        });

        btnShirt.setOnClickListener(v -> {
            ShirtQty++;
            Toast.makeText(this, "NU T-Shirt added to cart!", Toast.LENGTH_SHORT).show();
        });



        edtSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String search = s.toString().toLowerCase().trim();

                linearLayout1.setVisibility(
                        "Jacket".contains(search) ? View.VISIBLE : View.GONE);

                linearLayout2.setVisibility(
                        "Tumbler".contains(search) ? View.VISIBLE : View.GONE);

                linearLayout3.setVisibility(
                        "Tote Bag".contains(search) ? View.VISIBLE : View.GONE);

                linearLayout4.setVisibility(
                        "Shirt".contains(search) ? View.VISIBLE : View.GONE);


            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        btnViewCart.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Act3Dash.this,
                    Act3OrderSum.class
            );
            intent.putExtra("JacketQty", JacketQty);
            intent.putExtra("TumblerQty", TumblerQty);
            intent.putExtra("ToteBagQty", ToteBagQty);
            intent.putExtra("ShirtQty", ShirtQty);
            startActivity(intent);

        });


    }

    private void showCart() {

        total = 0;

        StringBuilder cartDetails = new StringBuilder();

        if (JacketQty > 0) {
            cartDetails.append("Jacket x ").append(JacketQty)
                    .append(" = ₱").append(750 * JacketQty).append("\n\n");
            total += 750 * JacketQty;
        }

        if (TumblerQty > 0) {
            cartDetails.append("Tumbler x ").append(TumblerQty)
                    .append(" = ₱").append(500 * TumblerQty).append("\n\n");
            total += 500 * TumblerQty;
        }

        if (ToteBagQty > 0) {
            cartDetails.append("Tote Bag x ").append(ToteBagQty)
                    .append(" = ₱").append(399 * ToteBagQty).append("\n\n");
            total += 399 * ToteBagQty;
        }

        if (ShirtQty > 0) {
            cartDetails.append("T-Shirt x ").append(ShirtQty)
                    .append(" = ₱").append(450 * ShirtQty).append("\n\n");
            total += 450 * ShirtQty;
        }

        if (total == 0) {
            new AlertDialog.Builder(this)
                    .setTitle("My Cart")
                    .setMessage("Your cart is empty!")
                    .setPositiveButton("OK", null)
                    .show();

        } else {

            cartDetails.append("--------------------\n");
            cartDetails.append("Total: ₱").append(total);

            new AlertDialog.Builder(this)
                    .setTitle("My Cart")
                    .setMessage(cartDetails.toString())
                    .setPositiveButton("OK", null)
                    .setNegativeButton("Clear Cart", (dialog, which) -> {

                        JacketQty = 0;
                        TumblerQty = 0;
                        ToteBagQty = 0;
                        ShirtQty = 0;

                        Toast.makeText(this, "Cart cleared!", Toast.LENGTH_SHORT).show();

                    })
                    .show();
        }
    }
}
