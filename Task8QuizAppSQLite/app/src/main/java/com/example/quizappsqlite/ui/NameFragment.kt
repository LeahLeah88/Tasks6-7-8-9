package com.example.quizappsqlite.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.quizappsqlite.Prefs
import com.example.quizappsqlite.QuizViewModel
import com.example.quizappsqlite.R
import com.example.quizappsqlite.databinding.FragmentNameBinding

class NameFragment : Fragment() {

    private var _binding: FragmentNameBinding? = null
    private val binding get() = _binding!!

    private val vm: QuizViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentNameBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.etName.setText(vm.userName)

        binding.btnStart.setOnClickListener {
            val name = binding.etName.text?.toString().orEmpty().trim()
            if (name.isBlank()) {
                binding.tilName.error = getString(R.string.error_required)
                return@setOnClickListener
            }
            binding.tilName.error = null

            vm.userName = name
            Prefs.saveName(requireContext(), name) // ✅ SharedPreferences

            vm.startNewQuiz(minQuestions = 5)      // ✅ SQLite questions
            findNavController().navigate(R.id.action_nameFragment_to_quizFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
