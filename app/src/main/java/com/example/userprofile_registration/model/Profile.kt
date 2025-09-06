package com.example.userprofile_registration.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profiles")
data class Profile(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    var name: String,
    var email: String,
    var dob: String,        // store as string "YYYY-MM-DD" or user format
    var district: String,
    var mobile: String
)