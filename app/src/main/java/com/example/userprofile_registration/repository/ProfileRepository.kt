package com.example.userprofile_registration.repository

import androidx.lifecycle.LiveData
import com.example.userprofile_registration.dao.ProfileDao
import com.example.userprofile_registration.model.Profile

class ProfileRepository(private val dao: ProfileDao) {
    val allProfiles: LiveData<List<Profile>> = dao.getAllProfiles()
    val totalCount: LiveData<Int> = dao.getCount()

    suspend fun insert(profile: Profile) = dao.insert(profile)
    suspend fun update(profile: Profile) = dao.update(profile)
    suspend fun delete(profile: Profile) = dao.delete(profile)
    suspend fun getById(id: Long) = dao.getProfileById(id)
}