package com.st10258457.prog7313ice2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.st10258457.prog7313ice2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.imgBotswana.setOnClickListener() {
            Toast.makeText(this@MainActivity, "Botswana", Toast.LENGTH_SHORT).show()
        }

        binding.imgEswatini.setOnClickListener() {
            Toast.makeText(this@MainActivity, "Eswatini", Toast.LENGTH_SHORT).show()
        }

        binding.imgLesotho.setOnClickListener() {
            Toast.makeText(this@MainActivity, "Lesotho", Toast.LENGTH_SHORT).show()
        }

        binding.imgMadagascar.setOnClickListener() {
            Toast.makeText(this@MainActivity, "Madagascar", Toast.LENGTH_SHORT).show()
        }

        binding.imgMozambique.setOnClickListener() {
            Toast.makeText(this@MainActivity, "Mozambique", Toast.LENGTH_SHORT).show()
        }

        binding.imgNamibia.setOnClickListener() {
            Toast.makeText(this@MainActivity, "Namibia", Toast.LENGTH_SHORT).show()
        }

        binding.imgSouthAfrica.setOnClickListener() {
            Toast.makeText(this@MainActivity, "South Africa", Toast.LENGTH_SHORT).show()
        }

        binding.imgZimbabwe.setOnClickListener() {
            Toast.makeText(this@MainActivity, "Zimbabwe", Toast.LENGTH_SHORT).show()
        }
    }
}