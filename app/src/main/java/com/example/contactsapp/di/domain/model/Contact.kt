package com.example.contactsapp.di.domain.model

data class Contact(
    val id: String = java.util.UUID.randomUUID().toString(),
    val name: String,
    val phone: String,
    val email: String? = null
)
