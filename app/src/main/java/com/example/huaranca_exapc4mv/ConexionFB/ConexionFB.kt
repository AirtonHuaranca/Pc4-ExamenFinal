package com.example.huaranca_exapc4mv.ConexionFB

import com.example.huaranca_exapc4mv.ModeloDT.Funciones
import com.example.huaranca_exapc4mv.ModeloDT.Peliculas
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class ConexionFB {
    //Definir modelo Json - RealTime
    private val dbPeliculas = FirebaseDatabase
        .getInstance().reference.child("Peliculas")
    private val dbFunciones = FirebaseDatabase
        .getInstance().reference.child("Funciones")

    //funcion para guardar datos
    //GUARADAR ESTUDIANTE
    fun guardarPelicula(
        peliculas: Peliculas, completado: (String?) -> Unit
    ) {
        val clave = dbPeliculas.push().key
        if (clave != null) {
            peliculas.key = clave
            dbPeliculas.child(clave).setValue(peliculas).addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    completado(clave)
                }
            }
        } else {
            completado(null)
        }
    }

    //GUARDAR MATRICULA
    fun guardarFunciones(funciones: Funciones,
                          completado: (Boolean?) -> Unit) {
        val clave = dbPeliculas.push().key
        if (clave != null) {
            funciones.key = clave
            dbFunciones.child(clave).setValue(funciones)
                .addOnCompleteListener { tarea ->
                    if (tarea.isSuccessful) {
                        completado(true)
                    }
                }
        } else {
            completado(false)
        }
    }

    //Funcion para leer datos
    //Leer matriculas
    fun  listarFunciones(resultado:(List<Funciones>)-> Unit){
        dbFunciones.addListenerForSingleValueEvent(
            object : ValueEventListener{
                override fun onDataChange(p0: DataSnapshot) {
                    val lista = p0.children.mapNotNull {
                        it.getValue(Funciones::class.java)
                    }
                    resultado(lista)
                }

                override fun onCancelled(p0: DatabaseError) {
                    resultado(emptyList())
                }

            }
        )
    }

    //Leer matriculas
    fun  listarPeliculas(resultado:(List<Peliculas>)-> Unit){
        dbPeliculas.addListenerForSingleValueEvent(
            object : ValueEventListener{
                override fun onDataChange(p0: DataSnapshot) {
                    val lista = p0.children.mapNotNull {
                        it.getValue(Peliculas::class.java)
                    }
                    resultado(lista)
                }
                override fun onCancelled(p0: DatabaseError) {
                    resultado(emptyList())
                }

            }
        )
    }

    //leer Estudiantes
    fun obtenerPeliculasClave(clave: String,resultado:(Peliculas?) -> Unit){
        dbPeliculas.child(clave).addListenerForSingleValueEvent(
            object : ValueEventListener{
                override fun onDataChange(p0: DataSnapshot) {
                    val peliculas=p0.getValue(Peliculas::class.java)
                    peliculas?.key=p0.key
                    resultado(peliculas)
                }
                override fun onCancelled(p0: DatabaseError) {
                    resultado(null)
                }

            }
        )
    }
    fun obtenerFuncionesClave(clave: String,resultado:(Funciones?) -> Unit){
        dbFunciones.child(clave).addListenerForSingleValueEvent(
            object : ValueEventListener{
                override fun onDataChange(p0: DataSnapshot) {
                    val funciones=p0.getValue(Funciones::class.java)
                    funciones?.key=p0.key
                    resultado(funciones)
                }
                override fun onCancelled(p0: DatabaseError) {
                    resultado(null)
                }

            }
        )
    }
}