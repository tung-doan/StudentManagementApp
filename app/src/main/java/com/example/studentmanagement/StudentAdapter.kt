package com.example.studentmanagement

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.studentmanagement.Student
import com.example.studentmanagement.R

class StudentAdapter(
    private val students: ArrayList<Student>,
    private val onDelete: (Student) -> Unit, // Callback khi nhấn nút Xóa
    private val onItemClick: (Student) -> Unit // Callback khi nhấn vào item
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    // View Holder
    inner class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.tv_name)
        val idTextView: TextView = itemView.findViewById(R.id.tv_id)
        val deleteButton: ImageButton = itemView.findViewById(R.id.btn_delete)

        fun bind(student: Student) {
            nameTextView.text = student.name
            idTextView.text = student.id

            // Xử lý sự kiện Xóa
            deleteButton.setOnClickListener {
                onDelete(student)
            }

            // Xử lý sự kiện Nhấn vào Item
            itemView.setOnClickListener {
                onItemClick(student)
            }
        }
    }

    // Khởi tạo ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    // Gán dữ liệu vào ViewHolder
    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        holder.bind(students[position])
    }

    // Trả về số lượng phần tử
    override fun getItemCount(): Int = students.size
}