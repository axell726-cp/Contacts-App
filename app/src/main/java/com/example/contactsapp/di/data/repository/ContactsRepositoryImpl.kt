package com.example.contactsapp.di.data.repository

import com.example.contactsapp.di.data.local.ContactDao
import com.example.contactsapp.di.data.mapper.ContactMapper
import com.example.contactsapp.di.domain.model.Contact
import com.example.contactsapp.di.domain.repository.ContactsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ContactsRepositoryImpl(private val dao: ContactDao) : ContactsRepository {
    override fun getAll(): Flow<List<Contact>> = dao.getAll().map { list ->
        list.map { ContactMapper.fromEntity(it) }
    }


    override suspend fun getById(id: String): Contact? = dao.getById(id)?.let { ContactMapper.fromEntity(it) }


    override suspend fun insert(contact: Contact) {
        dao.insert(ContactMapper.toEntity(contact))
    }


    override suspend fun update(contact: Contact) = dao.update(ContactMapper.toEntity(contact))


    override suspend fun delete(id: String) = dao.delete(id)
}