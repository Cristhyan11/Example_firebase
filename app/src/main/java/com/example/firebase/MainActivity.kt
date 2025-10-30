package com.example.firebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import com.example.firebase.ui.theme.ComposeFirebaseAppTheme
import com.example.firebase.ui.theme.FormularioEstudiante
import com.google.firebase.database.FirebaseDatabase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ComposeFirebaseAppTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    FormularioEstudiante { nombre, nota ->
                        guardarEnFirebase(nombre, nota)
                    }
                }
            }
        }
    }

    private fun guardarEnFirebase(nombre: String, nota: String) {
        val database = FirebaseDatabase.getInstance()
        val referencia = database.getReference("estudiantes")

        val nuevoEstudiante = mapOf(
            "nombre" to nombre,
            "nota" to nota
        )

        referencia.push().setValue(nuevoEstudiante)
    }
}

