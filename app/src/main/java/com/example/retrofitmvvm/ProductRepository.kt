package com.example.retrofitmvvm

import retrofit2.Call


class ProductRepository {


    fun getProducts(): Call<List<Product>> {
        return ApiClient.api.getProducts()
    }

}