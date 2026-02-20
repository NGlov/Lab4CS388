package com.example.lab4

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class CampgroundAdapter(
    private val campgrounds: List<Campground>,
    private val onClick: (Campground) -> Unit
) : RecyclerView.Adapter<CampgroundAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.campground_image)
        val nameView: TextView = view.findViewById(R.id.campground_name)
        val descriptionView: TextView = view.findViewById(R.id.campground_description)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_campground, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val campground = campgrounds[position]
        holder.nameView.text = campground.name
        holder.descriptionView.text = campground.description

        val imageUrl = campground.images?.firstOrNull()?.url
        Glide.with(holder.itemView.context)
            .load(imageUrl)
            .centerCrop()
            .into(holder.imageView)

        holder.itemView.setOnClickListener {
            onClick(campground)
        }
    }

    override fun getItemCount() = campgrounds.size
}
