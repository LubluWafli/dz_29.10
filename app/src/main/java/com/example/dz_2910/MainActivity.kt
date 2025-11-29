package com.example.dz_2910

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.findNavController
import com.example.dz_2910.databinding.ActivityMainBinding
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.navigation.ui.NavigationUI

import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch



lateinit var binding: ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val navController = findNavController(R.id.navHostFragment)
        val bottomNav = binding.bottomNavigationView
        NavigationUI.setupWithNavController(bottomNav, navController)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.contentFragment -> {
                    navController.navigate(R.id.contentFragment)
                    true
                }

                R.id.secondFragment -> {
                    navController.navigate(R.id.secondFragment)
                    true
                }

                else -> false
            }
        }
    }
}