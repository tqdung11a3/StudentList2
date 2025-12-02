package com.example.studentmanager

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var lvStudents: ListView
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Activity đầu tiên chỉ chứa ListView
        lvStudents = findViewById(R.id.lvStudents)

        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            buildDisplayList()
        )
        lvStudents.adapter = adapter

        // Nhấn vào 1 sinh viên -> mở màn hình chi tiết
        lvStudents.onItemClickListener =
            AdapterView.OnItemClickListener { _, _, position, _ ->
                val intent = Intent(this, StudentDetailActivity::class.java)
                intent.putExtra("index", position)
                startActivity(intent)
            }
    }

    // Khi quay lại từ màn hình thêm / sửa -> cập nhật lại danh sách
    override fun onResume() {
        super.onResume()
        adapter.clear()
        adapter.addAll(buildDisplayList())
        adapter.notifyDataSetChanged()
    }

    // Danh sách hiển thị "MSSV - Họ tên"
    private fun buildDisplayList(): List<String> {
        return StudentStore.students.map { "${it.id} - ${it.name}" }
    }

    // Option menu: nút thêm sinh viên
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_add -> {
                startActivity(Intent(this, AddStudentActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
