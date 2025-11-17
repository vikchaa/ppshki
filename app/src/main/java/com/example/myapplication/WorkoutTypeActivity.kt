package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class WorkoutTypeActivity : AppCompatActivity() {

    private lateinit var radioGroup: RadioGroup
    private lateinit var textRecommendations: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_workout_type)

        // Инициализация
        radioGroup = findViewById(R.id.radioGroupWorkout)
        textRecommendations = findViewById(R.id.textRecommendations)

        // Кнопка "назад"
        findViewById<android.widget.ImageButton>(R.id.buttonBack).setOnClickListener {
            finish() // Закрываем текущий экран, возвращаемся на предыдущий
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

        // Обработчик выбора типа тренировки
        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            val recommendationsText = when (checkedId) {
                R.id.radioCardio -> getString(R.string.cardio_tips)
                R.id.radioStrength -> getString(R.string.strength_tips)
                R.id.radioOFP -> getString(R.string.ofp_tips)
                R.id.radioStretching -> getString(R.string.stretching_tips)
                else -> ""
            }

            if (recommendationsText.isNotEmpty()) {
                textRecommendations.text = recommendationsText
                textRecommendations.visibility = android.view.View.VISIBLE
            } else {
                textRecommendations.visibility = android.view.View.GONE
            }
        }
    }
}