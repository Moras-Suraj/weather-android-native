package com.moras.featureweather.presentation.utils

import android.icu.text.SimpleDateFormat

import java.util.Date
import java.util.Locale

class Utility {
    companion object {

        fun getCurrentDateTime(): String {
            val sdf = SimpleDateFormat("EEEE, dd MMM yyyy, hh:mm a", Locale.getDefault())
            return sdf.format(Date())
        }
    }
}
