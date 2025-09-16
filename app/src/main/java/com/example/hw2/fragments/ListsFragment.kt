package com.example.hw2.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.hw2.adapters.ListAdapter
import com.example.hw2.data.ListItem
import com.example.hw2.databinding.FragmentListsBinding

class ListsFragment : Fragment() {
    private var _binding: FragmentListsBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: ListAdapter
    private val items = mutableListOf<ListItem>()
    private var nextId = 1

    // Datos de ejemplo para generar elementos
    private val sampleIcons = listOf("📱", "💻", "⌚", "🎧", "📷", "🖱️", "⌨️", "🖥️", "💡", "🔋")
    private val sampleTitles = listOf(
        "Smartphone", "Laptop", "Smartwatch", "Audífonos", "Cámara",
        "Mouse", "Teclado", "Monitor", "Bombilla LED", "Batería"
    )
    private val sampleDescriptions = listOf(
        "Dispositivo móvil inteligente",
        "Computadora portátil",
        "Reloj inteligente con múltiples funciones",
        "Audífonos de alta calidad",
        "Cámara digital profesional",
        "Mouse inalámbrico ergonómico",
        "Teclado mecánico",
        "Monitor 4K de alta resolución",
        "Bombilla LED inteligente",
        "Batería recargable"
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupClickListeners()
        updateUI()
    }

    private fun setupRecyclerView() {
        adapter = ListAdapter(items) { item ->
            removeItem(item)
        }
        
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun setupClickListeners() {
        binding.btnAddItem.setOnClickListener {
            addRandomItem()
        }

        binding.btnClearList.setOnClickListener {
            clearList()
        }
    }

    private fun addRandomItem() {
        val randomIndex = (0 until sampleIcons.size).random()
        val newItem = ListItem(
            id = nextId++,
            icon = sampleIcons[randomIndex],
            title = "${sampleTitles[randomIndex]} #$nextId",
            description = sampleDescriptions[randomIndex]
        )
        
        adapter.addItem(newItem)
        updateUI()
        
        Toast.makeText(
            requireContext(),
            "➕ Elemento agregado: ${newItem.title}",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun removeItem(item: ListItem) {
        adapter.removeItem(item)
        updateUI()
        
        Toast.makeText(
            requireContext(),
            "🗑️ Elemento eliminado: ${item.title}",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun clearList() {
        if (items.isNotEmpty()) {
            adapter.clearItems()
            updateUI()
            
            Toast.makeText(
                requireContext(),
                "🧹 Lista limpiada",
                Toast.LENGTH_SHORT
            ).show()
        } else {
            Toast.makeText(
                requireContext(),
                "La lista ya está vacía",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun updateUI() {
        val itemCount = items.size
        binding.tvItemCount.text = "Elementos en la lista: $itemCount"
        
        // Mostrar/ocultar mensaje de lista vacía
        if (itemCount == 0) {
            binding.recyclerView.visibility = View.GONE
            binding.tvEmptyMessage.visibility = View.VISIBLE
        } else {
            binding.recyclerView.visibility = View.VISIBLE
            binding.tvEmptyMessage.visibility = View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}