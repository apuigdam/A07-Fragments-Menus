package com.arnau.a07

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import androidx.fragment.app.add
import androidx.fragment.app.commit
import androidx.fragment.app.replace
import com.arnau.a07.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding // Declarem el binding amb lateinit perquè l'inicialitzarem més tard

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        binding.navMenu.setOnItemSelectedListener {
            when (it.itemId) { // when equival al switch amb C#
                // PrimerFragment
                R.id.itemFragment1 -> {
                    // Creem el bundle amb la info, el bundle és com el paquet d'informació que li passem al nou fragment
                    val bundle = bundleOf(
                        "nom" to "Arnau", "primerCognom" to "Puig", "segonCognom" to "Casellas",
                        "dataNaixement" to "31/10/2007", "llocNaixement" to "Girona"
                    )
                    supportFragmentManager.commit {
                        setReorderingAllowed(true) // Optimitzar
                        replace<PrimerFragment>( // Substituïm el fragment que hi ha ara al container per PrimerFragment passatn-li el bundle
                            containerViewId = R.id.fragmentContainer,
                            args = bundle
                        )
                    }
                    return@setOnItemSelectedListener true
                }
                // SegonFragment
                R.id.itemFragment2 -> {
                    // Creem el bundle amb els estudis
                    val bundle = bundleOf(
                        "estudi1" to "Cicle superior de DAM - IES Rafael Campalans (2025-2027)",
                        "estudi2" to "Cicle mitjà de SMX - IES Rafael Campalans (2023-2025)",
                        "estudi3" to "ESO - IES Rafael Campalans (2019-2023)"
                    )
                    supportFragmentManager.commit {
                        setReorderingAllowed(true)
                        replace<SegonFragment>(R.id.fragmentContainer, args = bundle)
                    }
                    return@setOnItemSelectedListener true
                }
                // TercerFragment
                R.id.itemFragment3 -> {
                    // Creem el bundle amb les feines
                    val bundle = bundleOf(
                        "feina1" to "Auxiliar de TI (nov. 2024 - may. 2025)",
                        "feina2" to "Manobre (jun. 2026 - sep. 2026)"
                    )
                    supportFragmentManager.commit {
                        setReorderingAllowed(true)
                        replace<TercerFragment>(R.id.fragmentContainer, args = bundle)
                    }
                    return@setOnItemSelectedListener true
                }
            }
            false
        }

        // Carreguem PrimerFragment per defecte
        val bundle = bundleOf(
            "nom" to "Arnau", "primerCognom" to "Puig", "segonCognom" to "Casellas",
            "dataNaixement" to "31/10/2007", "llocNaixement" to "Girona"
        )
        supportFragmentManager.commit {
            setReorderingAllowed(true)
            add<PrimerFragment>(
                R.id.fragmentContainer,
                args = bundle
            ) // Afegim el PrimerFragment al container
        }
    }
}