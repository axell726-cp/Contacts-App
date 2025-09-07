package com.example.contactsapp.di

import android.content.Context
import com.example.contactsapp.di.data.local.AppDatabase
import com.example.contactsapp.di.data.local.ContactDao
import com.example.contactsapp.di.data.repository.ContactsRepositoryImpl
import com.example.contactsapp.di.domain.repository.ContactsRepository
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(context, AppDatabase::class.java, "contacts_db").build()
    }


    @Provides
    fun provideContactDao(db: AppDatabase): ContactDao = db.contactDao()


    @Provides
    @Singleton
    fun provideContactsRepository(dao: ContactDao): ContactsRepository = ContactsRepositoryImpl(dao)
}