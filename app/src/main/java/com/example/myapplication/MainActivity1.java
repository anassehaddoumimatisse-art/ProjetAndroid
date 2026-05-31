package com.example.myapplication;
import android.content.Intent;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.Spinner;
import android.database.Cursor;
import java.util.ArrayList;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity1 extends AppCompatActivity {
   private EditText ediHeure;
   private CalendarView calendarView ;
   private String cuRDate ;
   private SQLiteDataBaseHelper db ;
   Spinner spin ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = new SQLiteDataBaseHelper(this);
        ediHeure= findViewById(R.id.editheure);
        calendarView =findViewById(R.id.calendrierRdv);
        spin =findViewById(R.id.spinnerprofessionnel);


        Cursor cursor = db.getAllData();
        ArrayList<String> professionnels = new ArrayList<>();
        while (cursor.moveToNext()) { // on parcour le cursor et pour chaque ligne on prend la premiere valeur

            String nom = cursor.getString(1);
            String prenom = cursor.getString(2);
            String type = cursor.getString(3);
            professionnels.add(nom +" "+prenom+" "+type);

        }
        ArrayAdapter<String> rrdv = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,professionnels
        );
        rrdv.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spin.setAdapter(rrdv);










        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int dayOfMonth) {
                cuRDate = String.valueOf(dayOfMonth)+"/"+ String.valueOf(month+1);
            }

        } );

    }
    public void prendrerdv(View view) {
        String heure = (ediHeure.getText().toString());

           String professionnel = spin.getSelectedItem().toString();
        db.insertData_rdv(cuRDate,heure,professionnel);
        Intent intent = new Intent(MainActivity1.this, MainActivity2.class);
        startActivity(intent);
    }
}