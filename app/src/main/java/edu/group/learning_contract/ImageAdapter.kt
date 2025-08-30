package edu.group.learning_contract

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class ImageAdapter(private val images: List<Int>) :
    RecyclerView.Adapter<ImageAdapter.ImageViewHolder>() {

    // Use a large number to simulate infinite loop
    private val loopCount = Int.MAX_VALUE

    class ImageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.imageView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_page, parent, false)
        return ImageViewHolder(view)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        // Wrap around using modulo
        val actualPosition = position % images.size
        holder.imageView.setImageResource(images[actualPosition])
        holder.imageView.scaleType = ImageView.ScaleType.CENTER_CROP
    }

    override fun getItemCount(): Int = loopCount
}
