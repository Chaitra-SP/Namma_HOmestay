package com.example.namma_home_stay

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.card.MaterialCardView
import com.google.android.material.switchmaterial.SwitchMaterial

class HomeActivity : AppCompatActivity() {

    private lateinit var availabilitySwitch: SwitchMaterial
    private lateinit var availabilityStatusText: TextView
    private lateinit var menuCard: MaterialCardView
    private lateinit var inquiryCard: MaterialCardView
    private lateinit var bottomNavigationView: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        availabilitySwitch = findViewById(R.id.availabilitySwitch)
        availabilityStatusText = findViewById(R.id.availabilityStatusText)
        menuCard = findViewById(R.id.menuCard)
        inquiryCard = findViewById(R.id.inquiryCard)
        bottomNavigationView = findViewById(R.id.bottomNavigationView)

        setupAvailabilityToggle()
        setupClickListeners()
        setupBottomNavigation()
    }

    private fun setupAvailabilityToggle() {
        availabilitySwitch.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                availabilityStatusText.text = "Accepting guests today"
                availabilityStatusText.setTextColor(getColor(R.color.emerald_700))
                Toast.makeText(this, "Your home is now visible to guests", Toast.LENGTH_SHORT).show()
            } else {
                availabilityStatusText.text = "Not accepting guests"
                availabilityStatusText.setTextColor(getColor(R.color.gray_500))
                Toast.makeText(this, "Your home is hidden from search", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupClickListeners() {
        menuCard.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
        }

        inquiryCard.setOnClickListener {
            startActivity(Intent(this, InboxActivity::class.java))
        }
    }

    private fun setupBottomNavigation() {
        bottomNavigationView.selectedItemId = R.id.nav_home
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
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
