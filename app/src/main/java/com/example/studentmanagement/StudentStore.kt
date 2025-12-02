package com.example.studentmanagement

object StudentStore {
    // Đây là danh sách dùng chung cho toàn bộ ứng dụng
    val students = ArrayList<Student>()

    init {
        // Thêm dữ liệu mẫu
        students.add(Student("2020001", "Nguyễn Văn A", "0901234567", "Hà Nội"))
        students.add(Student("2020002", "Trần Thị B", "0912345678", "Hồ Chí Minh"))
    }
}