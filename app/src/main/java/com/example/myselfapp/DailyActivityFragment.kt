package com.example.myselfapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myselfapp.databinding.FragmentDailyActivityBinding

class DailyActivityFragment : Fragment() {

    private var _binding: FragmentDailyActivityBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDailyActivityBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Data dummy untuk aktivitas harian
        val dailyActivities = listOf(
            DailyActivity("Menyiapkan bahan makan diet untuk satu hari", R.drawable.activity_image_1),
            DailyActivity("Membantu orang tua", R.drawable.activity_image_2),
            DailyActivity("Menambah ilmu baru", R.drawable.activity_image_3),
        )

        // Setup RecyclerView
        binding.rvDailyActivity.layoutManager = LinearLayoutManager(context)
        binding.rvDailyActivity.adapter = DailyActivityAdapter(dailyActivities)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}