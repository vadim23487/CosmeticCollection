package com.example.cosmeticcollection.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.cosmeticcollection.CosmeticApplication
import com.example.cosmeticcollection.data.CosmeticItem
import com.example.cosmeticcollection.databinding.FragmentAddItemBinding
import com.example.cosmeticcollection.viewmodel.CollectionViewModel
import com.example.cosmeticcollection.viewmodel.CollectionViewModelFactory

class AddItemFragment : Fragment() {

    private var _binding: FragmentAddItemBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CollectionViewModel by viewModels {
        CollectionViewModelFactory((requireActivity().application as CosmeticApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddItemBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonSave.setOnClickListener {
            val name = binding.textInputName.editText?.text.toString()
            val brand = binding.textInputBrand.editText?.text.toString()
            val type = binding.textInputType.editText?.text.toString()
            val imageUrl = binding.textInputImageUrl.editText?.text.toString()

            if (name.isNotBlank() && brand.isNotBlank() && type.isNotBlank()) {
                viewModel.addItem(
                    CosmeticItem(
                        name = name,
                        brand = brand,
                        type = type,
                        imageUrl = imageUrl
                    )
                )
                findNavController().popBackStack()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}