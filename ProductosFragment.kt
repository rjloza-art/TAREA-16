package ec.edu.istg.holaistg

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ProductosFragment : Fragment(R.layout.fragment_productos) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvLista: TextView = view.findViewById(R.id.tvLista)
        tvLista.visibility = View.GONE // Ocultamos el texto plano

        val contenedor = tvLista.parent as LinearLayout
        Datos.productos.forEach { producto ->
            val boton = Button(requireContext()).apply {
                text = producto
                setOnClickListener {
                    val bundle = bundleOf("producto" to producto)
                    findNavController().navigate(R.id.action_productos_to_detalle, bundle)
                }
            }
            contenedor.addView(boton)
        }
    }
}