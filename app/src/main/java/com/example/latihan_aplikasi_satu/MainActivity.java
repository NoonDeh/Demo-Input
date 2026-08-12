package com.example.latihan_aplikasi_satu;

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
    Button button;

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

    }
    //"public void (namaFungsi)" = digunakan untuk membuat fungsi//
    //"EditText/TextView" + (Variabel Elemen [buat sendiri]) = jenis elemen//
    //"findViewById" = memasukkan id elemen//
    //(namaVariabel).setText(ubah isi) = digunakan untuk mengubah seluruh isi teks yang ada dielemen tersebut//
    //(namaVariabel).getText().toString() = (.getText())digunakan untuk mengambil isi inputan pengguna,(.toString()) lalu mengubahnya menjadi tipedata String//
    public void onRegisterButton (View view) {
        EditText IsiNama = findViewById(R.id.IsiNama);
        EditText EmailAddress = findViewById(R.id.EmailAddress);
        EditText NomorHp = findViewById(R.id.NomorHp);
        EditText Password = findViewById(R.id.Password);

        TextView HasilEmail = findViewById(R.id.HasilEmail);
        TextView HasilNoHp = findViewById(R.id.HasilNoHp);
        TextView HasilPassword = findViewById(R.id.HasilPassword);
        TextView HasilNama = findViewById(R.id.HasilNama);

        HasilNama.setText("Name: "+ IsiNama.getText().toString());
        HasilEmail.setText("Email: "+ EmailAddress.getText().toString());
        HasilNoHp.setText("No. Hp: " + NomorHp.getText().toString());
        HasilPassword.setText("Password: " + Password.getText().toString());
    }
}