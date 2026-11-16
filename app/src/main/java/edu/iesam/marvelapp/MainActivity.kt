package edu.iesam.marvelapp

import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import edu.iesam.marvelapp.core.cache.AppCacheTTL
import edu.iesam.marvelapp.core.serialization.GsonJsonSerializer
import edu.iesam.marvelapp.core.serialization.KotlinJsonSerializer
import edu.iesam.marvelapp.core.time.LocalAppTime
import edu.iesam.marvelapp.features.superheroes.data.SuperHeroDataRepository
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroeUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.presentation.SuperHeroListViewModel

class MainActivity : AppCompatActivity() {

    private  val viewModel: SuperHeroListViewModel by viewModels{
        SuperHeroListViewModel.factory(
            GetSuperHeroeUseCase(
                SuperHeroDataRepository(
                    SuperHeroXmlLocalDataSource(
                        this,
                        GsonJsonSerializer.create(),
                        AppCacheTTL(this, LocalAppTime())
                    )
                )
            )
        )
    }

    /**
     * Ciclo de vida: Paso 1 OnCreate
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        Log.d("MainActivity", "OnCreate")

        initObserver()

        viewModel.loadSuperHeroes()
    }

    private fun initObserver(){
        viewModel.uiSatate.observe(this) { uiSatate ->
            Log.d("MainActivity",uiSatate.isloading.toString())
            bind(uiSatate)
        }
    }

    /**
     * se recoge la información del viewModel.
     */
    private fun bind(uiSatate: SuperHeroListViewModel.UiSatate){

        /** Comprobar los estados de la vista **/

        if (uiSatate.isloading){
            //show loading
        } else {
            //hide loading
        }

        if (uiSatate.hasError){
            //show error view
        } else {
            //hide error view
        }

        uiSatate.superHeroes?.let { superHeroes ->
            if (superHeroes.isEmpty()){
                //muestro pantalla de listado vacío
            } else {
                renderUi(superHeroes.first())
            }
        }
    }

    private fun renderUi(superHero: SuperHero){
        val superHeroLayout = findViewById<ConstraintLayout>(R.id.superhero_layout)

        val labelSuperHero = superHeroLayout.findViewById<TextView>(R.id.superheroe_name)
        labelSuperHero.text = superHero.name

        val labelSlugSuperHero = superHeroLayout.findViewById<TextView>(R.id.superheroe_slug)
        labelSlugSuperHero.text = superHero.slug
    }
}