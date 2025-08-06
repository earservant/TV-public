package com.example.tv.presentation.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tv.data.database.RoomInstance
import com.example.tv.data.datasource.LocalChannelDataSource
import com.example.tv.data.datasource.NetworkChannelDataSource
import com.example.tv.data.network.RetrofitBuilder
import com.example.tv.data.repository.ChannelRepositoryImpl
import com.example.tv.databinding.FragmentChannelListBinding
import com.example.tv.domain.model.Channel
import com.example.tv.domain.usecase.GetChannelUseCase
import com.example.tv.presentation.ui.adapters.ChannelsAdapter
import com.example.tv.presentation.ui.fragments.states.ChannelListUiState
import com.example.tv.presentation.ui.viewmodels.ChannelListViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ChannelListFragment : Fragment() {

    private var _binding: FragmentChannelListBinding? = null
    private val binding get() = _binding!!
    private var adapter: ChannelsAdapter? = null
    private val viewModel: ChannelListViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChannelListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                when (state) {
                    is ChannelListUiState.Data -> {
                        showChannels(channels = state.channels)
                    }

                    is ChannelListUiState.Error -> {
                        showError()
                    }

                    is ChannelListUiState.Loading -> {
                        showLoader()
                    }
                }
            }
        }
    }

    private fun showLoader() {
        binding.progressBar.visibility = View.VISIBLE
        binding.rvChannels.visibility = View.GONE
    }

    private fun showError() {
        Toast.makeText(context, "Error", Toast.LENGTH_SHORT).show()
    }

    private fun showChannels(channels: List<Channel>) {
        if (adapter == null) {
            adapter = ChannelsAdapter { channel -> onChannelClick(channel) }
            binding.rvChannels.adapter = adapter
            binding.rvChannels.layoutManager = LinearLayoutManager(context)
        }
        adapter!!.submitList(channels)
        binding.progressBar.visibility = View.GONE
        binding.rvChannels.visibility = View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        adapter = null
    }

    private fun onChannelClick(channel: Channel) {
        val action = ChannelListFragmentDirections.actionChannelListToPlayer(channel.id)
        findNavController().navigate(action)
    }
}

