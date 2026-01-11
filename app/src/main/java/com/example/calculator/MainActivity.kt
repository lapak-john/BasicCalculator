package com.example.calculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() , View.OnClickListener {

    lateinit var btnAdd : Button
    lateinit var btnSub : Button
    lateinit var btnMul : Button
    lateinit var btnDiv : Button
    lateinit var A : EditText
    lateinit var B : EditText
    lateinit var Res : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout)
        btnAdd = findViewById(R.id.btn_add)
        btnSub = findViewById(R.id.btn_sub)
        btnMul = findViewById(R.id.btn_mul)
        btnDiv = findViewById(R.id.btn_div)

        A = findViewById(R.id.et_a)
        B = findViewById(R.id.et_b)
        Res = findViewById(R.id.res)

        btnAdd.setOnClickListener(this)
        btnSub.setOnClickListener(this)
        btnMul.setOnClickListener(this)
        btnDiv.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        val a = A.text.toString().toDouble()
        val b = B.text.toString().toDouble()
        var res = 0.0
        when(v?.id){
            R.id.btn_add -> {
                res = a + b
            }
            R.id.btn_sub -> {
                res = a - b
            }
            R.id.btn_mul -> {
                res = a * b
            }
            R.id.btn_div -> {
                res = a / b
            }
        }

        Res.text = "Result is $res"
    }


}
