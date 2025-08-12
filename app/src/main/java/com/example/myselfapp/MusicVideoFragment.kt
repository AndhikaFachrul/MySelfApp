package com.example.myselfapp

import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.MediaController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myselfapp.databinding.FragmentMusicVideoBinding

class MusicVideoFragment : Fragment() {

    private var _binding: FragmentMusicVideoBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMusicVideoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Di dalam onViewCreated di MusicVideoFragment.kt
        val musicList = listOf(
            Music("Mangu", "twntyfour"),
            Music("Nina", "feast"),
            Music("Komang", "Raim Laode")
        )
        binding.rvMusic.layoutManager = LinearLayoutManager(context)
        binding.rvMusic.adapter = MusicAdapter(musicList)

        // Setup video player
        val videoPath = "android.resource://" + requireActivity().packageName + "/" + R.raw.sample_video
        val uri = Uri.parse(videoPath)
        binding.videoView.setVideoURI(uri)

        val mediaController = MediaController(requireContext())
        binding.videoView.setMediaController(mediaController)
        mediaController.setAnchorView(binding.videoView)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}