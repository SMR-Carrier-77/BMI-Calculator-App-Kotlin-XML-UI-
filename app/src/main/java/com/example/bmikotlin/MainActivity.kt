package com.example.bmikotlin

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var edtx1: EditText
    private lateinit var edtx2: EditText
    private lateinit var edtx3: EditText
    private lateinit var button2: Button
    private lateinit var tvresult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtx1 = findViewById(R.id.edtx1)   // ওজন ইনপুট
        edtx2 = findViewById(R.id.edtx2)   // উচ্চতা (ফুট)
        edtx3 = findViewById(R.id.edtx3)   // উচ্চতা (ইঞ্চি)
        button2 = findViewById(R.id.button2)
        tvresult = findViewById(R.id.tvresult)

        button2.setOnClickListener {
            val weightText = edtx1.text.toString()
            val feetText = edtx2.text.toString()
            val inchText = edtx3.text.toString()

            // যদি সব ইনপুট ফাঁকা না থাকে
            if (weightText.isNotEmpty() && feetText.isNotEmpty() && inchText.isNotEmpty()) {
                val weight = weightText.toFloat()
                val feet = feetText.toFloat()
                val inch = inchText.toFloat()

                val height = (feet * 0.3048) + (inch * 0.0254)  // ফুট-ইঞ্চি থেকে মিটারে রূপান্তর
                val bmi = weight / (height * height)

                val result = when {
                    bmi >= 25.0 && bmi <= 39.9 -> "BMI: %.2f\nআপনার ওজন বেশি (Overweight)".format(bmi)
                    bmi >= 18.5 && bmi <= 24.9 -> "BMI: %.2f\nআপনার ওজন স্বাভাবিক".format(bmi)
                    bmi < 18.5 -> "BMI: %.2f\nআপনি ওজন কম (Underweight)".format(bmi)
                    else -> "BMI: %.2f\nআপনি Obese".format(bmi)
                }

                tvresult.text = result

            } else {
                tvresult.text = "অনুগ্রহ করে সব ঘর পূরণ করুন।"
            }
        }
    }
}