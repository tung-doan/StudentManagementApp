package com.example.studentmanagement

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class AddStudentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_student)

        title = "Thêm Sinh Viên"

        val etId = findViewById<EditText>(R.id.et_add_id)
        val etName = findViewById<EditText>(R.id.et_add_name)
        val etPhone = findViewById<EditText>(R.id.et_add_phone)
        val etAddress = findViewById<EditText>(R.id.et_add_address)
        val btnSave = findViewById<Button>(R.id.btn_save_new)

        btnSave.setOnClickListener {
            val id = etId.text.toString()
            val name = etName.text.toString()
            val phone = etPhone.text.toString()
            val address = etAddress.text.toString()

            if (id.isEmpty() || name.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập MSSV và Tên", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Thêm vào danh sách chung
            val newStudent = Student(id, name, phone, address)
            StudentStore.students.add(newStudent)

            Toast.makeText(this, "Đã thêm thành công", Toast.LENGTH_SHORT).show()
            finish() // Đóng Activity để quay về danh sách
        }
    }
}