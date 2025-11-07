package com.homework.ch_21_fragmenthomework

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.tbMain)

        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Fragment Homework"
        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, FirstFragment())
                .commit()
        }

        supportFragmentManager.addOnBackStackChangedListener {
            updateToolbar()
        }
        updateToolbar()
    }

    private fun updateToolbar() {
        val fm = supportFragmentManager
        val showUp = fm.backStackEntryCount > 0
        supportActionBar?.setDisplayHomeAsUpEnabled(showUp)

        val current = fm.findFragmentById(R.id.fragment_container)
        val title = when (current) {
            is FirstFragment -> "First Fragment"
            is SecondFragment -> "Second Fragment - Input Name"
            is ThirdFragment -> "Third Fragment - Result"
            else -> "Fragment Homework"
        }
        supportActionBar?.title = title
    }
}