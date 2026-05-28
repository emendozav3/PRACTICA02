package com.example.practicaaplicacionesmoviles;

import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;



public class PracticaApiRest extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_practica_api_rest);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText txtAlumnos = findViewById(R.id.txtDatos);
        RequestQueue queue = Volley.newRequestQueue(this);
        String urlCompleta = "https://bubgxnubktjpbikwbyst.supabase.co/rest/v1/alumnos";

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                urlCompleta,
                null,
                response -> {
                    try {
                        StringBuilder texto = new StringBuilder();
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject jsonAlumno = response.getJSONObject(i);
                            texto.append((i + 1)).append(" ").append(jsonAlumno.optString("apellidos_nombres", "")).append("\n");
                            texto.append("Cédula: ").append(jsonAlumno.optString("cedula", "")).append("\n");
                            texto.append("Correo: ").append(jsonAlumno.optString("correo_institucional", "")).append("\n");
                            texto.append("Correo MS: ").append(jsonAlumno.optString("correo_microsoft", "")).append("\n\n");
                        }
                        txtAlumnos.setText(texto.toString());

                    } catch (Exception e) {
                        txtAlumnos.setText("Error procesando datos:\n" + e.getMessage());
                    }
                },
                error -> {
                    String errorMsg = "Error API: " + error.getMessage();
                    if (error.networkResponse != null) {
                        errorMsg += " (Código: " + error.networkResponse.statusCode + ")";
                    }
                    txtAlumnos.setText(errorMsg);
                }
        ) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("apikey", "sb_secret_aQMlA65u9sfheQsabCbuiA_KNUze6pN");
                headers.put("Authorization", "Bearer sb_secret_aQMlA65u9sfheQsabCbuiA_KNUze6pN");
                return headers;
            }
        };

        queue.add(request);
    }
}