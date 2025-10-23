package cl.unab.appnotas

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NotaDao {

    @Insert
    suspend fun insertarNota(nota: Nota)

    @Query("SELECT * FROM tabla_notas ORDER BY id DESC LIMIT 1")
    suspend fun obtenerUltimaNota(): Nota?
}