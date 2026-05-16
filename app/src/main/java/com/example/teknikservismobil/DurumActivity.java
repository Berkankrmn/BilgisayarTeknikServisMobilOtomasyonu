package com.example.teknikservismobil;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DurumActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle Bundle) {
        super.onCreate(Bundle);
        setContentView(R.layout.activity_durum);

        TextView lblTakipNo = findViewById(R.id.lblTakipNo);

        Intent gelenPaket = getIntent();
        String gelenNumara = gelenPaket.getStringExtra("TAKIP_NO");

        if (gelenNumara != null && !gelenNumara.isEmpty()) {
            lblTakipNo.setText("Takip No: " + gelenNumara);
        }
    }
}