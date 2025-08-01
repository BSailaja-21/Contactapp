package com.example.contactapp

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import org.w3c.dom.Text



class DataAdapter(val context:MainActivity,val list: List<Contacts>) :RecyclerView.Adapter<DataAdapter.ViewHolder>() {
    class ViewHolder(itemView: View):RecyclerView.ViewHolder(itemView) {

        val textView:TextView=itemView.findViewById(R.id.b1)
        val textView1:TextView=itemView.findViewById(R.id.b2)
        val edit:ImageView=itemView.findViewById(R.id.edit)
        val delete:ImageView=itemView.findViewById(R.id.delete)


    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.row,parent,false))
    }

    override fun getItemCount(): Int {
        return list.size

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.textView.setText(list[position].name)
        holder.textView1.setText(list[position].name)
        holder.edit.setOnClickListener{
            val intent = Intent(context,Edit::class.java)

            intent.putExtra("name",list[position].name)
            intent.putExtra("number",list[position].number)


            context.startActivity(intent)

        }
        holder.delete.setOnClickListener {

        }
        }
    }

