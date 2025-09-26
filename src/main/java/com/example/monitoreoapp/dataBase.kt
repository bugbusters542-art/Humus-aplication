package com.example.monitoreoapp

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AgroDatabaseHelper(context: Context) : SQLiteOpenHelper(
    context, DATABASE_NAME, null, DATABASE_VERSION
) {
    companion object {
        private const val DATABASE_NAME = "agropecuario.db"
        private const val DATABASE_VERSION = 1
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE productores (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL,
                telefono TEXT
            )
            """
        )
        db.execSQL(
            """
            CREATE TABLE cultivos (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                productor_id INTEGER,
                tipo TEXT,
                hectareas REAL,
                FOREIGN KEY(productor_id) REFERENCES productores(id)
            )
            """
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS cultivos")
        db.execSQL("DROP TABLE IF EXISTS productores")
        onCreate(db)
    }
}