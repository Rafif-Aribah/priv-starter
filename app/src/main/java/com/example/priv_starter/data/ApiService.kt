package com.example.priv_starter.data

import retrofit2.http.GET
import retrofit2.http.Path

data class Post(val id: Int, val title: String, val body: String)

interface ApiService {
    @GET("posts") suspend fun posts(): List<Post>
    @GET("posts/{id}") suspend fun post(@Path("id") id: Int): Post
}