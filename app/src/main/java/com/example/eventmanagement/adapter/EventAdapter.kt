package com.example.eventmanagement.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.eventmanagement.R
import com.example.eventmanagement.model.Event
import com.example.eventmanagement.utils.Constants

/**
 * EventAdapter - Adapter untuk RecyclerView
 * Menampilkan list event dalam card view
 */
class EventAdapter(
    private val events: List<Event>,
    private val onItemAction: (Event, String) -> Unit
) : RecyclerView.Adapter<EventAdapter.EventViewHolder>() {
