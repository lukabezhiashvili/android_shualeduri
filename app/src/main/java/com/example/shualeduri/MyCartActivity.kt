package com.example.shualeduri

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MyCartActivity : AppCompatActivity() {

    private lateinit var tvProductName: TextView
    private lateinit var tvProductPrice: TextView
    private lateinit var tvItemQuantity: TextView
    private lateinit var tvSubtotalItems: TextView
    private lateinit var tvTotalAmount: TextView
    private lateinit var btnAddItem: ImageView
    private lateinit var btnRemoveItem: ImageView
    private lateinit var btnDeleteItem: ImageView
    private lateinit var btnPlaceOrder: Button
    private lateinit var btnBack: ImageView

    private var productBasePrice: Double = 0.0
    private var currentQuantity: Int = 1
    private var productName: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)


        tvProductName = findViewById(R.id.product_name)
        tvProductPrice = findViewById(R.id.product_price)
        tvItemQuantity = findViewById(R.id.item_quantity)
        tvSubtotalItems = findViewById(R.id.subtotal_items)
        tvTotalAmount = findViewById(R.id.total_amount)
        btnAddItem = findViewById(R.id.btn_add_item)
        btnRemoveItem = findViewById(R.id.btn_remove_item)
        btnDeleteItem = findViewById(R.id.btn_delete_item)
        btnPlaceOrder = findViewById(R.id.btn_place_order)
        btnBack = findViewById(R.id.btn_back)



        productBasePrice = intent.getDoubleExtra("PRODUCT_PRICE", 0.0)
        productName = intent.getStringExtra("PRODUCT_NAME") ?: "Product"


        tvProductName.text = productName
        tvProductPrice.text = "${productBasePrice.toInt()}$"
        tvItemQuantity.text = currentQuantity.toString()


        updateCartTotal()


        btnAddItem.setOnClickListener {
            currentQuantity++
            tvItemQuantity.text = currentQuantity.toString()
            updateCartTotal()
        }

        btnRemoveItem.setOnClickListener {
            if (currentQuantity > 1) {
                currentQuantity--
                tvItemQuantity.text = currentQuantity.toString()
                updateCartTotal()
            }
        }

        btnDeleteItem.setOnClickListener {
            currentQuantity = 0
            tvItemQuantity.text = currentQuantity.toString()
            updateCartTotal()
        }



        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, PaymentSuccessActivity::class.java)
            startActivity(intent)

        }

        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun updateCartTotal() {
        val total = productBasePrice * currentQuantity
        tvTotalAmount.text = "${total.toInt()} $"
        tvSubtotalItems.text = "Subtotal ($currentQuantity items)"
    }
}