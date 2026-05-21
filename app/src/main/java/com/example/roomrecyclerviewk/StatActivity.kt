package com.example.roomrecyclerviewk

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class StatActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stat)

        val db = AppDatabase.getDatabase(this)
        val dao = db.resultsDao()

        findViewById<TextView>(R.id.money).text = dao.getTotalCapitalization().toString()
        findViewById<TextView>(R.id.good).text = dao.getCountAboveAverage().toString()
        findViewById<TextView>(R.id.english).text = dao.getEnglishCount().toString()
        findViewById<TextView>(R.id.best).text = (dao.getMaxCapitalizationName() ?: "")
        findViewById<TextView>(R.id.longest).text = (dao.getLongestName() ?: "")
    }
}
