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
                    val bundle =
                        bundleOf("Param1" to "Prova pas de parametres", "Param2" to "parametre 2")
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
                    val bundle = bundleOf("Param1" to "paramatre 3", "Param2" to "parametre 4")
                    supportFragmentManager.commit {
                        setReorderingAllowed(true)
                        replace<SegonFragment>(R.id.fragmentContainer, args = bundle)
                    }
                    return@setOnItemSelectedListener true
                }

                R.id.itemFragment3 -> {
                    val bundle = bundleOf("Param1" to "paramatre 1", "Param5" to "parametre 6")
                    supportFragmentManager.commit {
                        setReorderingAllowed(true)
                        replace<TercerFragment>(R.id.fragmentContainer, args = bundle)
                    }
                    return@setOnItemSelectedListener true
                }
            }
            false
        }
        val bundle = bundleOf("Param1" to "paramatre 1", "Param2" to "parametre 2")
        supportFragmentManager.commit {
            setReorderingAllowed(true)
            add<PrimerFragment>(R.id.fragmentContainer, args = bundle)
        }
    }
    }