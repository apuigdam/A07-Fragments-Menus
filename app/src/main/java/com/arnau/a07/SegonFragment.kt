package com.arnau.a07

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

// Constants
private const val ARG_PARAM1 = "estudi1"
private const val ARG_PARAM2 = "estudi2"
private const val ARG_PARAM3 = "estudi3"

class SegonFragment : Fragment() {
    // Atributs
    private var estudi1: String? = null
    private var estudi2: String? = null
    private var estudi3: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            // Recuperem les dades del bundle i les guardem dins els atributs de la classe
            estudi1 = it.getString(ARG_PARAM1)
            estudi2 = it.getString(ARG_PARAM2)
            estudi3 = it.getString(ARG_PARAM3)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // Inflem el layout i vinculem els TextViews
        val view = inflater.inflate(R.layout.fragment_segon, container, false)
        val tvEstudi1 = view.findViewById<TextView>(R.id.tvEstudi1)
        val tvEstudi2 = view.findViewById<TextView>(R.id.tvEstudi2)
        val tvEstudi3 = view.findViewById<TextView>(R.id.tvEstudi3)

        // Assignem els valors rebuts pel bundle
        tvEstudi1.text = estudi1
        tvEstudi2.text = estudi2
        tvEstudi3.text = estudi3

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