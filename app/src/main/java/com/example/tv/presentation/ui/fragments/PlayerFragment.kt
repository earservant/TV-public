package com.example.tv.presentation.ui.fragments

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.widget.Toast
import androidx.annotation.OptIn
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.hls.HlsMediaSource
import com.example.tv.data.database.RoomInstance
import com.example.tv.data.datasource.LocalChannelDataSource
import com.example.tv.data.datasource.NetworkChannelDataSource
import com.example.tv.data.network.RetrofitBuilder
import com.example.tv.data.repository.ChannelRepositoryImpl
import com.example.tv.databinding.FragmentPlayerBinding
import com.example.tv.domain.usecase.GetChannelUseCase
import com.example.tv.presentation.ui.fragments.states.PlayerUiState
import com.example.tv.presentation.ui.viewmodels.PlayerViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
@AndroidEntryPoint
class PlayerFragment : Fragment() {
    private var _binding: FragmentPlayerBinding? = null
    private val binding get() = _binding!!
    private lateinit var exoPlayer: ExoPlayer
    private val viewModel: PlayerViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlayerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Получаем channelId из аргументов
        val channelId = arguments?.getInt("channelId") ?: run {
            Toast.makeText(context, "ChannelId отсутствует", Toast.LENGTH_SHORT).show()
            return
        }
        viewModel.init(channelId = channelId)

        // Наблюдаем за состоянием плеера
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                when (state) {
                    is PlayerUiState.Loading -> {
                        showLoader()
                    }
                    is PlayerUiState.Data -> {
                        setupPlayer(state.streamUrl)
                    }
                    is PlayerUiState.Error -> {
                        showError()
                    }
                }
            }
        }
    }

    @OptIn(UnstableApi::class)
    private fun setupPlayer(streamUrl: String) {
        hideSystemUI()
        exoPlayer = ExoPlayer.Builder(requireContext()).build()
        binding.playerView.player = exoPlayer
        val mediaSource = HlsMediaSource.Factory(
            DefaultHttpDataSource.Factory()
        ).createMediaSource(MediaItem.fromUri(streamUrl))
        exoPlayer.setMediaSource(mediaSource)
        exoPlayer.prepare()
        exoPlayer.play()
        binding.progressBar.visibility = View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        if (::exoPlayer.isInitialized) {
            exoPlayer.release()
        }
        _binding = null
        showSystemUI()
    }

    private fun showError() {
        Toast.makeText(context, "Error", Toast.LENGTH_SHORT).show()
    }

    private fun showLoader() {
        binding.progressBar.visibility = View.VISIBLE
    }

    private fun hideSystemUI() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            requireActivity().window.decorView.windowInsetsController?.let { controller ->
                controller.hide(WindowInsets.Type.systemBars())
                controller.systemBarsBehavior =
                    WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            }
        } else {
            @Suppress("DEPRECATION")
            requireActivity().window.decorView.systemUiVisibility = (
                    View.SYSTEM_UI_FLAG_FULLSCREEN or
                            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                    )
        }
    }

    private fun showSystemUI() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            requireActivity().window.decorView.windowInsetsController?.show(WindowInsets.Type.systemBars())
        } else {
            @Suppress("DEPRECATION")
            requireActivity().window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_VISIBLE
        }
    }
}