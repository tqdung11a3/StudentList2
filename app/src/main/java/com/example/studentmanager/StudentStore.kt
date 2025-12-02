// app/src/main/java/com/example/studentmanager/StudentStore.kt
package com.example.studentmanager

// Mỗi sinh viên: MSSV, Họ tên, SĐT, Địa chỉ
data class Student(
    var id: String,
    var name: String,
    var phone: String,
    var address: String
)

// Danh sách sinh viên dùng chung
object StudentStore {
    val students: MutableList<Student> = mutableListOf(
        Student("SV001", "Nguyễn Văn A", "0123456789", "Hà Nội"),
        Student("SV002", "Trần Thị B", "0987654321", "Hồ Chí Minh")
    )
}
