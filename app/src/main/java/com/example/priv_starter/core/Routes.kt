package com.example.priv_starter.core

sealed class Route(val path: String) {
    data object Home : Route("home")
    data object Profile : Route("profile")
    data object Wallet : Route("wallet")
    data object Insight : Route("insight")
    data object Detail : Route("detail/{id}") {
        const val ARG_ID = "id"
        fun create(id: Int) = "detail/$id"
    }
}