package com.example.farid_24tif.Home.pertemuan_14

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.farid_24tif.databinding.ActivityFourteenthBinding
import com.google.android.material.tabs.TabLayoutMediator

class FourteenthActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFourteenthBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFourteenthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Pertemuan 14"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.viewPager.adapter = FourteenthTabsAdapter(this)
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = listOf("Capture", "Scan", "QR Code")[position]
        }.attach()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}