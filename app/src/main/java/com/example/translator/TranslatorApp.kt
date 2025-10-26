package com.example.translator

import android.app.Application
import com.example.translator.di.DaggerApplicationComponent

class TranslatorApp : Application() {
    val component by lazy {
        DaggerApplicationComponent.factory().create(this)
    }
}