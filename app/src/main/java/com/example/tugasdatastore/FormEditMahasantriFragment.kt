package com.example.tugasdatastore

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.ViewModelProvider
import com.example.tugasdatastore.databinding.FormEditMahasantriBinding

class FormEditMahasantriFragment : DialogFragment() {
    private var _binding: FormEditMahasantriBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FormEditMahasantriBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val pref = SettingPreferences.getInstance(requireContext().dataStore)
        val mainViewModel = ViewModelProvider(requireActivity(), ViewModelFactory(pref))[MainViewModel::class.java]

        binding.btnCancel.setOnClickListener {
            dismiss()
        }

        binding.btnSave.setOnClickListener {
            val name = binding.etName.text.toString()
            val age = binding.etAge.text.toString()
            val email = binding.etEmail.text.toString()

            if (name.isNotEmpty() && age.isNotEmpty() && email.isNotEmpty()) {
                val dataSantri = "$name,$age,$email"
                mainViewModel.saveMahasantri(dataSantri)
                dismiss()
            } else {
                if (name.isEmpty()) binding.etName.error = "Nama tidak boleh kosong"
                if (age.isEmpty()) binding.etAge.error = "Umur tidak boleh kosong"
                if (email.isEmpty()) binding.etEmail.error = "Email tidak boleh kosong"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}