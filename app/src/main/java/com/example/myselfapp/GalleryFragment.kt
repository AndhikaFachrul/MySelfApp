package com.example.myselfapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import com.example.myselfapp.databinding.FragmentGalleryBinding

class GalleryFragment : Fragment() {

    private var _binding: FragmentGalleryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGalleryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val galleryImages = listOf(
            R.drawable.gallery_1, R.drawable.gallery_2
        )

        // Setup RecyclerView dengan 2 kolom
        binding.rvGallery.layoutManager = GridLayoutManager(context, 2)
        binding.rvGallery.adapter = GalleryAdapter(galleryImages)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}