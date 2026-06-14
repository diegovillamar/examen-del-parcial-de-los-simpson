package com.game.simpsonslemas;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.game.simpsonslemas.models.Personajes;
import com.squareup.picasso.Picasso;

public class DetailsActivity extends AppCompatActivity {

    ImageView imgPersonaje;
    TextView tvNombrePersonaje;
    TextView tvOcupacionPersonaje;
    TextView tvEdadPersonaje;
    TextView tvEstadoPersonaje;
    TextView tvFrasePersonaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        imgPersonaje         = findViewById(R.id.img_detalle_personaje);
        tvNombrePersonaje    = findViewById(R.id.tv_detalle_nombre);
        tvOcupacionPersonaje = findViewById(R.id.tv_detalle_ocupacion);
        tvEdadPersonaje      = findViewById(R.id.tv_detalle_edad);
        tvEstadoPersonaje    = findViewById(R.id.tv_detalle_estado);
        tvFrasePersonaje     = findViewById(R.id.tv_detalle_frase);

        Personajes personaje = (Personajes) getIntent().getSerializableExtra("PERSONAJE");
        if (personaje != null) {
            String urlImagen = "https://cdn.thesimpsonsapi.com/200" + personaje.getPortrait_path();
            Picasso.get().load(urlImagen).into(imgPersonaje);

            tvNombrePersonaje.setText(personaje.getName());
            tvOcupacionPersonaje.setText(personaje.getOccupation());

            if (personaje.getAge() == 0) {
                tvEdadPersonaje.setVisibility(View.GONE);
            } else {
                tvEdadPersonaje.setVisibility(View.VISIBLE);
                tvEdadPersonaje.setText(String.valueOf(personaje.getAge()));
            }

            String status = personaje.getStatus();
            if (status != null && status.equalsIgnoreCase("Deceased")) {
                tvEstadoPersonaje.setBackground(ContextCompat.getDrawable(this, R.drawable.rectangle_deceased_textview));
                tvEstadoPersonaje.setTextColor(ContextCompat.getColor(this, R.color.red));
            } else {
                tvEstadoPersonaje.setBackground(ContextCompat.getDrawable(this, R.drawable.rectangle_alive_textview));
                tvEstadoPersonaje.setTextColor(ContextCompat.getColor(this, R.color.green));
            }
            tvEstadoPersonaje.setText(status);

            String[] frases = personaje.getPhrases();
            String frase = (frases != null && frases.length > 0) ? frases[0] : "Sin frase";
            tvFrasePersonaje.setText(frase);
        }
    }
}
