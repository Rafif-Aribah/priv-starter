package com.example.priv_starter.data

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

class ApiRepository(private val api: ApiService) {
    suspend fun posts() = api.posts()
    suspend fun post(id: Int) = api.post(id)
}

val dataModule = module { singleOf(::ApiRepository) }