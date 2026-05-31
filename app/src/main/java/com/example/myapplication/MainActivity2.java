package com.example.myapplication;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity {
    private EditText editcode;
    private Spinner spin ;
    private SQLiteDataBaseHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spin =findViewById(R.id.spinnerafficheProfessionnel);
        editcode=findViewById(R.id.edtCodePostal);
        db = new SQLiteDataBaseHelper(this);
    }
    public void affichepro(View view) {
        String code = (editcode.getText().toString());
        Cursor cursor = db.getAllDataecran3(code);
        ArrayList<String> affichep = new ArrayList<>();
        while (cursor.moveToNext()) { // on parcour le cursor et pour chaque ligne on prend la premiere valeur

            String nom= cursor.getString(1);
            String prenom = cursor.getString(2);
            String type = cursor.getString(3);
            affichep.add(nom +" "+prenom+" "+type);

        }
        ArrayAdapter<String> x= new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,affichep
        );
        x.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spin.setAdapter(x);
        Intent intent = new Intent(MainActivity2.this, MainActivity3.class);
        startActivity(intent);


    }
}