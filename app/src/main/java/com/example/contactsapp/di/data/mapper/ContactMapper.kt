package com.example.contactsapp.di.data.mapper

import com.example.contactsapp.di.data.local.ContactEntity
import com.example.contactsapp.di.domain.model.Contact

object ContactMapper {
    fun fromEntity(e: ContactEntity): Contact =
        Contact(id = e.id, name = e.name, phone = e.phone, email = e.email)


    fun toEntity(d: Contact): ContactEntity =
        ContactEntity(id = d.id, name = d.name, phone = d.phone, email = d.email)
}