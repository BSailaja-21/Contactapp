package com.example.contactapp

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName="myContacts")

data class Contacts(
    @PrimaryKey
    val number: Long,
    @ColumnInfo(name="name_of_Contact")
    val name:String
)
