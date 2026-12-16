package com.arnau.a07

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import androidx.fragment.app.add
import androidx.fragment.app.commit
import androidx.fragment.app.replace
import com.arnau.a07.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        binding.navMenu.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.itemFragment1 -> {
                    val bundle = bundleOf("nom" to "Arnau", "primerCognom" to "Puig", "segonCognom" to "Casellas",
                                "dataNaixement" to "31/10/2007", "llocNaixement" to "Girona")
                    supportFragmentManager.commit {
                        setReorderingAllowed(true)
                        replace<PrimerFragment>(
                            containerViewId = R.id.fragmentContainer,
                            args = bundle
                        )
                    }
                    return@setOnItemSelectedListener true
                }

                R.id.itemFragment2 -> {
                    val bundle = bundleOf("estudi1" to "Cicle superior de DAM - IES Rafael Campalans (2025-2027)",
                                                  "estudi2" to "Cicle mitjà de SMX - IES Rafael Campalans (2023-2025)",
                                                  "estudi3" to "ESO - IES Rafael Campalans (2019-2023")
                    supportFragmentManager.commit {
                        setReorderingAllowed(true)
                        replace<SegonFragment>(R.id.fragmentContainer, args = bundle)
                    }
                    return@setOnItemSelectedListener true
                }

                R.id.itemFragment3 -> {
                    val bundle = bundleOf("feina1" to "Auxiliar de TI (nov. 2024 - may. 2025 )",
                                                  "feina2" to "Manobre - (jun. 2026 - sep. 2026)")
                    supportFragmentManager.commit {
                        setReorderingAllowed(true)
                        replace<TercerFragment>(R.id.fragmentContainer, args = bundle)
                    }
                    return@setOnItemSelectedListener true
                }
            }
            false
        }
        val bundle = bundleOf("nom" to "Arnau", "primerCognom" to "Puig", "segonCognom" to "Casellas",
                    "dataNaixement" to "31/10/2007", "llocNaixement" to "Girona")
        supportFragmentManager.commit {
            setReorderingAllowed(true)
            add<PrimerFragment>(R.id.fragmentContainer, args = bundle)
        }
    }
    }