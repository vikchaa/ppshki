package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonWorkout = findViewById<Button>(R.id.buttonWorkout)
        buttonWorkout.setOnClickListener {
            startActivity(Intent(this, WorkoutTypeActivity::class.java))
        }

        val buttonDietDiary = findViewById<Button>(R.id.buttonDietDiary)
        buttonDietDiary.setOnClickListener {
            startActivity(Intent(this, DietDiaryActivity::class.java))
        }

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_recipes -> {
                    startActivity(Intent(this, RecipesActivity::class.java))
                    true
                }
                R.id.nav_constructor -> {
                    startActivity(Intent(this, ConstructorActivity::class.java))
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}