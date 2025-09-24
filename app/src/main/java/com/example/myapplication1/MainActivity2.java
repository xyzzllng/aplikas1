package com.example.myapplication1;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.second_activity2); // pastikan nama layout sesuai

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Method ini dipanggil oleh tombol di XML (android:onClick="showText")
    public void showText(View view) {
        // Ambil input dari EditText
        EditText editText = findViewById(R.id.editText);
        String nomor = editText.getText().toString();

        // Ambil pilihan dari RadioGroup
        RadioGroup radioGroup = findViewById(R.id.radioGroup); // pastikan XML ada android:id="@+id/radioGroup"
        int selectedId = radioGroup.getCheckedRadioButtonId();

        String jenis;
        if (selectedId != -1) {
            RadioButton selectedRadio = findViewById(selectedId);
            jenis = selectedRadio.getText().toString();
        } else {
            jenis = "Belum dipilih";
        }

        // Tampilkan hasil dengan Toast
        Toast.makeText(this, "Nomor: " + nomor + "\nJenis: " + jenis, Toast.LENGTH_SHORT).show();
    }
}
