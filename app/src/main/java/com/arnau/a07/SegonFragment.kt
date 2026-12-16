package com.arnau.a07

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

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
            estudi1 = it.getString(ARG_PARAM1)
            estudi2 = it.getString(ARG_PARAM2)
            estudi3 = it.getString(ARG_PARAM3)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // Vinculem els TextViews
        val view = inflater.inflate(R.layout.fragment_segon, container, false)
        val tvEstudi1 = view.findViewById<TextView>(R.id.tvEstudi1)
        val tvEstudi2 = view.findViewById<TextView>(R.id.tvEstudi2)
        val tvEstudi3 = view.findViewById<TextView>(R.id.tvEstudi3)

        // Assignem els valors formatant el text amb el contingunt rebut pel bundle
        tvEstudi1.text = estudi1
        tvEstudi2.text = estudi2
        tvEstudi3.text = estudi3

        // Carregar layout
        return view
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            SegonFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, estudi1)
                    putString(ARG_PARAM2, estudi2)
                    putString(ARG_PARAM2, estudi3)
                }
            }
    }
}