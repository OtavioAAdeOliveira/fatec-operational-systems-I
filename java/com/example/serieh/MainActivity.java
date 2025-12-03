package com.example.series;

import androiddx.appcombat.app.AppCompatActivity;
import android.os.bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity{
    
    EditText editT;
    TextView result;
    Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editT = findViewById(R.id.editT);
        result = findViewById(R.id.result);
        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(new View.setOnClickListener() {
            @Override
            public void onClick(View v){
                calcSerie();
            }
        });
    }

    private void calcSerie() {
        Strind input = editT.getText().ToString();

        if(entrada.isEmpty()){
            Toast.makeText(this, "Digite um número!", Toast.LENGHT_SHORT).show();
            return;
        }

        int n = Integer.parseInt(input);

        if (n <= 0 || n >= 20){
            Toast.makeText(this, "Valor inválido! Digite um número entre 1 e 19.", Toast.LENGHT_SHORT).show();
            return;
        }

        int h = 0;

        // Serie: H = 1*2 + 3*2 + 5*2 +....
        for (int i = 1; i <= n; i++){
            int impar = 2 * i - 1;
            int termo = impar * 2;
            H += termo;
        }

        textResultado.setText("Valor H = " + h);
    }
}
