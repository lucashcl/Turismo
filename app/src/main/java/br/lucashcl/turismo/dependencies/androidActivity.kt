package br.lucashcl.turismo.dependencies

import androidx.activity.ComponentActivity
import org.koin.core.KoinApplication
import org.koin.dsl.module

fun KoinApplication.androidActivity(activity: ComponentActivity) {
    koin.loadModules(
        listOf(
            module { single<ComponentActivity> { activity } }
        )
    )
}