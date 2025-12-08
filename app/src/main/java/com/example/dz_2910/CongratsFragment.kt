package com.example.dz_2910

import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.airbnb.lottie.LottieDrawable
import com.example.dz_2910.databinding.FragmentCongratsBinding


class CongratsFragment : Fragment() {
    private var _binding: FragmentCongratsBinding? = null // nullable ссылка
    // Эта property валидна только между onCreateView и onDestroyView
    private val binding get() = _binding!! // безопасный геттер

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentCongratsBinding.inflate(inflater, container, false)
        // 2. Возвращаем корневую View
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val points : String = readStringFromPrefs(context, "points")
        val pointsView = binding.pointsView
        pointsView.setText("Поздравляем, вы набрали ${points} баллов!!!!")
        val anime1 = binding.animationView
        val anime2 = binding.animationView1

        if (points.toInt() <= 1)
        {
            anime1.setAnimation(R.raw.cry)
        }
        else if (points.toInt() >=2 && points.toInt() <= 3)
        {
            anime1.setAnimation(R.raw.stare)
        }
        else
        {
            anime2.repeatMode = LottieDrawable.RESTART
            anime2.playAnimation()
        }
    }
    companion object {
        @JvmStatic
        fun newInstance() =
            CongratsFragment().apply {
            }
    }
}