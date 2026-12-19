package com.arnau.a07

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

// Constants
private const val ARG_PARAM1 = "feina1"
private const val ARG_PARAM2 = "feina2"

class TercerFragment : Fragment() {
    // Atributs
    private var feina1: String? = null
    private var feina2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Recuperem les dades del bundle i les guardem dins els atributs de la classe
        arguments?.let {
            feina1 = it.getString(ARG_PARAM1)
            feina2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflem el layout i vinculem els TextViews
        val view = inflater.inflate(R.layout.fragment_tercer, container, false)
        val tvFeina1 = view.findViewById<TextView>(R.id.tvFeina1)
        val tvFeina2 = view.findViewById<TextView>(R.id.tvFeina2)

        // Assignem els valors rebuts pel bundle
        tvFeina1.text = feina1
        tvFeina2.text = feina2

        // Retornem la vista
        return view
    }

    // Mètode factory generat per defecte
    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            TercerFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}