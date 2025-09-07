package com.example.contactsapp.di.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.contactsapp.di.domain.model.Contact
import com.example.contactsapp.di.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactsViewModel @Inject constructor(
    private val getContactsUseCase: GetContactsUseCase,
    private val getContactUseCase: GetContactUseCase,
    private val insertContactUseCase: InsertContactUseCase,
    private val updateContactUseCase: UpdateContactUseCase,
    private val deleteContactUseCase: DeleteContactUseCase
) : ViewModel() {


    private val _contacts = MutableStateFlow<List<Contact>>(emptyList())
    val contacts: StateFlow<List<Contact>> = _contacts.asStateFlow()


    init {
        viewModelScope.launch {
            getContactsUseCase().collect { list ->
                _contacts.value = list
            }
        }
    }


    fun add(contact: Contact) = viewModelScope.launch { insertContactUseCase(contact) }
    fun edit(contact: Contact) = viewModelScope.launch { updateContactUseCase(contact) }
    fun remove(id: String) = viewModelScope.launch { deleteContactUseCase(id) }


    suspend fun getById(id: String): Contact? = getContactUseCase(id)
}