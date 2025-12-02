package com.example.countriesaplicacation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.countriesaplicacation.R
import com.example.countriesaplicacation.model.Country

class CountryAdapter(
    private val countries: List<Country>
) : RecyclerView.Adapter<CountryAdapter.CountryViewHolder>() {

    class CountryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgFlag: ImageView = view.findViewById(R.id.imgFlag)
        val txtName: TextView = view.findViewById(R.id.txtName)
        val txtCapital: TextView = view.findViewById(R.id.txtCapital)
        val txtRegion: TextView = view.findViewById(R.id.txtRegion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CountryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_country, parent, false)
        return CountryViewHolder(view)
    }

    override fun getItemCount(): Int = countries.size

    override fun onBindViewHolder(holder: CountryViewHolder, position: Int) {
        val country = countries[position]

        holder.txtName.text = country.name?.common ?: "Sin nombre"

        holder.imgFlag.load(country.flags?.png ?: "")
    }
}
