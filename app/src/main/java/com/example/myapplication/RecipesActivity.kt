package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class RecipesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipes)

        // Кнопка "назад"
        findViewById<android.widget.ImageButton>(R.id.buttonBack).setOnClickListener {
            finish()
        }

        // Кнопка "фильтры"
        findViewById<android.widget.ImageButton>(R.id.buttonFilter).setOnClickListener {
            startActivity(Intent(this, FiltersActivity::class.java))
        }

        // Рецепт 1
        findViewById<android.widget.LinearLayout>(R.id.recipeBlock1).setOnClickListener {
            val intent = Intent(this, RecipeDetailActivity::class.java)
            intent.putExtra("recipeName", "Омлет с сыром")
            intent.putExtra("calories", 250)
            intent.putExtra("protein", 20)
            intent.putExtra("fat", 10)
            intent.putExtra("carbs", 30)
            intent.putExtra("imageResId", R.drawable.recipe_image_1)
            intent.putExtra("description", "Простой и быстрый завтрак, богатый белком.")
            startActivity(intent)
        }

// Рецепт 2
        findViewById<android.widget.LinearLayout>(R.id.recipeBlock2).setOnClickListener {
            val intent = Intent(this, RecipeDetailActivity::class.java)
            intent.putExtra("recipeName", "Куриная грудка с овощами")
            intent.putExtra("calories", 320)
            intent.putExtra("protein", 40)
            intent.putExtra("fat", 8)
            intent.putExtra("carbs", 25)
            intent.putExtra("imageResId", R.drawable.recipe_image_2)
            intent.putExtra("description", "Лёгкое и питательное блюдо для обеда или ужина.")
            startActivity(intent)
        }

// Рецепт 3
        findViewById<android.widget.LinearLayout>(R.id.recipeBlock3).setOnClickListener {
            val intent = Intent(this, RecipeDetailActivity::class.java)
            intent.putExtra("recipeName", "Гречневая каша с тыквой")
            intent.putExtra("calories", 280)
            intent.putExtra("protein", 10)
            intent.putExtra("fat", 12)
            intent.putExtra("carbs", 35)
            intent.putExtra("imageResId", R.drawable.recipe_image_3)
            intent.putExtra("description", "Полезный и сытный гарнир, богатый клетчаткой.")
            startActivity(intent)
        }

// Рецепт 4
        findViewById<android.widget.LinearLayout>(R.id.recipeBlock4).setOnClickListener {
            val intent = Intent(this, RecipeDetailActivity::class.java)
            intent.putExtra("recipeName", "Тунец с авокадо")
            intent.putExtra("calories", 300)
            intent.putExtra("protein", 25)
            intent.putExtra("fat", 18)
            intent.putExtra("carbs", 10)
            intent.putExtra("imageResId", R.drawable.recipe_image_4)
            intent.putExtra("description", "Свежий и полезный салат с Омега-3 жирными кислотами.")
            startActivity(intent)
        }

        // Нижняя панель навигации
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    true
                }
                R.id.nav_recipes -> true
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