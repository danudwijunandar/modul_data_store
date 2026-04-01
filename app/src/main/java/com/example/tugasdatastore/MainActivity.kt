package com.example.tugasdatastore

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.ViewModelProvider
import com.example.tugasdatastore.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {
    private val binding by lazy { ActivityMainBinding.inflate(layoutInflater) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        val pref = SettingPreferences.getInstance(application.dataStore)
        val mainViewModel = ViewModelProvider(this, ViewModelFactory(pref))[MainViewModel::class.java]

        mainViewModel.getThemeSettings().observe(this) { isDarkModeActive: Boolean ->
            if (isDarkModeActive) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                binding.switchTheme.isChecked = true
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                binding.switchTheme.isChecked = false
            }
        }
        mainViewModel.getMahasantri().observe(this) { dataMahasantri ->
            if (dataMahasantri.isNotEmpty()) {
                val data = dataMahasantri.split(",")
                if (data.size == 3) {
                    binding.tvName.text = data[0]
                    binding.tvAge.text = data[1]
                    binding.tvEmail.text = data[2]
                }
            } else {
                binding.tvName.text = ""
                binding.tvAge.text = ""
                binding.tvEmail.text = ""
            }
        }
        binding.switchTheme.setOnCheckedChangeListener { _, isChecked ->
            mainViewModel.saveThemeSetting(isChecked)
        }
        binding.btnEdit.setOnClickListener {
            val fragment = FormEditMahasantriFragment()
            fragment.show(supportFragmentManager, "FormEditMahasantriFragment")
        }
    }
}