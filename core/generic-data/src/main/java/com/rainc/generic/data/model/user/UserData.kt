package com.rainc.generic.data.model.user

interface UserData {
    val userId: String
    val userEmail: String
    val userName: String
    val isAnonymous: Boolean
    val userCreationDate: Long
}