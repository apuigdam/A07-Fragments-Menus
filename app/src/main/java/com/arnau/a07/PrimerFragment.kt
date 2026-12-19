package com.arnau.a07

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

// Constants
private const val ARG_PARAM1 = "nom"
private const val ARG_PARAM2 = "primerCognom"
private const val ARG_PARAM3 = "segonCognom"
private const val ARG_PARAM4 = "dataNaixement"
private const val ARG_PARAM5 = "llocNaixement"

class PrimerFragment : Fragment() {
    // Atributs
    private var nom: String? = null
    private var primerCognom: String? = null
    private var segonCognom: String? = null
    private var dataNaixement: String? = null
    private var llocNaixement: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            // Recuperem les dades del bundle i les guardem dins els atributs de la classe
            nom = it.getString(ARG_PARAM1)
            primerCognom = it.getString(ARG_PARAM2)
            segonCognom = it.getString(ARG_PARAM3)
            dataNaixement = it.getString(ARG_PARAM4)
            llocNaixement = it.getString(ARG_PARAM5)
        }

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // Inflem el layout i vinculem els TextViews
        val view = inflater.inflate(R.layout.fragment_primer, container, false)
        val tvNomComplet = view.findViewById<TextView>(R.id.tvNomComplet)
        val tvNaixement = view.findViewById<TextView>(R.id.tvNaixement)

        // Assignem els valors formatant el text amb el contingunt rebut pel bundle
        tvNomComplet.text = nom + " " + primerCognom + " " + segonCognom
        tvNaixement.text = dataNaixement + " (" + llocNaixement + ")"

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