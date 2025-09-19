package com.mayhestagilangm.testkerja.casestudy.data.repository

import com.mayhestagilangm.testkerja.casestudy.data.remote.ApiService
import com.mayhestagilangm.testkerja.casestudy.domain.model.Company
import com.mayhestagilangm.testkerja.casestudy.domain.model.User
import com.mayhestagilangm.testkerja.casestudy.domain.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserRepositoryImpl(private val api: ApiService) : UserRepository {
    override suspend fun getUsers(): Result<List<User>> {
        return withContext(Dispatchers.IO) {
            try {
                val resp = api.getUsers()
                val users = resp.users.map { dto ->
                    User(
                        id = dto.id,
                        firstName = dto.firstName,
                        lastName = dto.lastName,
                        age = dto.age,
                        email = dto.email,
                        image = dto.image,
                        phone = dto.phone,
                        username = dto.username,
                        birthDate = dto.birthDate,                  // pastikan DTO punya field ini
                        company = Company(
                            name = dto.company.name,                // pastikan DTO.company ada
                            title = dto.company.title
                        )
                    )
                }
                Result.success(users)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
