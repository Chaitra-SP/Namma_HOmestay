package com.example.namma_home_stay

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.switchmaterial.SwitchMaterial

class MenuActivity : AppCompatActivity() {

    private lateinit var switchAkkiRotti: SwitchMaterial
    private lateinit var switchNeerDosa: SwitchMaterial
    private lateinit var switchBambooShoot: SwitchMaterial
    private lateinit var switchFishThali: SwitchMaterial
    private lateinit var switchKadubu: SwitchMaterial
    private lateinit var switchFilterCoffee: SwitchMaterial
    private lateinit var updateMenuBtn: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        switchAkkiRotti = findViewById(R.id.switchAkkiRotti)
        switchNeerDosa = findViewById(R.id.switchNeerDosa)
        switchBambooShoot = findViewById(R.id.switchBambooShoot)
        switchFishThali = findViewById(R.id.switchFishThali)
        switchKadubu = findViewById(R.id.switchKadubu)
        switchFilterCoffee = findViewById(R.id.switchFilterCoffee)
        updateMenuBtn = findViewById(R.id.updateMenuBtn)

        setupListeners()
    }

    private fun setupListeners() {
        updateMenuBtn.setOnClickListener {
            val switches = listOf(
                switchAkkiRotti,
                switchNeerDosa,
                switchBambooShoot,
                switchFishThali,
                switchKadubu,
                switchFilterCoffee,
            )
            val availableCount = switches.count { it.isChecked }
            val message = "Menu Updated! $availableCount items available today."

            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
