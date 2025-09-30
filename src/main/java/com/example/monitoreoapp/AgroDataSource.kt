package com.example.monitoreoapp

import android.content.Context
import android.database.Cursor
import android.content.ContentValues // Necesario para insertar datos

// =================================================================
// MODELOS DE DATOS (data class)
// Estas representan una fila de tus tablas en Kotlin.
// =================================================================

data class Productor(
    val id: Long,
    val nombre: String,
    val telefono: String
)

data class Cultivo(
    val id: Long,
    val productorId: Long,
    val tipo: String,
    val hectareas: Double
)

// =================================================================
// CLASE DATA SOURCE (No es data class, contiene lógica de DB)
// =================================================================

class AgroDataSource(context: Context) {

    // Usamos el Helper que ya tienes para obtener la conexión a la DB
    private val dbHelper = AgroDatabaseHelper(context)

    /**
     * Obtiene todos los productores de la tabla 'productores'.
     */
    fun getAllProductores(): List<Productor> {
        val db = dbHelper.readableDatabase
        val productores = mutableListOf<Productor>()

        // La consulta SQL
        val cursor = db.rawQuery("SELECT id, nombre, telefono FROM productores", null)

        cursor.use {
            // Recorre el cursor y crea objetos Productor
            while (it.moveToNext()) {
                val productor = Productor(
                    id = it.getLong(it.getColumnIndexOrThrow("id")),
                    nombre = it.getString(it.getColumnIndexOrThrow("nombre")),
                    telefono = it.getString(it.getColumnIndexOrThrow("telefono"))
                )
                productores.add(productor)
            }
        }
        return productores
    }

    /**
     * Inserta un nuevo productor en la base de datos.
     */
    fun insertProductor(nombre: String, telefono: String): Long {
        val db = dbHelper.writableDatabase

        // Usamos ContentValues para manejar la inserción
        val values = ContentValues().apply {
            put("nombre", nombre)
            put("telefono", telefono)
        }

        // Retorna el ID de la nueva fila (o -1 si falla)
        return db.insert("productores", null, values)
    }

    // NOTA: Puedes añadir más funciones aquí (ej. para obtener cultivos)
}
