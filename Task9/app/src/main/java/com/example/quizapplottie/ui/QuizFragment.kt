package com.example.quizapplottie.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.quizapplottie.QuizViewModel
import com.example.quizapplottie.R
import com.example.quizapplottie.databinding.FragmentQuizBinding

class QuizFragment : Fragment() {

    private var _binding: FragmentQuizBinding? = null
    private val binding get() = _binding!!

    private val vm: QuizViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentQuizBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (vm.currentQuestion == null) vm.startNewQuiz(5)

        render()

        binding.answersGroup.setOnCheckedChangeListener { _, checkedId ->
            val selected = when (checkedId) {
                R.id.rbA -> 0
                R.id.rbB -> 1
                R.id.rbC -> 2
                R.id.rbD -> 3
                else -> -1
            }
            if (selected == -1) return@setOnCheckedChangeListener

            val hasNext = vm.answer(selected)
            if (hasNext) {
                render()
            } else {
                val args = Bundle().apply {
                    putString("name", vm.userName)
                    putInt("score", vm.score)
                    putInt("total", vm.total)
                }
                findNavController().navigate(R.id.action_quizFragment_to_resultFragment, args)
            }
        }

        binding.btnRestart.setOnClickListener {
            vm.startNewQuiz(5)
            render()
        }
    }

    private fun render() {
        val q = vm.currentQuestion ?: return
        binding.tvProgress.text = getString(R.string.quiz_progress, vm.currentIndex + 1, vm.total)
        binding.tvQuestion.text = q.text
        binding.rbA.text = q.a
        binding.rbB.text = q.b
        binding.rbC.text = q.c
        binding.rbD.text = q.d
        binding.answersGroup.clearCheck()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
