package com.example.ejemplosqlite

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AdminSQLite (context: Context, bdName: String, version: Int): SQLiteOpenHelper(context, bdName,null, version){
    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL("create table alumnos(matricula TEXT,nombre TEXT)")
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {

    }


}