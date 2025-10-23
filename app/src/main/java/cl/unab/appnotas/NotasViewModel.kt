package cl.unab.appnotas

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class NotasViewModel(application: Application) : AndroidViewModel(application) {

    private val notaDao = NotasDatabase.obtenerBaseDatos(application).notaDao()

    // LiveData que guarda el contenido actual de la nota
    private val _notaLiveData = MutableLiveData<String>()
    val notaLiveData: LiveData<String> get() = _notaLiveData


    var notaActual: String = ""

    // Guardar nota en la base de datos
    fun guardarNota(contenido: String) {
        viewModelScope.launch {
            notaDao.insertarNota(Nota(contenido = contenido))
        }
        notaActual = contenido
    }

    // Recuperar la última nota guardada
    fun cargarUltimaNota(onResultado: (String) -> Unit) {
        viewModelScope.launch {
            val nota = notaDao.obtenerUltimaNota()
            onResultado(nota?.contenido ?: "")
        }
    }
}