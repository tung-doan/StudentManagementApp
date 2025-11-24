package com.example.studentmanagement

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var etStudentId: EditText
    private lateinit var etStudentName: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnUpdate: Button
    private lateinit var rvStudents: RecyclerView

    private lateinit var adapter: StudentAdapter
    private val studentList = ArrayList<Student>()
    private var selectedStudentId: String? = null // Biến lưu MSSV đang được chọn để Update

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ánh xạ View
        etStudentId = findViewById(R.id.et_student_id)
        etStudentName = findViewById(R.id.et_student_name)
        btnAdd = findViewById(R.id.btn_add)
        btnUpdate = findViewById(R.id.btn_update)
        rvStudents = findViewById(R.id.rv_students)

        // Khởi tạo dữ liệu mẫu
        if (studentList.isEmpty()) {
            studentList.add(Student("20200001", "Nguyễn Văn A"))
            studentList.add(Student("20200002", "Trần Thị B"))
            studentList.add(Student("20200003", "Lê Văn C"))
            studentList.add(Student("20200004", "Phạm Thị D"))
            studentList.add(Student("20200005", "Hoàng Văn E"))
            studentList.add(Student("20200006", "Vũ Thị F"))
            studentList.add(Student("20200007", "Đặng Văn G"))
            studentList.add(Student("20200008", "Bùi Thị H"))
            studentList.add(Student("20200009", "Hồ Văn I"))
        }

        // Cài đặt RecyclerView
        adapter = StudentAdapter(
            students = studentList,
            onDelete = { student -> deleteStudent(student) },
            onItemClick = { student -> selectStudent(student) }
        )
        rvStudents.adapter = adapter
        rvStudents.layoutManager = LinearLayoutManager(this)

        // Xử lý sự kiện Add
        btnAdd.setOnClickListener {
            addStudent()
        }

        // Xử lý sự kiện Update
        btnUpdate.setOnClickListener {
            updateStudent()
        }
    }

    // 1. Thêm Sinh viên (ADD)
    private fun addStudent() {
        val id = etStudentId.text.toString().trim()
        val name = etStudentName.text.toString().trim()

        if (id.isEmpty() || name.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ MSSV và Họ tên.", Toast.LENGTH_SHORT).show()
            return
        }

        // Kiểm tra trùng MSSV
        if (studentList.any { it.id == id }) {
            Toast.makeText(this, "MSSV đã tồn tại trong danh sách.", Toast.LENGTH_SHORT).show()
            return
        }

        val newStudent = Student(id, name)
        studentList.add(newStudent)
        adapter.notifyItemInserted(studentList.size - 1)

        // Xóa nội dung EditText sau khi thêm
        etStudentId.setText("")
        etStudentName.setText("")
        etStudentId.requestFocus()
        Toast.makeText(this, "Đã thêm sinh viên ${name}", Toast.LENGTH_SHORT).show()
    }

    // 2. Chọn Sinh viên (Select for Update)
    private fun selectStudent(student: Student) {
        // Hiển thị thông tin lên EditTexts
        etStudentId.setText(student.id)
        etStudentName.setText(student.name)

        // Lưu MSSV để biết sinh viên nào đang được chọn để cập nhật
        selectedStudentId = student.id

        // **Lưu ý:** Khóa không cho sửa MSSV khi đang ở chế độ Update
        etStudentId.isEnabled = false
        Toast.makeText(this, "Đã chọn ${student.name}. Nhấn Update để lưu thay đổi.", Toast.LENGTH_SHORT).show()
    }

    // 3. Cập nhật Sinh viên (UPDATE)
    private fun updateStudent() {
        val newName = etStudentName.text.toString().trim()
        val currentId = selectedStudentId // Lấy MSSV của sinh viên đang được chọn

        if (currentId == null) {
            Toast.makeText(this, "Vui lòng chọn một sinh viên để cập nhật.", Toast.LENGTH_SHORT).show()
            return
        }

        if (newName.isEmpty()) {
            Toast.makeText(this, "Họ tên không được để trống.", Toast.LENGTH_SHORT).show()
            return
        }

        // Tìm và cập nhật sinh viên trong danh sách
        val index = studentList.indexOfFirst { it.id == currentId }
        if (index != -1) {
            studentList[index].name = newName // Cập nhật tên
            adapter.notifyItemChanged(index)
            Toast.makeText(this, "Đã cập nhật thông tin sinh viên ${currentId}.", Toast.LENGTH_SHORT).show()
        }

        // Reset trạng thái sau khi Update
        resetUpdateState()
    }

    // 4. Xóa Sinh viên (DELETE)
    private fun deleteStudent(student: Student) {
        val index = studentList.indexOf(student)
        if (index != -1) {
            studentList.removeAt(index)
            adapter.notifyItemRemoved(index)
            Toast.makeText(this, "Đã xóa sinh viên ${student.name}.", Toast.LENGTH_SHORT).show()

            // Nếu sinh viên đang được chọn bị xóa, reset trạng thái
            if (student.id == selectedStudentId) {
                resetUpdateState()
            }
        }
    }

    // Hàm reset trạng thái input
    private fun resetUpdateState() {
        selectedStudentId = null
        etStudentId.setText("")
        etStudentName.setText("")
        etStudentId.isEnabled = true // Mở khóa MSSV để nhập mới
        etStudentId.requestFocus()
    }
}