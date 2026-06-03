package com.example.sokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) {v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // extract the product name and the cost
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost", 0)

        // find the name and cost Textviews
        val txtName : TextView = findViewById(R.id.txtProductName)
        val txtCost : TextView = findViewById(R.id.txtProductCost)

        // update the TextViews
        txtName.text = name
        txtCost.text = "Ksh $cost"

        // find the pay button
        val btnPay : Button = findViewById(R.id.pay)

        // find the phone from the EditText
        val edtPhone : EditText = findViewById(R.id.phone)

        // set the listener to monitor when the button is clicked
        btnPay.setOnClickListener {
            // set end point to the api
            val api = "https://omburapatricia.alwaysdata.net/api/mpesa_payment"

            // trim the phone number
            val phone = edtPhone.text.toString().trim()

            // create an object using the RequestParams, put phone and amount in key-value pairs
            val data = RequestParams()
            data.put("amount", cost)
            data.put("phone", phone)

            // object of the ApiHelper
            val helper = ApiHelper(applicationContext)
            // post the data to the Api Endpoint
            helper.post(api, data)
        }

    }
}
