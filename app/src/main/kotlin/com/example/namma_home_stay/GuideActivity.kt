package com.example.namma_home_stay

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class GuideActivity : AppCompatActivity() {

    private lateinit var waterfallCard: MaterialCardView
    private lateinit var sunsetCard: MaterialCardView
    private lateinit var btnAddSpot: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_guide)

        waterfallCard = findViewById(R.id.waterfallCard)
        sunsetCard = findViewById(R.id.sunsetCard)
        btnAddSpot = findViewById(R.id.btnAddSpot)

        setupListeners()
    }

    private fun setupListeners() {
        waterfallCard.setOnClickListener {
            Toast.makeText(this, "Editing Hidden Waterfall...", Toast.LENGTH_SHORT).show()
        }

        sunsetCard.setOnClickListener {
            Toast.makeText(this, "Editing Sunset Viewpoint...", Toast.LENGTH_SHORT).show()
        }

        btnAddSpot.setOnClickListener {
            Toast.makeText(this, "Opening Add New Spot screen...", Toast.LENGTH_SHORT).show()
        }
    }
}
