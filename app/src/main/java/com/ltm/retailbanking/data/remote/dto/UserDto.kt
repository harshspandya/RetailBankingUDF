package com.ltm.retailbanking.data.remote.dto

import com.ltm.retailbanking.domain.model.Customer
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
  val id: Int,
  val name: String,
  val username: String,
  val email: String,
  val phone: String = "",
  val address: AddressDto? = null
) {
  fun toDomain(): Customer = Customer(
    id = id,
    name = name,
    username = username,
    email = email,
    phone = phone,
    city = address?.city.orEmpty()
  )
}

@Serializable
data class AddressDto(
  val city: String = ""
)