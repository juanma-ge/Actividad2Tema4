package com.alberti.actividad2tema4.Pantallas

import android.content.Context
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.alberti.actividad2tema4.ItemTienda
import com.alberti.actividad2tema4.listaTiendas

@Composable
fun PantallaLista(context: Context) {
    LazyColumn {
        items(listaTiendas) { tienda ->
            ItemTienda(tienda = tienda, context = context)
        }
    }
}