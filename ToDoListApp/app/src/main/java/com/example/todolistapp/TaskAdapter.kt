package com.example.todolistapp
import android.widget.ImageView
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import android.content.Intent
import android.app.AlertDialog
class TaskAdapter(
    private val context: Context,
    private val list: List<Task>,
    private val onDeleteClick: (Task) -> Unit
) : BaseAdapter() {

    override fun getCount(): Int = list.size
    override fun getItem(position: Int): Any = list[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_task, parent, false)

        val title = view.findViewById<TextView>(R.id.tvTitle)
        val desc = view.findViewById<TextView>(R.id.tvDescription)
        val date = view.findViewById<TextView>(R.id.tvDueDate)
        val status = view.findViewById<TextView>(R.id.tvStatus)

        val updateButton = view.findViewById<ImageView>(R.id.updateButton)
        val deleteButton = view.findViewById<ImageView>(R.id.deleteButton)

        val task = list[position]
        title.text = task.title
        desc.text = task.description
        date.text = "Deadline: ${task.duedate}"
        status.text = "Status: ${task.status}"

        // Klik item untuk edit
        updateButton.setOnClickListener {
            val intent = Intent(context, EditTaskActivity::class.java)
            intent.putExtra("TASK_ID", task.id)
            intent.putExtra("TASK_TITLE", task.title)
            intent.putExtra("TASK_DESC", task.description)
            intent.putExtra("TASK_DUE", task.duedate)
            intent.putExtra("TASK_STATUS", task.status)
            context.startActivity(intent)
        }
        // Klik item untuk DELET

        deleteButton.setOnClickListener {
            // 1. Tampilkan Dialog Konfirmasi Hapus
            AlertDialog.Builder(context)
                .setTitle("Hapus Tugas")
                .setMessage("Apakah Anda yakin ingin menghapus tugas '${task.title}'?")
                .setPositiveButton("Hapus") { dialog, which ->
                    // 2. Panggil callback: Mengirim event hapus kembali ke Activity
                    onDeleteClick(task)
                }
                .setNegativeButton("Batal", null)
                .show()
        }


        return view
    }

}
