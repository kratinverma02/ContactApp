package com.example.contactapp.ui.screen.nav

import kotlinx.serialization.Serializable

sealed class Routes{

    @Serializable
    object Home

    @Serializable
    data class AddContact(
        val name: String?=null,
        val phoneNumber: String?=null,
        val email: String?=null,
        val id: Int?=null
    )
}