package com.example.roomrecyclerviewk

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = AppDatabase.getDatabase(this)

        recyclerView = findViewById(R.id.companies_list)
        recyclerView.layoutManager = LinearLayoutManager(this)

        if (db.resultsDao().getCount() == 0) {
            db.resultsDao().insertAll(TestData.russianCompanies2020)
        }

        updateList()

        val deleteButton = findViewById<Button>(R.id.delete)
        val toDeleteEdit = findViewById<EditText>(R.id.toDelete)

        deleteButton.setOnClickListener {
            val substring = toDeleteEdit.text.toString()
            if (substring.isNotEmpty()) {
                db.resultsDao().deleteBySubstring(substring)
                updateList()
            }
        }

        val statisticsButton = findViewById<Button>(R.id.statistics)
        statisticsButton.setOnClickListener {
            val intent = Intent(this, StatActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        updateList()
    }

    private fun updateList() {
        val companies = db.resultsDao().getAll()
        recyclerView.adapter = ResultAdapter(companies)
    }
}
