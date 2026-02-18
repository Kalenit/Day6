package com.example.flowersmarket.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.flowersmarket.R
import com.example.flowersmarket.databinding.ItemFlowersBinding
import com.example.flowersmarket.model.FlowersResponseItem


/**
 * 1 Extend RecyclerView.Adapter
 * class LunchAdapter(): RecyclerView.Adapter
 *
 * 2 Create a class ViewHolder
 *    class LunchViewHolder (val binding: ItemLunchBinding)
 *         : RecyclerView.ViewHolder(binding.root)
 *
 * 3 Pass the viewholder class as an argrument to adapter class
 * class LunchAdapter(): RecyclerView.Adapter<LunchAdapter.LunchViewHolder>() {
 *
 * 4 Override the methods
 *  Hover mouse pointer on top of class: click on implement methods
 *
 * 5 Pass the list as parameter to Adapter class
 * 6 Code in methods
 */


class FlowersAdapter (private val flowers: List<FlowersResponseItem>): RecyclerView.Adapter<FlowersAdapter.FlowersViewHolder> (){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FlowersViewHolder {
        val binding = ItemFlowersBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FlowersViewHolder(binding)

    }

    override fun onBindViewHolder(
        holder: FlowersViewHolder,
        position: Int
    ) {
        holder.binding.apply {
            val flowersItems = flowers[position]
            tvName.text = flowersItems.name
            tvDescription.text= flowersItems.price.toString()

            Glide.with(holder.itemView.context)
                .load("https://services.hanselandpetal.com/photos/"+flowersItems.photo)
                .placeholder(R.mipmap.ic_launcher)
                .circleCrop()
                .into(imgPhoto)

        }

    }

    override fun getItemCount(): Int {
        return flowers.size
    }

    class FlowersViewHolder(val binding: ItemFlowersBinding):
            RecyclerView.ViewHolder(binding.root)
}