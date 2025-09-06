package com.example.userprofile_registration.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.userprofile_registration.database.AppDatabase
import com.example.userprofile_registration.model.Profile
import com.example.userprofile_registration.repository.ProfileRepository
import kotlinx.coroutines.launch

class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ProfileRepository
    val allProfiles: LiveData<List<Profile>>
    val totalCount: LiveData<Int>

    init {
        val dao = AppDatabase.getDatabase(application).profileDao()
        repository = ProfileRepository(dao)
        allProfiles = repository.allProfiles
        totalCount = repository.totalCount
    }

    fun insert(profile: Profile, onDone: (Long) -> Unit = {}) = viewModelScope.launch {
        val id = repository.insert(profile)
        onDone(id)
    }

    fun update(profile: Profile, onDone: (() -> Unit)? = null) = viewModelScope.launch {
        repository.update(profile)
        onDone?.invoke()
    }

    fun delete(profile: Profile, onDone: (() -> Unit)? = null) = viewModelScope.launch {
        repository.delete(profile)
        onDone?.invoke()
    }

    suspend fun getProfileById(id: Long): Profile? = repository.getById(id)
}

class ProfileViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProfileViewModel::class.java)) {
            return ProfileViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
