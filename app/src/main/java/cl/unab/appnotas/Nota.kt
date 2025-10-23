package cl.unab.appnotas

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabla_notas")
data class Nota(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val contenido: String
)
