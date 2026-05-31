package com.example.myapplication;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CalendarView;
import android.widget.Spinner;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity3 extends AppCompatActivity {

    private CalendarView calendarView ;
    private String cuRDate ;
    private SQLiteDataBaseHelper db ;
    Spinner spin ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = new SQLiteDataBaseHelper(this);

        calendarView = findViewById(R.id.calendrierplanning);
        spin =findViewById(R.id.spinnerafficheplanning);
        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener()
        {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int dayOfMonth) {
                cuRDate = String.valueOf(dayOfMonth)+"/"+ String.valueOf(month+1);
            } //dès que l’écran démarre, le calendrier doit écouter les changements de date”.

        });
    }
    public void afficheplanni(View view) {
        Cursor cursor = db.getAllDataplanning(cuRDate);
        ArrayList<String> afficheplanni = new ArrayList<>();
        while (cursor.moveToNext()) { // on parcour le cursor et pour chaque ligne on prend la premiere valeur

            String heure= cursor.getString(2);
            String professionnel = cursor.getString(3);

            afficheplanni.add(heure +" "+professionnel);

        }
        ArrayAdapter<String> x= new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,afficheplanni
        );
        x.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spin.setAdapter(x);

    }

}