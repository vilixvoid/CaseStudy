package com.mayhestagilangm.testkerja.casestudy.domain.model

data class User(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val age: Int,
    val email: String,
    val image: String,
    val phone: String,
    val username: String,
    val birthDate: String,       // tambahkan // URL image
    val company: Company
)
data class Company(
    val name: String,
    val title: String
)

