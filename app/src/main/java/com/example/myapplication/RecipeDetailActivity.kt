package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.content.Context
import android.widget.Toast
import android.widget.Button
import android.widget.TextView
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class RecipeDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipe_detail)

        // Кнопка "назад"
        findViewById<android.widget.ImageButton>(R.id.buttonBack).setOnClickListener {
            finish()
        }

        // Кнопка "Добавить в дневник питания"
        findViewById<Button>(R.id.buttonAddToDiary).setOnClickListener {
            val recipeName = intent.getStringExtra("recipeName") ?: "Без названия"
            val calories = intent.getIntExtra("calories", 0)
            val protein = intent.getIntExtra("protein", 0)
            val fat = intent.getIntExtra("fat", 0)
            val carbs = intent.getIntExtra("carbs", 0)

            val prefs = getSharedPreferences("DietDiary", Context.MODE_PRIVATE)
            val editor = prefs.edit()

            val existingEntries = prefs.getStringSet("meals", mutableSetOf())?.toMutableSet() ?: mutableSetOf()
            val newEntry = "$recipeName|$calories/$protein/$fat/$carbs"
            existingEntries.add(newEntry)

            val totalCal = prefs.getInt("totalCal", 0) + calories
            val totalProt = prefs.getInt("totalProt", 0) + protein
            val totalFat = prefs.getInt("totalFat", 0) + fat
            val totalCarb = prefs.getInt("totalCarb", 0) + carbs

            editor.putStringSet("meals", existingEntries)
            editor.putInt("totalCal", totalCal)
            editor.putInt("totalProt", totalProt)
            editor.putInt("totalFat", totalFat)
            editor.putInt("totalCarb", totalCarb)

            editor.apply()

            Toast.makeText(this, "Добавлено в дневник питания", Toast.LENGTH_SHORT).show()
        }

        // Нижняя панель навигации
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    true
                }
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

        // Загрузка данных рецепта
        loadRecipeData()
    }

    private fun loadRecipeData() {
        val recipeName = intent.getStringExtra("recipeName") ?: "Без названия"
        val calories = intent.getIntExtra("calories", 0)
        val protein = intent.getIntExtra("protein", 0)
        val fat = intent.getIntExtra("fat", 0)
        val carbs = intent.getIntExtra("carbs", 0)
        val description = intent.getStringExtra("description") ?: ""
        val imageResId = intent.getIntExtra("imageResId", R.drawable.ic_launcher_background)

        // Установка данных
        findViewById<TextView>(R.id.recipeTitle).text = recipeName
        findViewById<TextView>(R.id.recipeNutrients).text = "Белки: $protein | Жиры: $fat | Углеводы: $carbs | Ккал: $calories"
        findViewById<TextView>(R.id.recipeDescription).text = description
        findViewById<ImageView>(R.id.recipeImage).setImageResource(imageResId)
    }
}