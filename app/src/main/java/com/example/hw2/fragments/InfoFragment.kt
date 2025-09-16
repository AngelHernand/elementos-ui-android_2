package com.example.hw2.fragments

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.hw2.databinding.FragmentInfoBinding
import java.text.SimpleDateFormat
import java.util.*

class InfoFragment : Fragment() {
    private var _binding: FragmentInfoBinding? = null
    private val binding get() = _binding!!
    
    private val handler = Handler(Looper.getMainLooper())
    private var updateTimeRunnable: Runnable? = null
    private var currentProgress = 50
    private var isLoading = false
    
    // Imágenes para cambiar en el ImageView
    private val imageResources = listOf(
        android.R.drawable.ic_menu_help,
        android.R.drawable.ic_menu_info_details,
        android.R.drawable.ic_menu_agenda,
        android.R.drawable.ic_menu_compass,
        android.R.drawable.ic_menu_preferences
    )
    private var currentImageIndex = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInfoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupClickListeners()
        startTimeUpdates()
        updateProgress()
    }

    private fun setupClickListeners() {
        // Cambiar imagen
        binding.btnChangeImage.setOnClickListener {
            changeImage()
        }

        // Controles de progreso
        binding.btnDecreaseProgress.setOnClickListener {
            if (!isLoading && currentProgress > 0) {
                currentProgress -= 10
                if (currentProgress < 0) currentProgress = 0
                updateProgress()
                showToast("➖ Progreso: $currentProgress%")
            }
        }

        binding.btnIncreaseProgress.setOnClickListener {
            if (!isLoading && currentProgress < 100) {
                currentProgress += 10
                if (currentProgress > 100) currentProgress = 100
                updateProgress()
                showToast("➕ Progreso: $currentProgress%")
            }
        }

        // Simular carga automática
        binding.btnSimulateLoading.setOnClickListener {
            if (!isLoading) {
                simulateLoading()
            } else {
                showToast("⏳ Ya hay una carga en progreso...")
            }
        }
    }

    private fun startTimeUpdates() {
        updateTimeRunnable = object : Runnable {
            override fun run() {
                updateDynamicText()
                handler.postDelayed(this, 1000) // Actualizar cada segundo
            }
        }
        handler.post(updateTimeRunnable!!)
    }

    private fun updateDynamicText() {
        val currentTime = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
        binding.tvDynamic.text = "⏰ Tiempo actual: $currentTime"
    }

    private fun changeImage() {
        currentImageIndex = (currentImageIndex + 1) % imageResources.size
        binding.ivChangeable.setImageResource(imageResources[currentImageIndex])
        
        val imageNames = listOf("Ayuda", "Información", "Agenda", "Brújula", "Preferencias")
        showToast("🖼️ Imagen cambiada: ${imageNames[currentImageIndex]}")
    }

    private fun updateProgress() {
        binding.progressBarHorizontal.progress = currentProgress
        binding.tvProgress.text = "Progreso: $currentProgress%"
    }

    private fun simulateLoading() {
        isLoading = true
        currentProgress = 0
        updateProgress()
        
        binding.btnSimulateLoading.text = "⏳ Cargando..."
        binding.btnSimulateLoading.isEnabled = false
        binding.btnDecreaseProgress.isEnabled = false
        binding.btnIncreaseProgress.isEnabled = false

        showToast("🚀 Iniciando carga automática...")

        val loadingRunnable = object : Runnable {
            override fun run() {
                if (currentProgress < 100) {
                    currentProgress += 2
                    updateProgress()
                    handler.postDelayed(this, 50) // Actualizar cada 50ms
                } else {
                    // Carga completada
                    isLoading = false
                    binding.btnSimulateLoading.text = "🚀 Simular Carga Automática"
                    binding.btnSimulateLoading.isEnabled = true
                    binding.btnDecreaseProgress.isEnabled = true
                    binding.btnIncreaseProgress.isEnabled = true
                    showToast("✅ ¡Carga completada!")
                }
            }
        }
        
        handler.postDelayed(loadingRunnable, 100)
    }

    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        updateTimeRunnable?.let { handler.removeCallbacks(it) }
        _binding = null
    }
}