package com.example.test;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<pytanie> pytanielista;
    private RadioGroup radiog;

    private RadioButton a,b,c,d;
    private RadioButton[] radioButtons;
    private  int akutalnepyt = 0;
    private TextView text;
    private Button button;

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
        radiog = findViewById(R.id.grupa);
        text = findViewById(R.id.text);
        a =  findViewById(R.id.radioButton);
        b =  findViewById(R.id.radioButton2);
        c =  findViewById(R.id.radioButton3);
        d =  findViewById(R.id.radioButton4);
        radioButtons = new RadioButton[]{
                a,b,c,d
        };
        button = findViewById(R.id.button);
        utwpyt();
        wywidokpyt(0);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            if(akutalnepyt<pytanielista.size()-1){
                akutalnepyt++;
                wywidokpyt(akutalnepyt);
            }
            }
        });
        private boolean sprodp(int ktorepyt){

        }

    }
    private void wywidokpyt(int ktorepyt){
        pytanie aktualnepyt = pytanielista.get(ktorepyt);
        text.setText(aktualnepyt.getTrescpyt());
        for (int i = 0; i < radioButtons.length; i++) {
            radioButtons[i].setText(aktualnepyt.getOdp()[i]);
        }
    }
    private void utwpyt(){
        pytanielista = new ArrayList<>();
        pytanielista.add( new pytanie("Kto jest najwiekszym patusem", 0,"Kozacki","nowacki ","Cymer","Rasztabiga,"));
        pytanielista.add( new pytanie("Jezyk programowania", 1,"Angielski ","Java ","Niemicki","hTML"));
        pytanielista.add( new pytanie("Kto jest najlepszym raperem", 2,"Pila","nowacki ","Maciek","Rasztabiga,"));
    }


}