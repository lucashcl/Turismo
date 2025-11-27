package br.lucashcl.turismo.dependencies

import br.lucashcl.turismo.ui.screens.auth.login.LoginScreenViewmodel
import br.lucashcl.turismo.ui.screens.auth.recoverPassword.RecoverPasswordScreenViewmodel
import br.lucashcl.turismo.ui.screens.auth.register.RegisterScreenViewmodel
import br.lucashcl.turismo.ui.screens.location.LocationScreenViewmodel
import br.lucashcl.turismo.ui.screens.map.MapScreenViewmodel
import br.lucashcl.turismo.ui.screens.plan.PlanScreenViewmodel
import br.lucashcl.turismo.ui.screens.timeline.TimelineScreenViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewmodelsModule = module {
    viewModelOf(::LoginScreenViewmodel)
    viewModelOf(::RegisterScreenViewmodel)
    viewModelOf(::RecoverPasswordScreenViewmodel)
    viewModelOf(::PlanScreenViewmodel)
    viewModelOf(::TimelineScreenViewModel)
    viewModelOf(::MapScreenViewmodel)
    viewModelOf(::LocationScreenViewmodel)
}