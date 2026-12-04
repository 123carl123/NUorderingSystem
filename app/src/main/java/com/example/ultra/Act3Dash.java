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
    Button btnEspresso, btnCappuccino, btnLatte, btnMocha, btnAmericano, btnViewCart;
    LinearLayout linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6;
    int espressoQty = 0;
    int cappuccinoQty = 0;
    int latteQty = 0;
    int mochaQty = 0;
    int americanoQty = 0;

    int total = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.act3orderdash);

        edtSearch = findViewById(R.id.edtSearch);

        btnCappuccino = findViewById(R.id.btnCappuccino);
        btnLatte = findViewById(R.id.btnLatte);
        btnMocha = findViewById(R.id.btnMocha);
        btnAmericano = findViewById(R.id.btnAmericano);
        btnViewCart = findViewById(R.id.btnViewCart);

        linearLayout2 = findViewById(R.id.linearLayout2);
        linearLayout3 = findViewById(R.id.linearLayout3);
        linearLayout4 = findViewById(R.id.linearLayout4);
        linearLayout5 = findViewById(R.id.linearLayout5);
        linearLayout6 = findViewById(R.id.linearLayout6);

        btnEspresso.setOnClickListener(v -> {
            espressoQty++;
            Toast.makeText(this, "Espresso added to cart!", Toast.LENGTH_SHORT).show();
        });

        btnCappuccino.setOnClickListener(v -> {
            cappuccinoQty++;
            Toast.makeText(this, "Cappuccino added to cart!", Toast.LENGTH_SHORT).show();
        });

        btnLatte.setOnClickListener(v -> {
            latteQty++;
            Toast.makeText(this, "Cafe Latte added to cart!", Toast.LENGTH_SHORT).show();
        });

        btnMocha.setOnClickListener(v -> {
            mochaQty++;
            Toast.makeText(this, "Cafe Mocha added to cart!", Toast.LENGTH_SHORT).show();
        });

        btnAmericano.setOnClickListener(v -> {
            americanoQty++;
            Toast.makeText(this, "Americano added to cart!", Toast.LENGTH_SHORT).show();
        });

        edtSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String search = s.toString().toLowerCase().trim();

                linearLayout2.setVisibility(
                        "espresso".contains(search) ? View.VISIBLE : View.GONE);

                linearLayout3.setVisibility(
                        "cappuccino".contains(search) ? View.VISIBLE : View.GONE);

                linearLayout4.setVisibility(
                        "cafe latte".contains(search) ? View.VISIBLE : View.GONE);

                linearLayout5.setVisibility(
                        "cafe mocha".contains(search) ? View.VISIBLE : View.GONE);

                linearLayout6.setVisibility(
                        "americano".contains(search) ? View.VISIBLE : View.GONE);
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
            intent.putExtra("espressoQty", espressoQty);
            intent.putExtra("cappuccinoQty", cappuccinoQty);
            intent.putExtra("latteQty", latteQty);
            intent.putExtra("mochaQty", mochaQty);
            intent.putExtra("americanoQty", americanoQty);
            startActivity(intent);

        });

        btnEspresso.setOnClickListener(v -> {
            espressoQty++;

            Toast.makeText(this,
                    "Espresso added to cart!",
                    Toast.LENGTH_SHORT).show();
        });

    }

    private void showCart() {

        total = 0;

        StringBuilder cartDetails = new StringBuilder();

        if (espressoQty > 0) {
            cartDetails.append("Espresso x ").append(espressoQty)
                    .append(" = ₱").append(80 * espressoQty).append("\n\n");
            total += 80 * espressoQty;
        }

        if (cappuccinoQty > 0) {
            cartDetails.append("Cappuccino x ").append(cappuccinoQty)
                    .append(" = ₱").append(100 * cappuccinoQty).append("\n\n");
            total += 100 * cappuccinoQty;
        }

        if (latteQty > 0) {
            cartDetails.append("Cafe Latte x ").append(latteQty)
                    .append(" = ₱").append(110 * latteQty).append("\n\n");
            total += 110 * latteQty;
        }

        if (mochaQty > 0) {
            cartDetails.append("Cafe Mocha x ").append(mochaQty)
                    .append(" = ₱").append(120 * mochaQty).append("\n\n");
            total += 120 * mochaQty;
        }

        if (americanoQty > 0) {
            cartDetails.append("Americano x ").append(americanoQty)
                    .append(" = ₱").append(90 * americanoQty).append("\n\n");
            total += 90 * americanoQty;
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

                        espressoQty = 0;
                        cappuccinoQty = 0;
                        latteQty = 0;
                        mochaQty = 0;
                        americanoQty = 0;

                        Toast.makeText(this, "Cart cleared!", Toast.LENGTH_SHORT).show();

                    })
                    .show();
        }
    }
}
