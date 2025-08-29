package com.rubennicolas.inventariomovil.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.rubennicolas.inventariomovil.dominio.Articulo
import com.rubennicolas.inventariomovil.databinding.ItemArticuloBinding

class ArticuloViewHolder(view: View) : RecyclerView.ViewHolder(view) {

    private val binding = ItemArticuloBinding.bind(view)

    fun render(
        articuloModel: Articulo,
        onClickListener: (Articulo) -> Unit
    ) {
        binding.tvArticulo.text = articuloModel.IdArticulo
        binding.tvIdCombinacion.text = articuloModel.IdCombinacion
        binding.tvDescripcion.text = articuloModel.Descripcion
        binding.btnSelect.setOnClickListener { onClickListener(articuloModel) }
    }
}