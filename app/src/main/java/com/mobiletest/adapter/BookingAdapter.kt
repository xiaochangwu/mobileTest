package com.mobiletest.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mobiletest.R
import com.mobiletest.response.Segment

class BookingAdapter : ListAdapter<Segment, BookingAdapter.ViewHolder>(DiffCallback()) {
    private var expiryTime: Long = 0

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val idText: TextView = view.findViewById(R.id.segmentId)
        val originText: TextView = view.findViewById(R.id.origin)
        val destinationText: TextView = view.findViewById(R.id.destination)
        val expiry: TextView = view.findViewById(R.id.expiry)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_segment, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val segment = getItem(position)
        holder.idText.text = "Segment ID: ${segment.id}"
        holder.originText.text = "From: ${segment.originAndDestinationPair.origin.displayName}"
        holder.destinationText.text = "To: ${segment.originAndDestinationPair.destination.displayName}"
        holder.expiry.text = "isExpired: ${System.currentTimeMillis() < expiryTime}"
    }

    fun setExpiryTime(expiryTime: Long) {
        this.expiryTime = expiryTime
    }

    class DiffCallback : DiffUtil.ItemCallback<Segment>() {
        override fun areItemsTheSame(oldItem: Segment, newItem: Segment): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Segment, newItem: Segment): Boolean {
            return oldItem == newItem
        }
    }
}