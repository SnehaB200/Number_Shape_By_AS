package com.example.numbershapeapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText numInput;
    private Button checkBTN;
    private TextView resultTringle, resultSquare;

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

        numInput = findViewById(R.id.numberInput);
        checkBTN = findViewById(R.id.checkBtn);
        resultTringle = findViewById(R.id.resTringleTxt);
        resultSquare = findViewById(R.id.resSquareTxt);


        checkBTN.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if(!TextUtils.isEmpty(numInput.getText().toString())){
            double number = Double.parseDouble(numInput.getText().toString());

            if(isTringle(number)) {
                resultTringle.setText("Tringle : True");
            }else{
                resultTringle.setText("Tringle : False");
            }

            if(isSqure(number)){
                resultSquare.setText("Square: True");
            }else{
                resultSquare.setText("Square: False");
            }
        }else{
            numInput.setError("Please enter a number");
        }
    }

    public boolean isSqure(double num){
        double sqrtRoot = Math.sqrt(num);

        if(sqrtRoot == Math.floor(sqrtRoot)){
            return true;
        }else{
            return false;
        }
    }

    public boolean isTringle(double num){
        int x = 1;
        int tringleNum = 1;
        while(tringleNum < num){
            x++;
            tringleNum += x;
        }
        if(tringleNum == num){
            return true;
        }else{
            return false;
        }
    }
}