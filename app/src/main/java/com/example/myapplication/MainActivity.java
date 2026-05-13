package com.example.myapplication;
import android.view.View;      // <-- pour "View view"

import android.os.Bundle;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editnom, editprenom, editadresse, editmail, edittelephone;
    RadioGroup radiogroup;
    Button btnEnregistrer;

    SQLiteDataBaseHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        editnom = findViewById(R.id.editnom);
        editprenom = findViewById(R.id.editprenom);
        editadresse = findViewById(R.id.editadresse);
        editmail = findViewById(R.id.editmail);
        edittelephone = findViewById(R.id.edittelephone);
        radiogroup = findViewById(R.id.radiogroup);
        btnEnregistrer = findViewById(R.id.Enregistrer);
        public void Enregistrer (View view){





            db.insertData_pro( editnom.getText().toString(), editprenom.getText().toString(),editadresse.getText().toString (),editmail.getText().toString(),edittelephone.getText().toString();



        }


        });
    }
}