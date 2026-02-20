package com.example.appgps;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

public class FlagActivity extends AppCompatActivity {

    private String paisCorrecto;
    private int puntos = 0;

    private TextView tvPuntos, tvTemporizador;
    private CountDownTimer timer;

    private Button btnVolver, btnSalir, btnIrAlPais;
    private ImageButton f1,f2,f3,f4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flag);

        tvPuntos = findViewById(R.id.tvPuntos);
        tvTemporizador = findViewById(R.id.tvTemporizador);

        f1 = findViewById(R.id.flag1);
        f2 = findViewById(R.id.flag2);
        f3 = findViewById(R.id.flag3);
        f4 = findViewById(R.id.flag4);

        btnVolver = findViewById(R.id.btnVolver);
        btnSalir = findViewById(R.id.btnSalir);
        btnIrAlPais = findViewById(R.id.btnIrAlPais);

        generarPregunta();

        btnVolver.setOnClickListener(v -> generarPregunta());

        btnSalir.setOnClickListener(v -> finish());

        btnIrAlPais.setOnClickListener(v -> {
            Intent intent = new Intent(FlagActivity.this, MapsActivity.class);
            intent.putExtra("PAIS", paisCorrecto);
            startActivity(intent);
        });

        iniciarTemporizador();
    }

    private void generarPregunta(){
        paisCorrecto = CountryData.getRandom();

        ArrayList<String> opciones = new ArrayList<>();
        opciones.add(paisCorrecto);

        while(opciones.size() < 4){
            String random = CountryData.getRandom();
            if(!opciones.contains(random)){
                opciones.add(random);
            }
        }

        Collections.shuffle(opciones);

        asignarBandera(f1, opciones.get(0));
        asignarBandera(f2, opciones.get(1));
        asignarBandera(f3, opciones.get(2));
        asignarBandera(f4, opciones.get(3));
    }

    private void asignarBandera(ImageButton boton, String codigo){
        int resId = getResources().getIdentifier(codigo.toLowerCase(), "drawable", getPackageName());
        if(resId == 0){
            boton.setImageResource(R.drawable.placeholder); // placeholder genérico
        } else {
            boton.setImageResource(resId);
        }

        boton.setOnClickListener(v -> {
            if(codigo.equalsIgnoreCase(paisCorrecto)){
                puntos++;
                tvPuntos.setText("Puntos: " + puntos);
                Toast.makeText(this, "¡Correcto!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Incorrecto 😢", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void iniciarTemporizador(){
        timer = new CountDownTimer(3*60*1000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                int minutos = (int)(millisUntilFinished/60000);
                int segundos = (int)((millisUntilFinished%60000)/1000);
                tvTemporizador.setText(String.format("%02d:%02d", minutos, segundos));
            }

            @Override
            public void onFinish() {
                Toast.makeText(FlagActivity.this, "¡Tiempo terminado! Puntos: " + puntos, Toast.LENGTH_LONG).show();
                puntos = 0;
                tvPuntos.setText("Puntos: 0");
            }
        }.start();
    }

    @Override
    protected void onDestroy() {
        if(timer != null) timer.cancel();
        super.onDestroy();
    }
}
