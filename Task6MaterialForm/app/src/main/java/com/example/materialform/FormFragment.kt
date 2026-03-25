package com.example.materialform

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.materialform.databinding.FragmentFormBinding

class FormFragment : Fragment() {

    private var _binding: FragmentFormBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSubmit.setOnClickListener {
            val name = binding.etName.text?.toString().orEmpty().trim()
            val email = binding.etEmail.text?.toString().orEmpty().trim()
            val password = binding.etPassword.text?.toString().orEmpty()
            val about = binding.etAbout.text?.toString().orEmpty().trim()

            // Simple validation (Material-like UX: show error on TextInputLayout)
            var ok = true

            if (name.isBlank()) {
                binding.tilName.error = getString(R.string.error_required)
                ok = false
            } else binding.tilName.error = null

            if (email.isBlank()) {
                binding.tilEmail.error = getString(R.string.error_required)
                ok = false
            } else binding.tilEmail.error = null

            if (password.length < 6) {
                binding.tilPassword.error = getString(R.string.error_password)
                ok = false
            } else binding.tilPassword.error = null

            if (!ok) return@setOnClickListener

            Toast.makeText(
                requireContext(),
                getString(R.string.toast_submitted, name, email, about.ifBlank { "—" }),
                Toast.LENGTH_LONG
            ).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance() = FormFragment()
    }
}
