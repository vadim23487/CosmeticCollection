package com.example.cosmeticcollection.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.cosmeticcollection.CosmeticApplication
import com.example.cosmeticcollection.data.CosmeticItem
import com.example.cosmeticcollection.databinding.FragmentEditItemBinding
import com.example.cosmeticcollection.viewmodel.CollectionViewModel
import com.example.cosmeticcollection.viewmodel.CollectionViewModelFactory

class EditItemFragment : Fragment() {

    private var _binding: FragmentEditItemBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CollectionViewModel by viewModels {
        CollectionViewModelFactory((requireActivity().application as CosmeticApplication).repository)
    }

    private val args: EditItemFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditItemBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.getItem(args.itemId).observe(viewLifecycleOwner) { item ->
            if (item != null) {
                binding.textInputName.editText?.setText(item.name)
                binding.textInputBrand.editText?.setText(item.brand)
                binding.textInputType.editText?.setText(item.type)
                binding.textInputImageUrl.editText?.setText(item.imageUrl)

                binding.buttonSave.setOnClickListener {
                    val name = binding.textInputName.editText?.text.toString()
                    val brand = binding.textInputBrand.editText?.text.toString()
                    val type = binding.textInputType.editText?.text.toString()
                    val imageUrl = binding.textInputImageUrl.editText?.text.toString()

                    if (name.isNotBlank() && brand.isNotBlank() && type.isNotBlank()) {
                        viewModel.updateItem(
                            item.copy(
                                name = name,
                                brand = brand,
                                type = type,
                                imageUrl = imageUrl
                            )
                        )
                        findNavController().popBackStack()
                    }
                }

                binding.buttonDelete.setOnClickListener {
                    viewModel.deleteItem(args.itemId)
                    findNavController().popBackStack()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}