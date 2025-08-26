package com.example.football.presentation.home


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.football.data.model.Data
import com.example.football.databinding.ItemHomeBinding

class PlayerAdapter: ListAdapter<Data, PlayerAdapter.VH>(DIFF) {

    inner class VH( private val b:ItemHomeBinding):RecyclerView.ViewHolder(b.root){
           fun bind(d:Data){
               b.tvPlayerName.text= "Name: ${d.name}"
               b.tvPosition.text= "Position: ${d.position}"
               b.tvNationalTeam.text= "National Team: ${d.nationalTeam}"
           }
    }
    
    companion object{
        private val DIFF = object : DiffUtil.ItemCallback<Data>() {
            override fun areItemsTheSame(oldItem: Data, newItem: Data): Boolean {
                return oldItem.id==newItem.id
            }

            override fun areContentsTheSame(oldItem: Data, newItem: Data): Boolean {
                return oldItem.name==newItem.name && oldItem.position==newItem.position
            }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b= ItemHomeBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))


}