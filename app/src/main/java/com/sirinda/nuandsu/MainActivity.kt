package com.sirinda.nuandsu

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerProduct)
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_product, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {

            R.id.menu_add -> {
                Toast.makeText(this, "เพิ่มสินค้า", Toast.LENGTH_SHORT).show()
            }

            R.id.menu_product -> {
                val products = listOf(
                    "สินค้า 1 มาม่าต้มยำ",
                    "สินค้า 2 มาม่าไข่กุ้ง",
                    "สินค้า 3 มาม่าไข่เค้ม",
                    "สินค้า 4 มาม่าแกงเขียวหวาน",
                    "สินค้า 5 มาม่าหม้อไฟ"
                )
                recyclerView.adapter = ProductAdapter(products)
            }

            R.id.menu_exit -> {
                finish()
            }
        }
        return true
    }
}
