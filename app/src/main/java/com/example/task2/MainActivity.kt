package com.example.task2

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.task2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initviews()
    }
    private fun initviews() {
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_activity) as NavHostFragment
        val navController = navHostFragment.navController
        binding.bottomNAV.setupWithNavController(navController)

        //control bottom nav visibility
        navController.addOnDestinationChangedListener { controller, destination, bundle ->
            when (destination.id) {
                R.id.homeFragment,
                R.id.categoryFragment -> {
                    binding.bottomNAV.visibility = View.VISIBLE
                }

                else -> {
                    binding.bottomNAV.visibility = View.GONE
                }
            }
        }
    }
}
