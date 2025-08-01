package com.example.contactapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room

class Edit : AppCompatActivity() {
    lateinit var nameEdit: EditText
    lateinit var numberEditText: EditText
    lateinit var sbutton: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_edit)
        nameEdit = findViewById(R.id.edit_text)
        numberEditText = findViewById(R.id.edit_text2)
        sbutton = findViewById(R.id.btn)
        val room: ContactsDB = Room.databaseBuilder(this,ContactsDB::class.java,"my_database")
            .allowMainThreadQueries()
            .build()


        sbutton.setOnClickListener {
            val name = intent.extras?.getString("name")
            val number = intent.extras?.getString("number")

            nameEdit.setText(name)
            numberEditText.setText(number.toString())

            sbutton.setOnClickListener {
                room.getContactDao().updateContact(
                    Contacts(numberEditText.text.toString().toLong(),nameEdit.text.toString())
                )
                Toast.makeText(this,"Data updated",Toast.LENGTH_LONG).show()

                        }
                    }
                }
            }

