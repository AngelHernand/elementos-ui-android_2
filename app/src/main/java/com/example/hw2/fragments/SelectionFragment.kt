package com.example.hw2.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.hw2.databinding.FragmentSelectionBinding

class SelectionFragment : Fragment() {
    private var _binding: FragmentSelectionBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSelectionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupListeners()
    }

    private fun setupListeners() {
        // Botón para mostrar selecciones
        binding.btnShowSelections.setOnClickListener {
            showSelections()
        }

        // Listeners para cambios en tiempo real (opcional)
        binding.switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Aquí podrías agregar lógica adicional
            }
        }

        binding.switchLocation.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Aquí podrías agregar lógica adicional
            }
        }

        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Aquí podrías agregar lógica adicional
            }
        }
    }

    private fun showSelections() {
        // Obtener selecciones de CheckBox
        val selectedFoods = mutableListOf<String>()
        if (binding.cbOption1.isChecked) selectedFoods.add("🍕 Pizza")
        if (binding.cbOption2.isChecked) selectedFoods.add("🍔 Hamburguesa")
        if (binding.cbOption3.isChecked) selectedFoods.add("🌮 Tacos")
        if (binding.cbOption4.isChecked) selectedFoods.add("🍜 Ramen")

        // Obtener selección de RadioButton
        val selectedPlatform = when (binding.radioGroup.checkedRadioButtonId) {
            binding.rbAndroid.id -> "🤖 Android"
            binding.rbIos.id -> "🍎 iOS"
            binding.rbWeb.id -> "🌐 Web"
            binding.rbDesktop.id -> "🖥️ Desktop"
            else -> "Ninguna"
        }

        // Obtener estado de los switches
        val notifications = if (binding.switchNotifications.isChecked) "Activadas" else "Desactivadas"
        val location = if (binding.switchLocation.isChecked) "Activada" else "Desactivada"
        val darkMode = if (binding.switchDarkMode.isChecked) "Activado" else "Desactivado"

        val result = """
            ☑️ RESUMEN DE SELECCIONES:
            
            📋 Comidas favoritas (CheckBox):
            ${if (selectedFoods.isNotEmpty()) selectedFoods.joinToString("\n") else "Ninguna seleccionada"}
            
            🔘 Plataforma preferida (RadioButton):
            $selectedPlatform
            
            🔄 Configuraciones (Switch):
            🔔 Notificaciones: $notifications
            📍 Ubicación: $location
            🌙 Modo oscuro: $darkMode
            
            ⚡ ¡Cambia las selecciones y presiona el botón nuevamente!
        """.trimIndent()

        binding.tvSelections.text = result
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}