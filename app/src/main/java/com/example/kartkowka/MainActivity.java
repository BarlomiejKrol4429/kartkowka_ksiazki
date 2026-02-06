package com.example.kartkowka;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText tytul;
    private EditText autor;
    private EditText cena;
    private CheckBox czy_promocja;
    private SeekBar promocja;
    private RadioButton dramat;
    private RadioButton epika;
    private RadioButton kryminal;
    private Button dodaj;
    private TextView dodane_ksiazki;

    private int wybrana_kategoria = 0;
    private int znizka = 0;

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

        tytul = findViewById(R.id.tytul);
        autor = findViewById(R.id.autor);
        cena = findViewById(R.id.cena);
        czy_promocja = findViewById(R.id.czy_promocja);
        promocja = findViewById(R.id.promocja);
        dramat = findViewById(R.id.kat_dramat);
        epika = findViewById(R.id.kat_epika);
        kryminal = findViewById(R.id.kat_kryminal);
        dodaj = findViewById(R.id.dodaj);
        dodane_ksiazki = findViewById(R.id.dodane_ksiazki);

        promocja.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                        znizka = i;
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {

                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                }
        );

        dramat.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                        if(b){
                            wybrana_kategoria = 0;
                        }

                    }
                }
        );
        epika.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                        if(b){
                            wybrana_kategoria = 1;
                        }
                    }
                }
        );
        kryminal.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                        if(b){
                            wybrana_kategoria = 2;
                        }
                    }
                }
        );

        dodaj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if(czy_promocja.isChecked()){
                            double cena_p = Double.parseDouble(String.valueOf(cena.getText()));
                            double cena_p1 = cena_p/100;
                            double cena_koncowa = cena_p - (cena_p1 * znizka);
                            Ksiazka ksiazka = new Ksiazka(String.valueOf(tytul.getText()), String.valueOf(autor.getText()),cena_koncowa, wybrana_kategoria);
                            dodane_ksiazki.setText(ksiazka.toString());
                        }else{
                            Ksiazka ksiazka = new Ksiazka(String.valueOf(tytul.getText()), String.valueOf(autor.getText()),Double.parseDouble(String.valueOf(cena.getText())), wybrana_kategoria);
                            dodane_ksiazki.setText(ksiazka.toString());
                        }
                    }
                }
        );
    }
}