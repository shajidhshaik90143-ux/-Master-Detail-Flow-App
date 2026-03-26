package com.example.master

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val items = listOf(
            Item("Android", "Android is a mobile operating system."),
            Item("Kotlin", "Kotlin is a modern Android language."),
            Item("RecyclerView", "RecyclerView displays scrollable lists."),
            Item("Intent", "Intent is used for navigation.")
        )

        recyclerView.adapter = ItemAdapter(items) { selectedItem ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("ITEM", selectedItem)
            startActivity(intent)
        }
    }
}
