package com.example.userprofile_registration.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.userprofile_registration.R
import com.example.userprofile_registration.databinding.ActivityProfileBinding
import com.example.userprofile_registration.model.Profile
import com.example.userprofile_registration.viewmodel.ProfileViewModel
import com.example.userprofile_registration.viewmodel.ProfileViewModelFactory
import kotlinx.coroutines.launch

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding
    private val viewModel: ProfileViewModel by viewModels { ProfileViewModelFactory(application) }
    private var profileId: Long = -1L
    private var profile: Profile? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        profileId = intent.getLongExtra("profile_id", -1L)

        if (profileId == -1L) {
            finish()
            return
        }

        lifecycleScope.launch {
            profile = viewModel.getProfileById(profileId)
            profile?.let { p ->
                binding.tvName.text = p.name
                binding.tvEmail.text = p.email
                binding.tvDob.text = p.dob
                binding.tvDistrict.text = p.district
                binding.tvMobile.text = p.mobile
            }
        }

        binding.btnEdit.setOnClickListener {
            val i = Intent(this, AddProfileActivity::class.java).apply {
                putExtra("profile_id", profileId)
            }
            startActivity(i)
        }

        binding.btnDelete.setOnClickListener {
            profile?.let { p ->
                AlertDialog.Builder(this)
                    .setTitle("Delete")
                    .setMessage("Delete ${p.name}?")
                    .setPositiveButton("Yes") { _, _ ->
                        viewModel.delete(p) { finish() }
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // refresh in case of edit
        if (profileId != -1L) {
            lifecycleScope.launch {
                profile = viewModel.getProfileById(profileId)
                profile?.let { p ->
                    binding.tvName.text = p.name
                    binding.tvEmail.text = p.email
                    binding.tvDob.text = p.dob
                    binding.tvDistrict.text = p.district
                    binding.tvMobile.text = p.mobile
                }
            }
        }
    }
}
