package com.example.todolistapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.todolistapp.databinding.ActivityMainBinding
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)

        // Tombol tambah tugas
        binding.btnAdd.setOnClickListener {
            val intent = Intent(this, AddTaskActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun loadData() {
        val list = dbHelper.getAllTasks()

        val adapter = TaskAdapter(
            context = this,
            list = list,
            onDeleteClick = { taskToDelete ->
                dbHelper.deleteTask(taskToDelete.id)
                Toast.makeText(this@MainActivity, "Tugas berhasil dihapus!", Toast.LENGTH_SHORT).show()
                loadData()
            }
        )

        binding.listViewTasks.adapter = adapter
    }
}
