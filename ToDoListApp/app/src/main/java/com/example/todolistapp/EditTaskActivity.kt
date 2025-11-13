package com.example.todolistapp

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.todolistapp.databinding.ActivityEditTaskBinding
import java.util.Calendar

class EditTaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditTaskBinding
    private lateinit var dbHelper: DatabaseHelper
    private var taskId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)

        // Ambil data yang dikirim dari MainActivity
        taskId = intent.getIntExtra("TASK_ID", 0)
        val title = intent.getStringExtra("TASK_TITLE")
        val desc = intent.getStringExtra("TASK_DESC")
        val due = intent.getStringExtra("TASK_DUE")
        val status = intent.getStringExtra("TASK_STATUS")

        // Tampilkan data lama
        binding.etEditTitle.setText(title)
        binding.etEditDescription.setText(desc)
        binding.etEditDueDate.setText(due)

        // Setup spinner status
        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.status_array,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerEditStatus.adapter = adapter

        val pos = adapter.getPosition(status)
        binding.spinnerEditStatus.setSelection(pos)

        // DatePicker
        binding.etEditDueDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)
            val datePicker = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val dateText = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    binding.etEditDueDate.setText(dateText)
                },
                year, month, day
            )
            datePicker.show()
        }

        // Tombol update
        binding.btnUpdate.setOnClickListener {
            val updatedTask = Task(
                id = taskId,
                title = binding.etEditTitle.text.toString(),
                description = binding.etEditDescription.text.toString(),
                duedate = binding.etEditDueDate.text.toString(),
                status = binding.spinnerEditStatus.selectedItem.toString()
            )
            dbHelper.updateTask(updatedTask)
            Toast.makeText(this, "Tugas berhasil diperbarui!", Toast.LENGTH_SHORT).show()
            finish()
        }

        // Tombol delete
        binding.btnDelete.setOnClickListener {
            dbHelper.deleteTask(taskId)
            Toast.makeText(this, "Tugas berhasil dihapus!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
