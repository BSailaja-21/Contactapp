package com.example.contactapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room

class AddContact : AppCompatActivity() {
    lateinit var savebtn:Button
    lateinit var nameEdit:EditText
    lateinit var numberEdit:EditText

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_contact)
        savebtn=findViewById(R.id.btn)
        nameEdit=findViewById(R.id.edit_text)
        numberEdit=findViewById(R.id.edit_text2)

        val room = Room.databaseBuilder(this,ContactsDB::class.java,"my_database")
            .allowMainThreadQueries()
            .build()
        savebtn.setOnClickListener{
            val name= nameEdit.text.toString()
            val number= numberEdit.text.toString()

            val contact = Contacts(number.toLong(),name)

            room.getContactDao().insertContact(contact)
            Toast.makeText(this,"Contact Saved",Toast.LENGTH_SHORT).show()
            finish()
        }

    }
}