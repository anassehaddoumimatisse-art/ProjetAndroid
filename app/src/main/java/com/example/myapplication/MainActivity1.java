package com.example.myapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.CalendarView;
import android.widget.ArrayAdapter;
import java.util.ArrayList;

public class MainActivity1 extends AppCompatActivity {
    CalendarView calendrierRdv;
    EditText editheure;
    Spinner spinnerprofessionnel;
    SQLiteDataBaseHelper db;
    String dateChoisie;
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
        calendrierRdv = findViewById(R.id.calendrierRdv);
        editheure = findViewById(R.id.editheure);
        spinnerprofessionnel = findViewById(R.id.spinnerprofessionnel);

        db = new SQLiteDataBaseHelper(this);

        calendrierRdv.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth) {
                dateChoisie = dayOfMonth + "/" + (month + 1) + "/" + year;
            }
        });
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, list);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerprofessionnel.setAdapter(adapter);

    }
    public void prendreRdv(View view) {
        String heure = editheure.getText().toString();
        int professionnelId = spinnerprofessionnel.getSelectedItemPosition() + 1; // ID approximatif

        db.insertData_rdv(dateChoisie, heure, professionnelId);


}