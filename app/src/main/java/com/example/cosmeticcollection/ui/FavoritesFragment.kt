package com.example.cosmeticcollection.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.cosmeticcollection.CosmeticApplication
import com.example.cosmeticcollection.databinding.FragmentFavoritesBinding
import com.example.cosmeticcollection.viewmodel.CollectionViewModel
import com.example.cosmeticcollection.viewmodel.CollectionViewModelFactory

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CollectionViewModel by viewModels {
        CollectionViewModelFactory((requireActivity().application as CosmeticApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = CosmeticAdapter(
            onItemClicked = { itemId ->
                val action = FavoritesFragmentDirections.actionFavoritesFragmentToEditItemFragment(itemId)
                findNavController().navigate(action)
            },
            onFavoriteClicked = { item ->
                viewModel.toggleFavorite(item)
            }
        )

        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())

        viewModel.favoriteCollection.observe(viewLifecycleOwner) { favorites ->
            adapter.submitList(favorites)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}