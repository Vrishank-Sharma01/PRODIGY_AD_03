package com.aegrome.timemaster.ui.timer

import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.aegrome.timemaster.databinding.FragmentTimerBinding
import androidx.appcompat.app.AlertDialog

class TimerFragment : Fragment() {

    private var _binding: FragmentTimerBinding? = null
    private val binding get() = _binding!!

    private var countDownTimer: CountDownTimer? = null

    private var totalTimeMillis = 60000L
    private var remainingMillis = totalTimeMillis

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding =
            FragmentTimerBinding.inflate(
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

        updateTimerText()

        binding.btnStartTimer.setOnClickListener {

            val minutes =
                binding.etMinutes.text
                    .toString()
                    .toLongOrNull()

            if (minutes == null || minutes <= 0) {

                Toast.makeText(
                    requireContext(),
                    "Enter valid minutes",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            totalTimeMillis =
                minutes * 60 * 1000

            remainingMillis =
                totalTimeMillis

            startTimer()
        }

        binding.btnResetTimer.setOnClickListener {

            countDownTimer?.cancel()

            remainingMillis = totalTimeMillis

            binding.sandglassView.setProgress(0f)

            updateTimerText()
        }
    }

    private fun startTimer() {

        countDownTimer?.cancel()

        countDownTimer =
            object : CountDownTimer(
                remainingMillis,
                100
            ) {

                override fun onTick(
                    millisUntilFinished: Long
                ) {

                    remainingMillis =
                        millisUntilFinished

                    val progress =
                        1f -
                                (millisUntilFinished.toFloat()
                                        / totalTimeMillis)

                    binding.sandglassView
                        .setProgress(progress)

                    updateTimerText()
                }

                override fun onFinish() {

                    binding.sandglassView
                        .setProgress(1f)

                    AlertDialog.Builder(
                        requireContext()
                    )
                        .setTitle("Timer Finished")
                        .setMessage("Countdown completed.")
                        .setPositiveButton("OK", null)
                        .show()
                }
            }

        countDownTimer?.start()
    }

    private fun updateTimerText() {

        val totalSeconds =
            remainingMillis / 1000

        val minutes =
            totalSeconds / 60

        val seconds =
            totalSeconds % 60

        binding.txtTimer.text =
            String.format(
                "%02d:%02d",
                minutes,
                seconds
            )
    }

    override fun onDestroyView() {

        super.onDestroyView()

        countDownTimer?.cancel()

        _binding = null
    }
}