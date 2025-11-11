package com.example.shualeduri

import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

import com.example.shualeduri.CartActivity
import com.example.shualeduri.MyCartActivity

class ProductActivity : AppCompatActivity() {


    private val productPrice = 120.0
    private val oldProductPrice = 149.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        val ivCartIcon: ImageView = findViewById(R.id.ivCartIcon)
        val tvCurrentPrice: TextView = findViewById(R.id.tvCurrentPrice)
        val tvOldPrice: TextView = findViewById(R.id.tvOldPrice)
        val btnAddProductToCart: Button = findViewById(R.id.btnAddProductToCart)
        val btnCall: ImageButton = findViewById(R.id.btnCall)
        val btnHome: ImageButton = findViewById(R.id.btnHome)


        tvCurrentPrice.text = "${productPrice.toInt()}$"
        tvOldPrice.apply {
            text = "${oldProductPrice.toInt()}$"
            paintFlags = paintFlags or Paint.STRIKE_THRU_TEXT_FLAG // ტექსტის გადახაზვა
        }

        btnAddProductToCart.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)
            intent.putExtra("PRODUCT_PRICE", productPrice)
            intent.putExtra("PRODUCT_NAME", "Oil") // პროდუქტის სახელიც გადავცეთ
            startActivity(intent)
        }


        ivCartIcon.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)
            startActivity(intent)
        }

        btnCall.setOnClickListener {

        }


        btnHome.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)

            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}