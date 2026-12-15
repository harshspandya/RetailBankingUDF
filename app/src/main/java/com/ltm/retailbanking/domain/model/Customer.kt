package com.ltm.retailbanking.domain.model

data class Customer(
  val id: Int,
  val name: String,
  val username: String,
  val email: String,
  val phone: String,
  val city: String
)