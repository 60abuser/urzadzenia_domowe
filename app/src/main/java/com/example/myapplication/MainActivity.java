package com.example.myapplication;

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

public class MainActivity extends AppCompatActivity {

    EditText editText1;
    TextView text1;

    TextView text2;

    Button button1;
    boolean odk;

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
        editText1 = findViewById(R.id.a);

        text1 = findViewById(R.id.b);

        text2 = findViewById(R.id.c);

        button1 = findViewById(R.id.d);
        odk = true;
    }

    public void pralka(View view){
        int tekst = Integer.parseInt(editText1.getText().toString());
        text1.setText("Numer prania: " + tekst);
    }

    public void But(View view){
        if(odk==true) {
            button1.setText("Wyłącz");
            text2.setText("Odkurzacz włączony");
            odk = false;
        }
        else{
            button1.setText("Włącz");
            text2.setText("Odkurzacz wyłączony");
            odk=true;
        }
    }
}