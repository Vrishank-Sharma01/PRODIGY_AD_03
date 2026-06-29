package com.aegrome.timemaster.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.aegrome.timemaster.ui.stopwatch.StopwatchFragment
import com.aegrome.timemaster.ui.timer.TimerFragment

class ScreenSlideAdapter(
    activity: FragmentActivity
) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {

        return when (position) {

            0 -> StopwatchFragment()

            else -> TimerFragment()
        }
    }
}