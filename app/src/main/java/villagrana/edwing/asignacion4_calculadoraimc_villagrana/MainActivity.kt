package villagrana.edwing.asignacion4_calculadoraimc_villagrana

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etWeight: EditText = findViewById(R.id.etWeight)
        val etHeight: EditText = findViewById(R.id.etHeight)

        val btnCalcular: Button = findViewById(R.id.btnCalcular)

        val tvImc: TextView = findViewById(R.id.tvImc)
        val tvRango: TextView = findViewById(R.id.tvRango)

        btnCalcular.setOnClickListener {
            var weight = etWeight.text.toString().toDoubleOrNull()
            var height = etHeight.text.toString().toDoubleOrNull()

            if (verificarCampos(weight, height)){
                var imc = calcularImc(etWeight.toString().toDouble(), etHeight.toString().toDouble())
                var categoria = asignarCategoria(imc)

                tvImc.setText(imc.toString())
                tvRango.setText(categoria)
            } else{
                AlertDialog.Builder(this)
                    .setTitle("Campos vacíos")
                    .setMessage("Debe llenar todos los campos")
                    .setPositiveButton("Aceptar", null)
                    .show()
            }
        }

    }

    fun verificarCampos(weight: Double?, height: Double?): Boolean{
        if (weight == null){
            return false
        }
        if (height == null){
            return false
        }
        return true
    }

    fun calcularImc(weight: Double, height: Double): Double{
        var imc = weight / (height * height)
        return  imc
    }

    fun asignarCategoria(imc: Double): String{
        return when (imc) {
            in 0.0..18.4 -> "Bajo peso"
            in 18.5..24.9 -> "Normal"
            in 25.0..29.9 -> "Sobrepeso"
            in 30.0..34.9 -> "Obesidad grado 1"
            in 35.0..39.9 -> "Obesidad grado 2"
            else -> "Obesidad grado 3"
        }
    }
}