package com.example.act4kgconverter_ramos;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText edtGrams;
        Button btnConvert;
        TextView txtResult;

        edtGrams = findViewById(R.id.edtGrams);
        btnConvert = findViewById(R.id.btnConvert);
        txtResult = findViewById(R.id.txtResult);

        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String gramsText = edtGrams.getText().toString().trim();

                if (gramsText.isEmpty()){
                    txtResult.setText("Please enter a value in grams.");
                } else if (gramsText.matches("-?\\\\d+(\\\\.\\\\d+)?")) {
                    txtResult.setText("Invalid input! Please use numbers only.");
                } else {
                    double grams = Double.parseDouble(gramsText);
                    double kilograms = grams / 1000;

                    DecimalFormat df = new DecimalFormat("0.##########");
                    txtResult.setText("The " + df.format(grams) + " grams is equal to " + df.format(kilograms) + " kg.");
                }
            }
        });
    }
}