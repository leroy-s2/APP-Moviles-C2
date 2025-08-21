package com.silvacorporation_apps.app_moviles_c2

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class ProductoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_producto)

        val nombreProducto = findViewById<EditText>(R.id.txtNombreProducto)
        val precioProducto = findViewById<EditText>(R.id.txtPrecioProducto)
        val spinnerCategoria = findViewById<Spinner>(R.id.spinnerCategoria)
        val checkDisponible = findViewById<CheckBox>(R.id.chkDisponible)
        val btnGuardar = findViewById<MaterialButton>(R.id.btnGuardarProducto)

        val categorias = arrayOf("Electrónica", "Ropa", "Alimentos", "Hogar")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categorias)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategoria.adapter = adapter

        btnGuardar.setOnClickListener {
            val nombre = nombreProducto.text.toString()
            val precio = precioProducto.text.toString()
            val categoria = spinnerCategoria.selectedItem.toString()
            val disponible = if (checkDisponible.isChecked) "Sí" else "No"

            Toast.makeText(
                this,
                "Producto: $nombre, Precio: $precio, Cat: $categoria, Disponible: $disponible",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}