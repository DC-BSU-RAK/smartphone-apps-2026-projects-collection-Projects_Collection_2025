package com.example.nuncal

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvScreen: TextView
    private var excuseText = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvScreen = findViewById(R.id.tvScreen)

        val btnUnity = findViewById<Button>(R.id.btnUnity)
        val btnCrash = findViewById<Button>(R.id.btnCrash)
        val btnBecause = findViewById<Button>(R.id.btnBecause)
        val btnAsset = findViewById<Button>(R.id.btnAsset)
        val btnBug = findViewById<Button>(R.id.btnBug)
        val btnLag = findViewById<Button>(R.id.btnLag)
        val btnCoffee = findViewById<Button>(R.id.btnCoffee)
        val btnSpill = findViewById<Button>(R.id.btnSpill)

        btnUnity.setOnClickListener { addWord("Unity") }
        btnCrash.setOnClickListener { addWord("Crashed") }
        btnBecause.setOnClickListener { addWord("Because") }
        btnAsset.setOnClickListener { addWord("Asset") }
        btnBug.setOnClickListener { addWord("Bug") }
        btnLag.setOnClickListener { addWord("Lag") }
        btnCoffee.setOnClickListener { addWord("Coffee") }
        btnSpill.setOnClickListener { addWord("Spilled") }

        val btnClear = findViewById<Button>(R.id.btnClear)
        btnClear.setOnClickListener {
            excuseText = ""
            tvScreen.text = "Construct excuse..."
        }

        val btnGenerate = findViewById<Button>(R.id.btnGenerate)
        btnGenerate.setOnClickListener {
            if (excuseText.isNotEmpty()) {
                tvScreen.text = "FINAL EXCUSE:\n" + excuseText
            }
        }

        val btnInfo = findViewById<Button>(R.id.btnInfo)
        btnInfo.setOnClickListener {
            val modal = InfoModalFragment()
            modal.show(supportFragmentManager, "InfoModal")
        }
    }

    private fun addWord(word: String) {
        if (excuseText.isEmpty()) {
            excuseText = word
        } else {
            excuseText = excuseText + " " + word
        }
        tvScreen.text = excuseText
    }
}