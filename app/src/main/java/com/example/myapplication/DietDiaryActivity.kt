package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.content.Context
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class DietDiaryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_diet_diary)

        findViewById<android.widget.ImageButton>(R.id.buttonBack).setOnClickListener {
            finish()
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

        // Загрузка данных
        loadDiaryData()
    }

    private fun loadDiaryData() {
        val prefs = getSharedPreferences("DietDiary", Context.MODE_PRIVATE)

        // Суммы
        val totalCal = prefs.getInt("totalCal", 0)
        val totalProt = prefs.getInt("totalProt", 0)
        val totalFat = prefs.getInt("totalFat", 0)
        val totalCarb = prefs.getInt("totalCarb", 0)

        // Нормы (можно сделать настраиваемыми)
        val normCal = 2000
        val normProt = 800
        val normFat = 800
        val normCarb = 800

        // Обновляем верхний блок
        val caloriesText = findViewById<TextView>(R.id.textCalories)
        caloriesText.text = "$totalCal ккал / $normCal ккал"

        // Обновляем блоки БЖУ
        findViewById<TextView>(R.id.textProteins).text = "$totalProt/$normProt"
        findViewById<TextView>(R.id.textFats).text = "$totalFat/$normFat"
        findViewById<TextView>(R.id.textCarbs).text = "$totalCarb/$normCarb"

        // Список блюд
        val mealsContainer = findViewById<LinearLayout>(R.id.mealsContainer)
        mealsContainer.removeAllViews()

        val meals = prefs.getStringSet("meals", emptySet()) ?: emptySet()
        for (meal in meals) {
            val parts = meal.split("|", limit = 2)
            if (parts.size == 2) {
                val name = parts[0]
                val nutrients = parts[1] // "250/20/10/30"

                val mealItem = layoutInflater.inflate(R.layout.item_meal, mealsContainer, false)
                mealItem.findViewById<TextView>(R.id.mealName).text = "• $name"
                mealItem.findViewById<TextView>(R.id.mealNutrients).text = nutrients
                mealsContainer.addView(mealItem)
            }
        }
    }
}