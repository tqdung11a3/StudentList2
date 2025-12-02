package com.example.studentmanager

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class StudentDetailActivity : AppCompatActivity() {

    private lateinit var edtId: EditText
    private lateinit var edtName: EditText
    private lateinit var edtPhone: EditText
    private lateinit var edtAddress: EditText
    private lateinit var btnUpdate: Button
    private lateinit var btnBack: Button

    private var studentIndex: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_detail)

        supportActionBar?.title = "Thông tin sinh viên"

        edtId = findViewById(R.id.edtId)
        edtName = findViewById(R.id.edtName)
        edtPhone = findViewById(R.id.edtPhone)
        edtAddress = findViewById(R.id.edtAddress)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnBack = findViewById(R.id.btnBack)

        // Lấy vị trí sinh viên trong danh sách
        studentIndex = intent.getIntExtra("index", -1)
        if (studentIndex != -1) {
            val student = StudentStore.students[studentIndex]
            edtId.setText(student.id)
            edtName.setText(student.name)
            edtPhone.setText(student.phone)
            edtAddress.setText(student.address)
        }

        // Cập nhật thông tin
        btnUpdate.setOnClickListener {
            if (studentIndex != -1) {
                val student = StudentStore.students[studentIndex]
                student.id = edtId.text.toString().trim()
                student.name = edtName.text.toString().trim()
                student.phone = edtPhone.text.toString().trim()
                student.address = edtAddress.text.toString().trim()
                finish()
            }
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
