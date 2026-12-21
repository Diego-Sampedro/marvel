package edu.iesam.marvelapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import edu.iesam.marvelapp.core.cache.AppCacheTTL
import edu.iesam.marvelapp.core.domain.ErrorApp
import edu.iesam.marvelapp.core.serialization.GsonJsonSerializer
import edu.iesam.marvelapp.core.time.LocalAppTime
import edu.iesam.marvelapp.features.superheroes.data.SuperHeroDataRepository
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiRemoteDataSource
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroeUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.presentation.SuperHeroListViewModel
import edu.iesam.marvelapp.features.superheroes.presentation.adapter.SuperHeroAdapter

class MainActivity : AppCompatActivity() {

    private  val viewModel: SuperHeroListViewModel by viewModels{
        SuperHeroListViewModel.factory(
            GetSuperHeroeUseCase(
                SuperHeroDataRepository(
                    SuperHeroXmlLocalDataSource(
                        this,
                        GsonJsonSerializer.create(),
                        AppCacheTTL(this, LocalAppTime())
                    ),
                    SuperHeroApiRemoteDataSource()
                )

            )
        )
    }

    private val adapterSuperhero = SuperHeroAdapter()
    private lateinit var rvSuperHeroes: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.d("MainActivity", "OnCreate")
        initObserver()
        initView()
        viewModel.loadSuperHeroes()


    }

    private fun initObserver(){
        viewModel.uiSatate.observe(this) { uiSatate ->
            Log.d("MainActivity",uiSatate.isloading.toString())
            bind(uiSatate)
        }
    }

    private fun initView() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // RecyclerView
        rvSuperHeroes = findViewById<RecyclerView>(R.id.superheroe_list)
        rvSuperHeroes.layoutManager = LinearLayoutManager(this)
        rvSuperHeroes.adapter = adapterSuperhero
    }

    private fun bind(uiSatate: SuperHeroListViewModel.UiSatate){

        renderLoading(uiSatate.isloading)
        renderError(uiSatate.error)
        uiSatate.superHeroes?.let { superHeroes ->
            if (superHeroes.isEmpty()){
                renderEmptySuperHeroList()
            } else {
                renderSuperHeroList(superHeroes)
            }
        }
    }

    private fun renderLoading(isLoading: Boolean){

    }

    private fun renderError(errorApp: ErrorApp?){
        errorApp?.let {
            when(it){
                ErrorApp.Internet -> TODO()
                ErrorApp.LocalData -> TODO()
                ErrorApp.RemoteData -> TODO()
                ErrorApp.Unknown -> TODO()

            }
        }
    }

    private fun renderEmptySuperHeroList(){

    }

    private fun renderSuperHeroList(superHero: List<SuperHero>){
        this.adapterSuperhero.submitList(superHero)
    }
}