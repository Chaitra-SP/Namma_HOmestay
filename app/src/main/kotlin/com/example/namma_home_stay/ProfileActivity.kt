package com.example.namma_home_stay

import android.content.Intent
import android.os.Bundle
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton

class ProfileActivity : AppCompatActivity() {

    private lateinit var updatePhotosBtn: MaterialButton
    private lateinit var checkBathroom: CheckBox
    private lateinit var checkBedding: CheckBox
    private lateinit var checkWater: CheckBox
    private lateinit var bottomNavigationView: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        updatePhotosBtn = findViewById(R.id.updatePhotosBtn)
        checkBathroom = findViewById(R.id.checkBathroom)
        checkBedding = findViewById(R.id.checkBedding)
        checkWater = findViewById(R.id.checkWater)
        bottomNavigationView = findViewById(R.id.bottomNavigationView)

        setupListeners()
        setupBottomNavigation()
    }

    private fun setupListeners() {
        updatePhotosBtn.setOnClickListener {
            Toast.makeText(this, "Opening Image Picker...", Toast.LENGTH_SHORT).show()
        }

        checkBathroom.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) Toast.makeText(this, "Bathroom verified", Toast.LENGTH_SHORT).show()
        }

        checkBedding.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) Toast.makeText(this, "Bedding verified", Toast.LENGTH_SHORT).show()
        }

        checkWater.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) Toast.makeText(this, "Drinking water verified", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupBottomNavigation() {
        bottomNavigationView.selectedItemId = R.id.nav_profile
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_profile -> true
                R.id.nav_menu -> {
                    startActivity(Intent(this, MenuActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_inbox -> {
                    startActivity(Intent(this, InboxActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_guide -> {
                    startActivity(Intent(this, GuideActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                else -> false
            }
        }
    }
}
