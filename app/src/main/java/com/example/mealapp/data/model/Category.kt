package com.example.mealapp.data.model

import com.google.gson.annotations.SerializedName

data class Category(
    @SerializedName("idCategory")
    val id: String,
    @SerializedName("strCategory")
    val name: String,
    @SerializedName("strCategoryThumb")
    val thumbnailUrl: String,
    @SerializedName("strCategoryDescription")
    val description: String
)

data class CategoriesResponse(
    @SerializedName("categories")
    val categories: List<Category>
)
