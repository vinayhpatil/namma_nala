package com.nammanala.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.nammanala.app.ui.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val nav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        if (savedInstanceState == null)
            supportFragmentManager.beginTransaction().replace(R.id.fragment_container, MapFragment()).commit()
        nav.setOnItemSelectedListener { item ->
            val frag = when (item.itemId) {
                R.id.nav_map         -> MapFragment()
                R.id.nav_report      -> ReportFragment()
                R.id.nav_feed        -> FeedFragment()
                R.id.nav_maintenance -> MaintenanceFragment()
                else -> MapFragment()
            }
            supportFragmentManager.beginTransaction().replace(R.id.fragment_container, frag).commit()
            true
        }
    }
}
