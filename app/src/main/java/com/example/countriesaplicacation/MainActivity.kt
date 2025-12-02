package com.example.countriesaplicacation

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.countriesaplicacation.R
import com.example.countriesaplicacation.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: CountriesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerCountries.layoutManager = LinearLayoutManager(this)

        viewModel.countries.observe(this) { list ->
            binding.recyclerCountries.adapter = CountryAdapter(list)
        }

        viewModel.loadCountries()
    }
}