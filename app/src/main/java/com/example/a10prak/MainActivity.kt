package com.example.a10prak

import android.os.Bundle
import android.widget.Adapter
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val movieList = mutableListOf("терминатор", "Титаник", "Матрица")
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editTextMovie = findViewById<EditText>(R.id.editText_movie)
        val buttonAdd = findViewById<Button>(R.id.button_add)
        val listViewMovies = findViewById<ListView>(R.id.listView_movies)
        val buttonClear = findViewById<Button>(R.id.button_clear)
        val buttonSort = findViewById<Button>(R.id.button_sort)
        val buttonInfo = findViewById<Button>(R.id.button_info)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, movieList)
        listViewMovies.adapter = adapter

        buttonAdd.setOnClickListener {
            val name = editTextMovie.text.toString().trim()
            if(name.isNotEmpty()){
                movieList.add(name)
                adapter.notifyDataSetChanged()
                editTextMovie.text.clear()
            }else{
                Toast.makeText(this, "Введите название фильма!", Toast.LENGTH_SHORT).show()
            }
        }

        listViewMovies.setOnItemLongClickListener { _, _, position, _ ->
            val filmName = movieList[position]
            movieList.removeAt(position)
            adapter.notifyDataSetChanged()
            Toast.makeText(this, "Фильм удален: $filmName", Toast.LENGTH_SHORT).show()
            true
        }

        buttonClear.setOnClickListener {
            movieList.clear()
            adapter.notifyDataSetChanged()
        }

        buttonSort.setOnClickListener {
            movieList.sort()
            adapter.notifyDataSetChanged()
        }

        buttonInfo.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("О приложении")
                .setMessage("Автор: Артем Москвитин. Приложение - список фильмов")
                    .setPositiveButton("ОК", null)
                    .show()
        }
    }
}