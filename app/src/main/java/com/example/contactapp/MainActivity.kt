package com.example.contactapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    lateinit var floatingActionButton: FloatingActionButton
    lateinit var recyclerView: RecyclerView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        floatingActionButton=findViewById(R.id.floatingActionButton)
        recyclerView=findViewById(R.id.rec)

        val room=Room.databaseBuilder(this,ContactsDB::class.java,"my_rdb").allowMainThreadQueries().build()
        val list=room.getContactDao().getAllContacts()

        recyclerView.layoutManager=LinearLayoutManager(this)

        recyclerView.adapter=DataAdapter(this,list)
        recyclerView=findViewById(R.id.rec)


        floatingActionButton.setOnClickListener{
            val intent=Intent(this,AddContact::class.java)
            startActivity(intent)
        }




    }
}