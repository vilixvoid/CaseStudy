package com.mayhestagilangm.testkerja.casestudy.data.remote

import com.mayhestagilangm.testkerja.casestudy.domain.model.Company
import retrofit2.http.GET

data class UsersResponse(
    val users: List<UserDto>,
    val total: Int,
    val skip: Int,
    val limit: Int
)

data class UserDto(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val age: Int,
    val email: String,
    val image: String,
    val phone: String,
    val username: String,
    val birthDate: String,  // harus sesuai API
    val company: Company

)

interface ApiService {
    @GET("users")
    suspend fun getUsers(): UsersResponse
}
