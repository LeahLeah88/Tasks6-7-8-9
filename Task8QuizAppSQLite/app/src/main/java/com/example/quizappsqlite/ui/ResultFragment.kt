package com.example.quizappsqlite.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.quizappsqlite.R
import com.example.quizappsqlite.databinding.FragmentResultBinding

class ResultFragment : Fragment() {

    private var _binding: FragmentResultBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val name = arguments?.getString("name").orEmpty()
        val score = arguments?.getInt("score") ?: 0
        val total = arguments?.getInt("total") ?: 0

        binding.tvTitle.text = getString(R.string.result_title, name.ifBlank { "Пользователь" })
        binding.tvScore.text = getString(R.string.result_score, score, total)

        binding.btnAgain.setOnClickListener {
            findNavController().navigate(R.id.action_resultFragment_to_nameFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
