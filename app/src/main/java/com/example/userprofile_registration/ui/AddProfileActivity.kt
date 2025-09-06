package com.example.userprofile_registration.ui

import android.os.Bundle
import android.text.TextUtils
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.userprofile_registration.R
import com.example.userprofile_registration.databinding.ActivityAddProfileBinding
import com.example.userprofile_registration.model.Profile
import com.example.userprofile_registration.viewmodel.ProfileViewModel
import com.example.userprofile_registration.viewmodel.ProfileViewModelFactory
import kotlinx.coroutines.launch

class AddProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddProfileBinding
    private val viewModel: ProfileViewModel by viewModels { ProfileViewModelFactory(application) }
    private var editingId: Long? = null
    private var editingProfile: Profile? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        editingId = intent.getLongExtra("profile_id", -1L).takeIf { it != -1L }

        editingId?.let { id ->
            // load profile async
            lifecycleScope.launch {
                val p = viewModel.getProfileById(id)
                p?.let {
                    editingProfile = it
                    binding.etName.setText(it.name)
                    binding.etEmail.setText(it.email)
                    binding.etDob.setText(it.dob)
                    binding.etDistrict.setText(it.district)
                    binding.etMobile.setText(it.mobile)
                }
            }
        }

        binding.btnSave.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val dob = binding.etDob.text.toString().trim()
            val district = binding.etDistrict.text.toString().trim()
            val mobile = binding.etMobile.text.toString().trim()

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email)) {
                Toast.makeText(this, "Please enter name and email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (editingProfile != null) {
                editingProfile!!.apply {
                    this.name = name
                    this.email = email
                    this.dob = dob
                    this.district = district
                    this.mobile = mobile
                }
                viewModel.update(editingProfile!!) {
                    Toast.makeText(this, "Profile updated", Toast.LENGTH_SHORT).show()
                    finish()
                }
            } else {
                val newProfile = Profile(
                    name = name,
                    email = email,
                    dob = dob,
                    district = district,
                    mobile = mobile
                )
                viewModel.insert(newProfile) { id ->
                    runOnUiThread {
                        Toast.makeText(this, "Saved (id=$id)", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
            }
        }
    }
}