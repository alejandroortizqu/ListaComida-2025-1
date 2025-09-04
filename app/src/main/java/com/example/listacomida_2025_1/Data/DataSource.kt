package com.example.listacomida_2025_1.Data

import com.example.listacomida_2025_1.Model.Platillo
import com.example.listacomida_2025_1.R

class DataSource {

    fun loadPlatillos (): List<Platillo>{
        return listOf<Platillo>(
            Platillo(R.string.desayuno, R.drawable.desayuno,R.string.costoDesayuno),
        Platillo(R.string.hamburguer, R.drawable.hamburger,R.string.costoHamburger),
        Platillo(R.string.pizza, R.drawable.pizza,R.string.costoPizza),
        Platillo(R.string.postre, R.drawable.postre,R.string.costoPostre),
        Platillo(R.string.pozole, R.drawable.pozole,R.string.costoPozole),
        Platillo(R.string.tacos, R.drawable.tacos,R.string.costoTacos),
        )
    }
}