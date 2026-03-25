package com.example.quizapplottie.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.quizapplottie.Prefs
import com.example.quizapplottie.QuizViewModel
import com.example.quizapplottie.R
import com.example.quizapplottie.databinding.FragmentNameBinding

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

        // ✅ restore saved name
        binding.etName.setText(vm.userName)

        // ✅ Lottie starts from XML (autoPlay), but we also ensure play
        binding.lottieWelcome.playAnimation()

        binding.btnStart.setOnClickListener {
            val name = binding.etName.text?.toString().orEmpty().trim()
            if (name.isBlank()) {
                binding.tilName.error = getString(R.string.error_required)
                return@setOnClickListener
            }
            binding.tilName.error = null

            vm.userName = name
            Prefs.saveName(requireContext(), name)

            vm.startNewQuiz(minQuestions = 5)
            findNavController().navigate(R.id.action_nameFragment_to_quizFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
