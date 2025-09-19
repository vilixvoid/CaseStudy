package com.mayhestagilangm.testkerja.casestudy.domain.repository

import com.mayhestagilangm.testkerja.casestudy.domain.model.User

interface UserRepository {
    suspend fun getUsers(): Result<List<User>>
}
