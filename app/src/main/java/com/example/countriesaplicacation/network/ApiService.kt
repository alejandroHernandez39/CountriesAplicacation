package com.example.countriesaplicacation.network

import com.example.countriesaplicacation.model.Country
import retrofit2.http.GET
import retrofit2.Call
import retrofit2.http.Query

interface ApiService {

    @GET("all")
    fun getAllCountries(
        @Query("fields") fields: String = "name,flags"
    ): Call<List<Country>>
}