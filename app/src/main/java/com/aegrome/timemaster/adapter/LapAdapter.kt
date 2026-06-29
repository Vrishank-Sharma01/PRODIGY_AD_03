package com.aegrome.timemaster.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.aegrome.timemaster.databinding.ItemLapBinding
import com.aegrome.timemaster.model.Lap

class LapAdapter(
    private val laps: MutableList<Lap>
) : RecyclerView.Adapter<LapAdapter.LapViewHolder>() {

    inner class LapViewHolder(
        val binding: ItemLapBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LapViewHolder {

        return LapViewHolder(
            ItemLapBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int = laps.size

    override fun onBindViewHolder(
        holder: LapViewHolder,
        position: Int
    ) {

        val lap = laps[position]

        holder.binding.txtLapNumber.text =
            "Lap ${lap.lapNumber}"

        holder.binding.txtLapTime.text =
            lap.lapTime
    }
}