package com.aegrome.timemaster


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.aegrome.timemaster.adapter.ScreenSlideAdapter
import com.aegrome.timemaster.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.viewPager.adapter =
            ScreenSlideAdapter(this)
    }
}