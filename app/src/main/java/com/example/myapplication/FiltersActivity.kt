package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView


class FiltersActivity : AppCompatActivity() {

    private val selectedFilters = mutableSetOf<Button>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_filters)

        // Кнопка "назад"
        findViewById<android.widget.ImageButton>(R.id.buttonBack).setOnClickListener {
            finish()
        }

        // Кнопка "Сброс"
        findViewById<android.widget.TextView>(R.id.buttonReset).setOnClickListener {
            resetAllFilters()
        }

        // Кнопка "Готово"
        findViewById<Button>(R.id.buttonDone).setOnClickListener {
            val selected = selectedFilters.map { it.text }.joinToString(", ")
            if (selected.isNotEmpty()) {
                android.widget.Toast.makeText(this, "Выбрано: $selected", Toast.LENGTH_SHORT).show()
            } else {
                android.widget.Toast.makeText(this, "Ничего не выбрано", Toast.LENGTH_SHORT).show()
            }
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

        // Инициализация кнопок
        val buttons = listOf(
            findViewById<Button>(R.id.buttonBreakfast),
            findViewById<Button>(R.id.buttonSalad),
            findViewById<Button>(R.id.buttonMeat),
            findViewById<Button>(R.id.buttonFish),
            findViewById<Button>(R.id.buttonSoups),
            findViewById<Button>(R.id.buttonPasta),
            findViewById<Button>(R.id.buttonDesserts),
            findViewById<Button>(R.id.buttonVegan),
            findViewById<Button>(R.id.buttonVegetarian)
        )

        for (button in buttons) {
            button.setOnClickListener {
                toggleFilter(button)
            }
        }
    }

    private fun toggleFilter(button: Button) {
        if (selectedFilters.contains(button)) {
            // Отменяем выбор
            button.isSelected = false
            selectedFilters.remove(button)
        } else {
            // Выбираем
            button.isSelected = true
            selectedFilters.add(button)
        }
    }

    private fun resetAllFilters() {
        val buttons = listOf(
            findViewById<Button>(R.id.buttonBreakfast),
            findViewById<Button>(R.id.buttonSalad),
            findViewById<Button>(R.id.buttonMeat),
            findViewById<Button>(R.id.buttonFish),
            findViewById<Button>(R.id.buttonSoups),
            findViewById<Button>(R.id.buttonPasta),
            findViewById<Button>(R.id.buttonDesserts),
            findViewById<Button>(R.id.buttonVegan),
            findViewById<Button>(R.id.buttonVegetarian)
        )

        for (button in buttons) {
            button.isSelected = false
        }
        selectedFilters.clear()
    }
}