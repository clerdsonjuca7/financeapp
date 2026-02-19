package com.example.myapplication

import android.content.Context
import android.icu.text.DecimalFormat
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.databinding.ViewholderItemBinding

class ExpenseListAdapter(
    private val items: MutableList<ExpenseDomain>
) : RecyclerView.Adapter<ExpenseListAdapter.Viewholder>() {
    class Viewholder(val binding: ViewholderItemBinding) : RecyclerView.ViewHolder(binding.root)

    private lateinit var context: Context
    var formatter: DecimalFormat? = null

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ExpenseListAdapter.Viewholder {
        context = parent.context
        formatter = DecimalFormat("###,###,###")
        val binding = ViewholderItemBinding.inflate(LayoutInflater.from(context), parent, false)
        return Viewholder(binding)
    }

    override fun onBindViewHolder(holder: ExpenseListAdapter.Viewholder, position: Int) {
        val item = items[position]
        holder.binding.titleTxt.text = item.title
        holder.binding.timeTxt.text = item.time
        holder.binding.priceTxt.text = "$" + formatter?.format(item.price)
        val drawableResourceId =
            holder.itemView.resources.getIdentifier(
                item.pic,
                "drawable",
                context.packageName
            )
        Glide.with(context)
            .load(drawableResourceId)
            .into(holder.binding.pic)
    }

    override fun getItemCount(): Int = items.size

}