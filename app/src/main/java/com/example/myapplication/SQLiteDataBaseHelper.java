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


    public static final String COL_10 = "ID";
    public static final String COL_20 = "date";
    public static final String COL_30 = "heure";
    public static final String COL_40= "id_professionnels";
    public static final String COL_50 = "id_visiteurs";






    public SQLiteDataBaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE " + Table_professionnels + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, nom TEXT, prenom TEXT, type TEXT , adresse TEXT , mail TEXT , telephone TEXT )");
        db.execSQL("CREATE TABLE " + Table_rdv + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, date TEXT, heure TEXT, id_professionnels INT,id_visiteurs INT)  ");


    }


    public void onUpgrade(SQLiteDatabase db , int oldVersion , int newVersion) {

        db.execSQL("Drop table if exists " + Table_professionnels);
        onCreate(db);
        db.execSQL("Drop table if exists " +Table_rdv);
        onCreate(db);

    }

    public void insertData_pro(String nom , String prenom,String type, String adresse ,String mail, String numero){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COL_2,nom);
        cv.put(COL_3,prenom);
        cv.put(COL_4,type);
        cv.put(COL_5,adresse);
        cv.put(COL_6,mail);
        db.insert ( Table_professionnels, null, cv);
        db.close();

    }
    public void insertData_rdv(String date , String heure, int professionnel ){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COL_20,date);
        cv.put(COL_30,heure);
        cv.put(COL_40,professionnel);

        db.insert (Table_rdv, null, cv);
        db.close();

    }
    public Cursor getAllData() {
        SQLiteDatabase db =this.getReadableDatabase();
        Cursor result = db.rawQuery("select * from "+Table_professionnels, null);
        return result;
    }
    public Cursor getAllDataplanning() {
        SQLiteDatabase db =this.getReadableDatabase();
        Cursor resultA= db.rawQuery(" select * from "+ Table_rdv, null);
        return resultA;
    }

}