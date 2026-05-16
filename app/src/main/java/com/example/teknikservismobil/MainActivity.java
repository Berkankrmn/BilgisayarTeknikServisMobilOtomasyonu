package com.example.teknikservismobil;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Butonları XML'deki yeni ID'leri ile bağlıyoruz
        Button btnSorgula = findViewById(R.id.btnSorgula);
        Button btnIletisim = findViewById(R.id.btnIletisim);

        // Cihaz Sorgula butonuna basılınca yapılacaklar
        btnSorgula.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SorgulamaActivity.class);
            startActivity(intent);
        });

        // İletişim butonuna basılınca yapılacaklar (Çökmemesi için Toast mesajı bağladık)
        btnIletisim.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "Destek Hatlarımıza Yakında Buradan Ulaşabilirsiniz!", Toast.LENGTH_SHORT).show();
        });
    }
}