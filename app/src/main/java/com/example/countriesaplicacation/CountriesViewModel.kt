package com.example.countriesaplicacation

import androidx.lifecycle.*
import com.example.countriesaplicacation.model.Country
import com.example.countriesaplicacation.network.RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CountriesViewModel: ViewModel() {

    private val _countries = MutableLiveData<List<Country>>()
    val countries: LiveData<List<Country>> get() = _countries

    fun loadCountries() {
        RetrofitInstance.api.getAllCountries().enqueue(object : Callback<List<Country>> {
            override fun onResponse(
                call: Call<List<Country>>,
                response: Response<List<Country>>
            ) {
                if (response.isSuccessful) {
                    _countries.value = response.body()
                } else {
                    _countries.value = emptyList()
                }
            }

            override fun onFailure(call: Call<List<Country>>, t: Throwable) {
                t.printStackTrace()
                _countries.value = emptyList()
            }
        })
    }
}
