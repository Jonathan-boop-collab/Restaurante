package com.example.restaurante

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val precioPastel = 12000
    private val precioCazuela = 10000

    private val formatoCL = NumberFormat.getCurrencyInstance(Locale("es", "CL")).apply {
        maximumFractionDigits = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPastel: EditText = findViewById(R.id.etCantidadPastel)
        val etCazuela: EditText = findViewById(R.id.etCantidadCazuela)
        val tvSubPastel: TextView = findViewById(R.id.tvSubtotalPastel)
        val tvSubCazuela: TextView = findViewById(R.id.tvSubtotalCazuela)
        val tvSinPropina: TextView = findViewById(R.id.tvTotalSinPropina)
        val tvPropina: TextView = findViewById(R.id.tvMontoPropina)
        val tvFinal: TextView = findViewById(R.id.tvTotalFinal)
        val switchPropina: Switch = findViewById(R.id.switchPropina)

        fun actualizar() {
            val cantPastel = etPastel.text.toString().toIntOrNull() ?: 0
            val cantCazuela = etCazuela.text.toString().toIntOrNull() ?: 0

            val subPastel = cantPastel * precioPastel
            val subCazuela = cantCazuela * precioCazuela
            val totalSinPropina = subPastel + subCazuela

            val montoPropina = if (switchPropina.isChecked) (totalSinPropina * 0.10).toInt() else 0
            val totalFinal = totalSinPropina + montoPropina

            tvSubPastel.text = "Subtotal: ${formatoCL.format(subPastel)}"
            tvSubCazuela.text = "Subtotal: ${formatoCL.format(subCazuela)}"
            tvSinPropina.text = "Total sin propina: ${formatoCL.format(totalSinPropina)}"
            tvPropina.text = "Propina (10%): ${formatoCL.format(montoPropina)}"
            tvFinal.text = "Total final: ${formatoCL.format(totalFinal)}"
        }

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { actualizar() }
            override fun afterTextChanged(s: Editable?) {}
        }
        etPastel.addTextChangedListener(watcher)
        etCazuela.addTextChangedListener(watcher)

        switchPropina.setOnCheckedChangeListener { _, _ -> actualizar() }
        actualizar()
    }
}