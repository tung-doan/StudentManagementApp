package com.example.studentmanagement
import java.io.Serializable

data class Student(
    val id: String,       // MSSV (Không đổi)
    var name: String,     // Họ tên
    var phone: String,    // Số điện thoại
    var address: String   // Địa chỉ
) : Serializable