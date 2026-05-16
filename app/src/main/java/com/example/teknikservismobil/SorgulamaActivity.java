package com.example.teknikservismobil;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class SorgulamaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sorgulama);

        EditText txtTakipNo = findViewById(R.id.txtTakipNo);
        Button btnDetayaGit = findViewById(R.id.btnDetayaGit);

        btnDetayaGit.setOnClickListener(v -> {
            String girilenNumara = txtTakipNo.getText().toString();

            Intent intent = new Intent(SorgulamaActivity.this, DurumActivity.class);
            intent.putExtra("TAKIP_NO", girilenNumara);

            startActivity(intent);
        });
    }
}