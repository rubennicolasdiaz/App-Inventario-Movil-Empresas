package com.rubennicolas.inventariomovil.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.rubennicolas.inventariomovil.R
import com.rubennicolas.inventariomovil.dominio.InventarioItem

class ItemAdapter(

    private var inventarioItemList: List<InventarioItem>,
    private val onClickListener: (InventarioItem) -> Unit,
    private val onClickDelete:(Int) -> Unit) : RecyclerView.Adapter<ItemViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ItemViewHolder(layoutInflater.inflate(R.layout.item_inventario, parent, false))
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = inventarioItemList[position]
        holder.render(item, onClickListener, onClickDelete)
    }

    override fun getItemCount(): Int = inventarioItemList.size

    fun updateArticulos(inventarioItemList: List<InventarioItem>){

        this.inventarioItemList = inventarioItemList
        notifyDataSetChanged()
    }
}