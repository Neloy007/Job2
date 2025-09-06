package com.example.userprofile_registration.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.userprofile_registration.R
import com.example.userprofile_registration.adapter.ProfileAdapter
import com.example.userprofile_registration.databinding.ActivityProfileListBinding
import com.example.userprofile_registration.model.Profile
import com.example.userprofile_registration.viewmodel.ProfileViewModel
import com.example.userprofile_registration.viewmodel.ProfileViewModelFactory

class ProfileListActivity : AppCompatActivity(), ProfileAdapter.Listener {
    private lateinit var binding: ActivityProfileListBinding
    private val viewModel: ProfileViewModel by viewModels { ProfileViewModelFactory(application) }
    private lateinit var adapter: ProfileAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ProfileAdapter(listener = this)
        binding.recycler.layoutManager = LinearLayoutManager(this)
        binding.recycler.adapter = adapter

        binding.fabAdd.setOnClickListener {
            val i = Intent(this, AddProfileActivity::class.java)
            startActivity(i)
        }

        viewModel.allProfiles.observe(this) { list ->
            adapter.updateList(list)
            binding.tvTotal.text = "Total Profiles: ${list.size}"
        }

        // Also show LiveData count (alternative)
        viewModel.totalCount.observe(this) { count ->
            // this mirrors the same info, but keeps both approaches present if needed
        }
    }

    override fun onItemClicked(profile: Profile) {
        val i = Intent(this, ProfileActivity::class.java).apply {
            putExtra("profile_id", profile.id)
        }
        startActivity(i)
    }

    override fun onEditClicked(profile: Profile) {
        val i = Intent(this, AddProfileActivity::class.java).apply {
            putExtra("profile_id", profile.id)
        }
        startActivity(i)
    }

    override fun onDeleteClicked(profile: Profile) {
        AlertDialog.Builder(this)
            .setTitle("Delete")
            .setMessage("Delete ${profile.name}?")
            .setPositiveButton("Yes") { _, _ ->
                viewModel.delete(profile) {}
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}