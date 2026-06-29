package com.aegrome.timemaster.ui.stopwatch

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.aegrome.timemaster.adapter.LapAdapter
import com.aegrome.timemaster.databinding.FragmentStopwatchBinding
import com.aegrome.timemaster.model.Lap

class StopwatchFragment : Fragment() {

    private var pauseOffset = 0L
    private var _binding: FragmentStopwatchBinding? = null

    private val binding get() = _binding!!

    private var startTime = 0L

    private var elapsedTime = 0L

    private var running = false

    private val laps = mutableListOf(
        Lap(
            0,
            "00:00:00"
        )
    )

    private lateinit var adapter: LapAdapter

    private val handler = Handler(Looper.getMainLooper())

    private val updateRunnable = object : Runnable {

        override fun run() {

            elapsedTime =
                SystemClock.elapsedRealtime() - startTime

            binding.stopwatchView.setElapsedTime(
                elapsedTime
            )

            handler.postDelayed(this, 10)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding =
            FragmentStopwatchBinding.inflate(
                inflater,
                container,
                false
            )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        adapter = LapAdapter(laps)

        binding.rvLaps.layoutManager =
            LinearLayoutManager(requireContext())

        binding.rvLaps.adapter = adapter

        binding.btnStart.setOnClickListener {

            if (!running) {

                startTime =
                    SystemClock.elapsedRealtime() -
                            pauseOffset

                handler.post(updateRunnable)

                running = true

                binding.btnStart.text = "Stop"

            } else {

                pauseOffset = elapsedTime

                handler.removeCallbacks(
                    updateRunnable
                )

                running = false

                binding.btnStart.text = "Start"
            }
        }



        binding.btnReset.setOnClickListener {

            handler.removeCallbacks(
                updateRunnable
            )

            running = false

            binding.btnStart.text = "Start"

            elapsedTime = 0

            pauseOffset = 0

            binding.stopwatchView.setElapsedTime(
                0
            )

            laps.clear()

            laps.add(
                Lap(
                    0,
                    "00:00:00"
                )
            )

            adapter.notifyDataSetChanged()
        }

        binding.btnLap.setOnClickListener {

            if (
                laps.size == 1 &&
                laps[0].lapNumber == 0
            ) {
                laps.clear()
                adapter.notifyDataSetChanged()
            }

            laps.add(
                Lap(
                    laps.size + 1,
                    binding.stopwatchView.getFormattedTime()
                )
            )

            adapter.notifyItemInserted(
                laps.lastIndex
            )

            binding.rvLaps.smoothScrollToPosition(
                laps.lastIndex
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}