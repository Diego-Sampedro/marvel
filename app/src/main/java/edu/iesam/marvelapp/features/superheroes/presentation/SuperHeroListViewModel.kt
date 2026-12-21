package edu.iesam.marvelapp.features.superheroes.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import edu.iesam.marvelapp.core.domain.ErrorApp
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroeUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SuperHeroListViewModel(private val getSuperHeroeUseCase: GetSuperHeroeUseCase) : ViewModel() {

    private val _uiSatate = MutableLiveData<UiSatate>()
    val uiSatate : LiveData<UiSatate> = _uiSatate

    fun loadSuperHeroes(){

        Log.d("@dev-thread","Main:1")

        viewModelScope.launch {
            delay(2000)
            //1. Mostramos el loading.
            _uiSatate.value = UiSatate(isloading = true)

            //2. Mostramos datos.
            val resultadoSuperHeroes = getSuperHeroeUseCase.invoke()

            _uiSatate.value = UiSatate(
                superHeroes = resultadoSuperHeroes.getOrNull(),
                error = resultadoSuperHeroes.exceptionOrNull() as ErrorApp?
            )

            Log.d("@dev-thread","Thread:2")
        }
        Log.d("@dev-thread","Main:2")
    }

    data class UiSatate(
        val isloading: Boolean = false,
        val error: ErrorApp? = null,
        val superHeroes: List<SuperHero>? = null,
        val superHero: SuperHero? = null
    )

    companion object{

        fun factory(getSuperHeroeUseCase: GetSuperHeroeUseCase) = viewModelFactory {
            initializer { SuperHeroListViewModel(getSuperHeroeUseCase) }
        }
    }

}