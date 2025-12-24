package com.punyapat.a5_punyapat

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var productAdapter: ProductAdapter
    private lateinit var productList: List<Product>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // เตรียมข้อมูลสินค้า
        productList = listOf(
            Product(1, "โทรศัพท์มือถือ Samsung", 15990.00, android.R.drawable.ic_menu_camera),
            Product(2, "แล็ปท็อป Asus", 25990.00, android.R.drawable.ic_menu_gallery),
            Product(3, "หูฟังบลูทูธ", 1290.00, android.R.drawable.ic_menu_call),
            Product(4, "เมาส์ไร้สาย Logitech", 790.00, android.R.drawable.ic_menu_compass),
            Product(5, "คีย์บอร์ดเกมมิ่ง", 2490.00, android.R.drawable.ic_menu_edit),
            Product(6, "เว็บแคม HD", 1590.00, android.R.drawable.ic_menu_view),
            Product(7, "ลำโพงบลูทูธ", 990.00, android.R.drawable.ic_menu_slideshow)
        )

        // ตั้งค่า RecyclerView
        recyclerView = findViewById(R.id.recyclerViewProducts)
        recyclerView.layoutManager = LinearLayoutManager(this)
        productAdapter = ProductAdapter(productList)
        recyclerView.adapter = productAdapter
    }
}