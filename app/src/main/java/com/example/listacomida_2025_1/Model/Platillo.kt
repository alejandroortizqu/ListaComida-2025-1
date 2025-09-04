package com.example.listacomida_2025_1.Model

import android.health.connect.MedicalResourceId
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Platillo(
    @StringRes val stringResourceId: Int,
    @DrawableRes  val drawableResourceId: Int,
    @StringRes val costoId: Int

)
