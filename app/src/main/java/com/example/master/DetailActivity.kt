package com.example.master

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val item = intent.getParcelableExtra<Item>("ITEM")

        findViewById<TextView>(R.id.txtTitle).text = item?.name
        findViewById<TextView>(R.id.txtDescription).text = item?.description
    }
}
