package com.example.studentmanagement

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class StudentDetailActivity : AppCompatActivity() {

    private var currentStudent: Student? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_detail)

        title = "Chi Tiết Sinh Viên"

        val etId = findViewById<EditText>(R.id.et_detail_id)
        val etName = findViewById<EditText>(R.id.et_detail_name)
        val etPhone = findViewById<EditText>(R.id.et_detail_phone)
        val etAddress = findViewById<EditText>(R.id.et_detail_address)
        val btnUpdate = findViewById<Button>(R.id.btn_update)

        // Lấy ID được truyền sang từ MainActivity
        val studentId = intent.getStringExtra("student_id")

        // Tìm sinh viên trong Store dựa vào ID
        currentStudent = StudentStore.students.find { it.id == studentId }

        // Hiển thị thông tin lên màn hình
        currentStudent?.let {
            etId.setText(it.id)
            etName.setText(it.name)
            etPhone.setText(it.phone)
            etAddress.setText(it.address)
        }

        btnUpdate.setOnClickListener {
            if (currentStudent != null) {
                // Cập nhật dữ liệu trong Store
                currentStudent?.name = etName.text.toString()
                currentStudent?.phone = etPhone.text.toString()
                currentStudent?.address = etAddress.text.toString()

                Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show()
                finish() // Quay về danh sách
            }
        }
    }
}