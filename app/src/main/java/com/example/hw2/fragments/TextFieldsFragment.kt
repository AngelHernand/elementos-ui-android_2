package com.example.hw2.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.hw2.databinding.FragmentTextFieldsBinding

class TextFieldsFragment : Fragment() {
    private var _binding: FragmentTextFieldsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTextFieldsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Configurar el botón para mostrar contenido
        binding.btnShowContent.setOnClickListener {
            showFieldsContent()
        }
    }

    private fun showFieldsContent() {
        val basicText = binding.etBasic.text.toString()
        val emailText = binding.etEmail.text.toString()
        val passwordText = binding.etPassword.text.toString()
        val numberText = binding.etNumber.text.toString()
        val multilineText = binding.etMultiline.text.toString()

        val result = """
            📝 CONTENIDO DE LOS CAMPOS:
            
            Texto básico: ${if (basicText.isNotEmpty()) basicText else "[vacío]"}
            
            Email: ${if (emailText.isNotEmpty()) emailText else "[vacío]"}
            
            Contraseña: ${if (passwordText.isNotEmpty()) "*".repeat(passwordText.length) else "[vacío]"}
            
            Número: ${if (numberText.isNotEmpty()) numberText else "[vacío]"}
            
            Texto multilínea: 
            ${if (multilineText.isNotEmpty()) multilineText else "[vacío]"}
            
            ⚡ ¡Edita los campos y presiona el botón nuevamente!
        """.trimIndent()

        binding.tvResult.text = result
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}