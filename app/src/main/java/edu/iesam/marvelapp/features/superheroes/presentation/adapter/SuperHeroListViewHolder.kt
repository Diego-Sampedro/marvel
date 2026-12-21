package edu.iesam.marvelapp.features.superheroes.presentation.adapter

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import edu.iesam.marvelapp.R
import edu.iesam.marvelapp.core.extension.loadUrl
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero

class SuperHeroListViewHolder (private val view: View): RecyclerView.ViewHolder(view) {

    fun bind(superHero: SuperHero){
        view.findViewById<TextView>(R.id.superheroe_name).text = superHero.name
        view.findViewById<TextView>(R.id.superheroe_slug).text = superHero.slug
        view.findViewById<TextView>(R.id.superheroe_occupation).text = superHero.occupation
        view.findViewById<ImageView>(R.id.superheroe_image).loadUrl(superHero.urlImage)
    }

}