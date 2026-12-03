package com.example.mitiendita.Adaptador

import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mitiendita.R

class CarruselAdapter(private val urls: List<String>) :
    RecyclerView.Adapter<CarruselAdapter.VH>() {

    class VH(val img: ImageView) : RecyclerView.ViewHolder(img)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val img = ImageView(parent.context)
        img.layoutParams = ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
        img.scaleType = ImageView.ScaleType.FIT_CENTER
        return VH(img)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        Glide.with(holder.img)
            .load(urls[position])
            .placeholder(R.drawable.catalogo)
            .error(R.drawable.catalogo)
            .into(holder.img)
    }

    override fun getItemCount() = urls.size
}