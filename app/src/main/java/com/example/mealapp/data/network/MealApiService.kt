package com.example.mealapp.data.network

import com.example.mealapp.data.model.CategoriesResponse
import retrofit2.http.GET

interface MealApiService {
    @GET("api/json/v1/1/categories.php")
    suspend fun getCategories(): CategoriesResponse
}
