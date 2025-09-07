package com.example.contactsapp.di.domain.usecase

import com.example.contactsapp.di.domain.model.Contact
import com.example.contactsapp.di.domain.repository.ContactsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetContactsUseCase @Inject constructor(
    private val repo: ContactsRepository
) {
    operator fun invoke(): Flow<List<Contact>> = repo.getAll()
}

class GetContactUseCase @Inject constructor(
    private val repo: ContactsRepository
) {
    suspend operator fun invoke(id: String): Contact? = repo.getById(id)
}

class InsertContactUseCase @Inject constructor(
    private val repo: ContactsRepository
) {
    suspend operator fun invoke(contact: Contact) = repo.insert(contact)
}

class UpdateContactUseCase @Inject constructor(
    private val repo: ContactsRepository
) {
    suspend operator fun invoke(contact: Contact) = repo.update(contact)
}

class DeleteContactUseCase @Inject constructor(
    private val repo: ContactsRepository
) {
    suspend operator fun invoke(id: String) = repo.delete(id)
}
