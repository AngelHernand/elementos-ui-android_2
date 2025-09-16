package com.example.hw2.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.hw2.databinding.FragmentButtonsBinding

class ButtonsFragment : Fragment() {
    private var _binding: FragmentButtonsBinding? = null
    private val binding get() = _binding!!
    private var clickCounter = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentButtonsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupClickListeners()
        updateCounter()
    }

    private fun setupClickListeners() {
        // Botón básico
        binding.btnBasic.setOnClickListener {
            incrementCounter()
            showToast("¡Botón básico presionado!")
        }

        // Material Button
        binding.btnMaterial.setOnClickListener {
            incrementCounter()
            showToast("¡Material Button presionado!")
        }

        // Botón con icono
        binding.btnWithIcon.setOnClickListener {
            incrementCounter()
            showToast("¡Botón con icono presionado!")
        }

        // Botón outlined
        binding.btnOutlined.setOnClickListener {
            incrementCounter()
            showToast("¡Botón outlined presionado!")
        }

        // Botón de texto
        binding.btnText.setOnClickListener {
            incrementCounter()
            showToast("¡Botón de texto presionado!")
        }

        // ImageButtons
        binding.imgBtnLike.setOnClickListener {
            incrementCounter()
            showToast("💾 Guardado!")
        }

        binding.imgBtnShare.setOnClickListener {
            incrementCounter()
            showToast("📤 Compartir!")
        }

        binding.imgBtnDelete.setOnClickListener {
            incrementCounter()
            showToast("🗑️ Eliminar!")
        }

        // Floating Action Button
        binding.fab.setOnClickListener {
            incrementCounter()
            showToast("➕ FAB presionado!")
        }

        // Botón de reset
        binding.btnReset.setOnClickListener {
            clickCounter = 0
            updateCounter()
            showToast("🔄 Contador reseteado!")
        }
    }

    private fun incrementCounter() {
        clickCounter++
        updateCounter()
    }

    private fun updateCounter() {
        binding.tvClickCounter.text = "Total de clics: $clickCounter"
    }

    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}