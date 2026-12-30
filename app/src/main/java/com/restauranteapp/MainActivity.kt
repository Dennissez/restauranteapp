package com.restauranteapp

import android.os.Bundle
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doOnTextChanged
import com.restauranteapp.modelo.CuentaMesa
import com.restauranteapp.modelo.ItemMenu
import com.restauranteapp.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Cuenta de la mesa 1 y los dos platillos, que parten con cantidad 0
    private val cuentaMesa = CuentaMesa(1)
    private val pastel = ItemMesa(ItemMenu("Pastel de Choclo", "12000"), 0)
    private val cazuela = ItemMesa(ItemMenu("Cazuela", "10000"), 0)

    // Formato de pesos chilenos
    private val formatoPesos: NumberFormat =
        NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        cuentaMesa.agregarItem(pastel)
        cuentaMesa.agregarItem(cazuela)

        // Recupera los controles de la pantalla
        val edtCantidadPastel = findViewById<EditText>(R.id.edtCantidadPastel)
        val edtCantidadCazuela = findViewById<EditText>(R.id.edtCantidadCazuela)
        val switchPropina = findViewById<Switch>(R.id.switchPropina)

        // Evento TextChanged: cambia la cantidad (vacio cuenta como 0)
        edtCantidadPastel.doOnTextChanged { cantidad, _, _, _ ->
            pastel.cantidad = cantidad.toString().toIntOrNull() ?: 0
            actualizarMontos()
        }
        edtCantidadCazuela.doOnTextChanged { cantidad, _, _, _ ->
            cazuela.cantidad = cantidad.toString().toIntOrNull() ?: 0
            actualizarMontos()
        }

        // Evento CheckedChange: incluye o quita la propina
        switchPropina.setOnCheckedChangeListener { _, activado ->
            cuentaMesa.aceptaPropina = activado
            actualizarMontos()
        }

        actualizarMontos()
    }

    // Muestra en pantalla los montos que calculan las clases
    private fun actualizarMontos() {
        mostrarMonto(R.id.txtSubtotalPastel, pastel.calcularSubtotal())
        mostrarMonto(R.id.txtSubtotalCazuela, cazuela.calcularSubtotal())
        mostrarMonto(R.id.txtMontoComida, cuentaMesa.calcularTotalSinPropina())
        mostrarMonto(R.id.txtMontoPropina, cuentaMesa.calcularPropina())
        mostrarMonto(R.id.txtMontoTotal, cuentaMesa.calcularTotalConPropina())
    }

    // Escribe un monto con formato de pesos en el TextView indicado
    private fun mostrarMonto(idVista: Int, monto: Int) {
        findViewById<TextView>(idVista).text = formatoPesos.format(monto)
    }
}