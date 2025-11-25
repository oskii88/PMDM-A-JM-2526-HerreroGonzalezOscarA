package com.example.herrerogonzalezoscar_examennoviembre_a

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val enviar = findViewById<Button>(R.id.button)
        val usuario = findViewById<EditText>(R.id.usuario)
        val contra = findViewById<EditText>(R.id.contrasena)

        enviar.setOnClickListener {
            val usuarioprocesado = usuario.text.toString()
            val contrasena_procesada = contra.text.toString()
            enviardatos(usuarioprocesado,contrasena_procesada)
        }


    }
    private fun enviardatos(mensaje: String , mensaje2 : String  ){
        val intent = Intent("com.oscar.herrero.MOSTRAR_MENSAJE")
        intent.putExtra("usuario",mensaje)
        intent.putExtra("contras",mensaje2)
        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, "No se encontró ninguna app para recibir este mensaje", Toast.LENGTH_SHORT).show()
        }





    }
}