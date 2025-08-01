package com.example.contactapp

import androidx.room.Database
import androidx.room.RoomDatabase
@Database(entities =[Contacts::class], version = 1)
abstract class ContactsDB :RoomDatabase(){
    abstract fun getContactDao():ContactDao
}