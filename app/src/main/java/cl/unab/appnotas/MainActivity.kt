package cl.unab.appnotas

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import cl.unab.appnotas.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val notasViewModel: NotasViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.d("CICLO_VIDA", "onCreate ejecutado")



        // Observa los cambios en la nota desde el ViewModel
        notasViewModel.notaLiveData.observe(this, Observer { texto ->
            if (binding.etNota.text.toString() != texto) {
                binding.etNota.setText(texto)
            }
        })

        // Cargar la última nota de Room
        notasViewModel.cargarUltimaNota { notaGuardada ->
            runOnUiThread {
                binding.etNota.setText(notaGuardada)
            }
        }

        // Restaurar nota si existe en memoria temporal
        savedInstanceState?.getString("nota_guardada")?.let {
            binding.etNota.setText(it)
        }

        // Botón guardar
        binding.btnGuardar.setOnClickListener {
            val texto = binding.etNota.text.toString()
            if (texto.isNotBlank()) {
                notasViewModel.guardarNota(texto)
                Toast.makeText(this, "Nota guardada con éxito", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No puedes guardar una nota vacía", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        val textoActual = binding.etNota.text.toString()
        outState.putString("nota_guardada", textoActual)
        Log.d("CICLO_VIDA", "onSaveInstanceState ejecutado")
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        val notaRecuperada = savedInstanceState.getString("nota_guardada")
        notaRecuperada?.let {
            binding.etNota.setText(it)
        }
        Log.d("CICLO_VIDA", "onRestoreInstanceState ejecutado")
    }

    override fun onPause() {
        super.onPause()
        Log.d("CICLO_VIDA", "onPause ejecutado")

        val texto = binding.etNota.text.toString()
        notasViewModel.guardarNota(texto)
    }

    override fun onResume() {
        super.onResume()
        Log.d("CICLO_VIDA", "onResume ejecutado")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("CICLO_VIDA", "onDestroy ejecutado")
    }
}
