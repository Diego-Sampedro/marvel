package edu.iesam.marvelapp.features.superheroes.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroeUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero

class SuperHeroListViewModel(private val getSuperHeroeUseCase: GetSuperHeroeUseCase) : ViewModel() {

    private val _uiSatate = MutableLiveData<UiSatate>()
    val uiSatate : LiveData<UiSatate> = _uiSatate

    fun loadSuperHeroes(){
        //1. Mostramos el loading.
        _uiSatate.value = UiSatate(isloading = true)

        //2. Mostramos datos.
        _uiSatate.value = UiSatate(superHeroes=getSuperHeroeUseCase.invoke())
    }

    data class UiSatate(
        val isloading: Boolean = false,
        val hasError: Boolean = false,
        val superHeroes: List<SuperHero>? = null,
        val superHero: SuperHero? = null
    )

    companion object{

        fun factory(getSuperHeroeUseCase: GetSuperHeroeUseCase) = viewModelFactory {
            initializer { SuperHeroListViewModel(getSuperHeroeUseCase) }
        }
    }

}