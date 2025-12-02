package com.example.studentmanagement

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rvStudents: RecyclerView
    private lateinit var adapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvStudents = findViewById(R.id.rv_students)

        // Cài đặt Adapter, lấy dữ liệu từ StudentStore
        adapter = StudentAdapter(StudentStore.students) { selectedStudent ->
            // Sự kiện click: Mở màn hình Chi tiết
            val intent = Intent(this, StudentDetailActivity::class.java)
            // Truyền ID của sinh viên sang Activity kia để biết đang bấm vào ai
            intent.putExtra("student_id", selectedStudent.id)
            startActivity(intent)
        }

        rvStudents.layoutManager = LinearLayoutManager(this)
        rvStudents.adapter = adapter
    }

    // Cập nhật lại danh sách khi quay lại từ màn hình Thêm hoặc Chi tiết
    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged()
    }

    // Tạo Menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    // Xử lý chọn Menu
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.menu_add) {
            // Mở màn hình Thêm sinh viên
            startActivity(Intent(this, AddStudentActivity::class.java))
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}