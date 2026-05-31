package com.example.myapplication;
import android.content.Intent;
import android.view.View;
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
// maintenant a zzzzoubir
public class MainActivity extends AppCompatActivity {
    private EditText editnom, editprenom, editadresse, editmail, edittelephone, editcode;
    private RadioButton radioPharma , radioGener ,radioDentis, radioBiolo;
    private SQLiteDataBaseHelper db;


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
        editnom = findViewById(R.id.editnom);
        editprenom = findViewById(R.id.editprenom);
        editadresse = findViewById(R.id.editadresse);
        editmail = findViewById(R.id.editmail);
        edittelephone = findViewById(R.id.edittelephone);
        radioPharma = findViewById(R.id.Rpharmacien);
        radioGener = findViewById(R.id.Rgeneraliste);
        radioDentis = findViewById(R.id.Rdentiste);
        radioBiolo = findViewById(R.id.Rbiologiste);
        editcode = findViewById(R.id.editcode);
        db = new SQLiteDataBaseHelper(this);



    }
        public void Enregistrerpro(View view){
            String type=" ";
            if (radioBiolo.isChecked()){
                type= "Biologiste" ;

            }
            if (radioDentis.isChecked()){
                 type= "Dentiste" ;

            }
            if (radioGener.isChecked()){
                 type= "Generaliste" ;

            }
            if (radioPharma.isChecked()){
                 type= "Pharmacien " ;

            }
            String nom =(editnom.getText().toString());
            String prenom =(editprenom.getText().toString());
            String adresse =(editadresse.getText().toString());
            String numero =(edittelephone.getText().toString());
            String mail =(editmail.getText().toString());
            String code =(editcode.getText().toString());




            db.insertData_pro(nom,prenom,type,adresse,mail,numero,code);

            Intent intent = new Intent(MainActivity.this, MainActivity1.class);
            startActivity(intent);
        }


}