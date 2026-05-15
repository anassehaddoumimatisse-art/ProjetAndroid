package com.example.myapplication;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;



public class SQLiteDataBaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "gestion_rdv";
    public static final String Table_professionnels = "Professionnel";
    public static final String Table_rdv = "RendezVous";


    public static final String COL_1 = "ID";
    public static final String COL_2 = "nom";
    public static final String COL_3 = "prenom";
    public static final String COL_4 = "type";
    public static final String COL_5 = "adresse";
    public static final String COL_6 = "mail";
    public static final String COL_7 = "telephone";
    public static final String COL_8 = "code_postale";



    public static final String COL_10= "ID";
    public static final String COL_20 = "date";
    public static final String COL_30 = "heure";
    public static final String COL_40 = "professionnel";







    public SQLiteDataBaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1); // on va utiliser une base de données SQLite appelée gestion_rdv
    }

    @Override
    public void onCreate(SQLiteDatabase db) { // cette methode est appele automatiquement apres qu on est creer la base de donne juste avant, elle fais le lien comme quoi db c est gestion_rdv

        db.execSQL("CREATE TABLE " + Table_professionnels + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, nom TEXT, prenom TEXT, type TEXT , adresse TEXT , mail TEXT , telephone TEXT, code_postale TEXT )");
        db.execSQL("CREATE TABLE " + Table_rdv + "(ID INTEGER PRIMARY KEY AUTOINCREMENT, date TEXT, heure TEXT, professionnel TEXT)");

    }


    public void onUpgrade(SQLiteDatabase db , int oldVersion , int newVersion) {

    }

    public void insertData_pro(String nom , String prenom,String type, String adresse ,String mail, String numero,String code_postale ){
        SQLiteDatabase db = this.getWritableDatabase();// permet de dire a android qu on vas etre mode criture sur la base sqlite qui est gestion rdv
        ContentValues cv = new ContentValues();  //crée un objet qui va stocker les données avant de les envoyer dans la base.

         //D'après ce que j'ai compris, la valeur qu'il y a à droite va dans la valeur qu'il y a à gauche, c'est ça ? Et on ajoute ça grâce à pute dans un CV.
        cv.put(COL_2,nom);
        cv.put(COL_3,prenom);
        cv.put(COL_4,type);
        cv.put(COL_5,adresse);
        cv.put(COL_6,mail);
        cv.put(COL_7,numero);
        cv.put(COL_8,code_postale);
        db.insert ( Table_professionnels, null, cv);
        db.close();

    }
    public void insertData_rdv(String date , String heure,String professionnel ){
        SQLiteDatabase db = this.getWritableDatabase(); //db =a gestion_rdv  car getWritableDatabase() qui ouvre la base
        ContentValues cv = new ContentValues();

        cv.put(COL_20,date);
        cv.put(COL_30,heure);
        cv.put(COL_40,professionnel);


        db.insert (Table_rdv, null, cv);
        db.close();

    }
    public Cursor getAllData() {  // type de retour de la methode cursor obligatoir
        SQLiteDatabase db =this.getReadableDatabase(); //l ouvre en mode l ecture pas modifier comme avant
        Cursor result = db.rawQuery("select * from "+Table_professionnels ,null);// on dstocke la requete ns un cursor car avec un sting ou autre on ne peut pas autre foncyionnalite d un cursor c est lire ,parcourir les ligne
        return result;
    }
    public Cursor getAllDataecran3(String codeP) {  // type de retour de la methode cursor obligatoir
        SQLiteDatabase db = this.getReadableDatabase(); //l ouvre en mode l ecture pas modifier comme avant
        Cursor result = db.rawQuery("select * from " + Table_professionnels + " where code_postale= '" + codeP+"'",null)
        ;// on dstocke la requete ns un cursor car avec un sting ou autre on ne peut pas autre foncyionnalite d un cursor c est lire ,parcourir les ligne
        return result;
    }
        public Cursor getAllDataplanning(String date) {
        SQLiteDatabase db =this.getReadableDatabase();
        Cursor resultA= db.rawQuery(" select * from "+ Table_rdv+" where date= '"+date +"' ",null);
        return resultA;
    }

}