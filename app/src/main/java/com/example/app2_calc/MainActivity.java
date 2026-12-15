package com.example.app2_calc;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button multiply;

    Button divide;
    Button addition;
    Button subtract;
    EditText num1,num2;

    TextView res;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        num1=findViewById(R.id.num1);
        num2=findViewById(R.id.num2);
        multiply=findViewById(R.id.multiply);
        divide=findViewById(R.id.divide);
        subtract=findViewById(R.id.subtract);
        addition=findViewById(R.id.addition);
        res=findViewById(R.id.res);

        addition.setOnClickListener(v -> {

            double a=Double.parseDouble(num1.getText().toString());
            double b=Double.parseDouble(num2.getText().toString());
            double sum=a+b;
            res.setText(("addition"+sum));
        });

        subtract.setOnClickListener(v -> {

            double a=Double.parseDouble(num1.getText().toString());
            double b=Double.parseDouble(num2.getText().toString());
            double sub=a+b;
            res.setText(("addition"+sub));
        });

        multiply.setOnClickListener(v -> {

            double a=Double.parseDouble(num1.getText().toString());
            double b=Double.parseDouble(num2.getText().toString());
            double mul=a+b;
            res.setText(("addition"+mul));
        });

        divide.setOnClickListener(v -> {

            double a=Double.parseDouble(num1.getText().toString());
            double b=Double.parseDouble(num2.getText().toString());
            double div=a+b;
            res.setText(("addition"+div));
        });




    }
}