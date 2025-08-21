package com.silvacorporation_apps.app_moviles_c2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val nombre = findViewById<TextInputEditText>(R.id.txtNombre)
        val correo = findViewById<TextInputEditText>(R.id.txtCorreo)
        val password = findViewById<TextInputEditText>(R.id.txtPassword)
        val generoMasculino = findViewById<RadioButton>(R.id.rbMasculino)
        val generoFemenino = findViewById<RadioButton>(R.id.rbFemenino)
        val chkTerminos = findViewById<MaterialCheckBox>(R.id.chkTerminos)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)
        val btnIrProducto = findViewById<Button>(R.id.btnIrProducto)

        btnRegistrar.setOnClickListener {
            val nombreStr = nombre.text?.toString().orEmpty()
            val correoStr = correo.text?.toString().orEmpty()
            val passwordStr = password.text?.toString().orEmpty()
            val genero = when {
                generoMasculino.isChecked -> "Masculino"
                generoFemenino.isChecked -> "Femenino"
                else -> "No especificado"
            }

            if (nombreStr.isBlank() || correoStr.isBlank() || passwordStr.isBlank()) {
                Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            if (!chkTerminos.isChecked) {
                Toast.makeText(
                    this,
                    "Debe aceptar los términos y condiciones",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            Toast.makeText(
                this,
                "Registro:\nNombre: $nombreStr\nCorreo: $correoStr\nContraseña: $passwordStr\nGénero: $genero",
                Toast.LENGTH_LONG
            ).show()
        }

        btnIrProducto.setOnClickListener {
            startActivity(Intent(this, ProductoActivity::class.java))
        }
    }
}