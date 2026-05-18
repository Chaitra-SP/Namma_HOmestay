package com.example.namma_home_stay

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class InboxActivity : AppCompatActivity() {

    private lateinit var inquiryRahulCard: MaterialCardView
    private lateinit var btnApproveRahul: MaterialButton
    private lateinit var btnDeclineRahul: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inbox)

        inquiryRahulCard = findViewById(R.id.inquiryRahulCard)
        btnApproveRahul = findViewById(R.id.btnApproveRahul)
        btnDeclineRahul = findViewById(R.id.btnDeclineRahul)

        setupListeners()
    }

    private fun setupListeners() {
        btnApproveRahul.setOnClickListener {
            Toast.makeText(this, "Inquiry Approved!", Toast.LENGTH_SHORT).show()
        }

        btnDeclineRahul.setOnClickListener {
            Toast.makeText(this, "Inquiry Declined.", Toast.LENGTH_SHORT).show()
        }

        inquiryRahulCard.setOnClickListener {
            Toast.makeText(this, "Opening full conversation...", Toast.LENGTH_SHORT).show()
        }
    }
}
