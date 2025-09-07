package com.example.contactsapp.di.domain.repository

import com.example.contactsapp.di.domain.model.Contact
import kotlinx.coroutines.flow.Flow

interface ContactsRepository {
    fun getAll(): Flow<List<Contact>>
    suspend fun getById(id: String): Contact?
    suspend fun insert(contact: Contact)
    suspend fun update(contact: Contact)
    suspend fun delete(id: String)
}