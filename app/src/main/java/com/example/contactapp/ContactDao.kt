package com.example.contactapp

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao

interface ContactDao {
    @Insert
    fun insertContact(contact:Contacts)
    @Query("SELECT * FROM myContacts")
    fun getAllContacts():List<Contacts>
    @Update
    fun updateContact(contact: Contacts)
}