package com.example.hilobasico;

import android.os.Bundle;
import android.view.View;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView tvMostrar;
    private Button btnEnviar;
    private TextView btnProbar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main); //vinculacion del java con el layout, imprecsindible

        //seccion de seteos de nombres y vinculacion con sus ids en el layout
        tvMostrar=findViewById(R.id.tvMostrar);
        btnEnviar=findViewById(R.id.btnEnviar);
        btnProbar=findViewById(R.id.btnProbar);


        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Thread thread= new Thread(new Runnable() { //creando un nuevo hilo, se le pasa un nuevo runnable al constructor del hilo
                    @Override
                    public void run() { //run va a correr una tarea especifica, lo de adentro, este metodo se genera al crear un runnable
                        try {
                            Thread.sleep(6000); //simulamos una espera
                        } catch (InterruptedException e)
                        {
                            throw new  RuntimeException(e); //trycatch es necesario porque hay un tiempo de espera, y si pasa algo el hilo no sabe como identificarlo, asi que debemos manejar la excepcion
                        }
                        runOnUiThread(new Runnable() { //se lo pasamos a la interfaz del usuario, que corra ahi el hilo principal. Cada vez que se llama a la interfaz Runnable se puede crear un nuevo runnable
                            @Override
                            public void run() { //y se crea de nuevo automaticamente un metodo run, que es el unico de la interrfaz
                                tvMostrar.setText(R.string.hilo_ejecutado); //lo que hace este metodo, como tarea especifica es setear el texto que muestra el estado del hilo como el string que declaramos
                            }
                        });
                    }
                });
                thread.start();
            }
        });
    }
}