package com.example.room

import android.app.Application
import androidx.room.Room
class RoomApp: Application() {
    // Marcamos como volatile para asegurar que el valor es siempre el mismo
    @Volatile
    private var INSTANCE: AgendaDataBase? = null
    fun getDatabase(): AgendaDataBase {
        // Si la instancia ya existe, la devolvemos
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                applicationContext,
                AgendaDataBase::class.java,
                "agenda_database" // Nombre del archivo de la DB
            ).build()
            INSTANCE = instance
            // Devolvemos la instancia
            instance
        }
    }
}
