package com.example.foodapp.customer.data.remote

import retrofit2.Response
import retrofit2.http.*

interface ChapaApiService {
    @POST("v1/transaction/initialize")
    suspend fun initializeTransaction(
        @Header("Authorization") bearerToken: String,
        @Body request: ChapaInitRequest
    ): Response<ChapaInitResponse>
}

data class ChapaInitRequest(
    val amount: String,
    val currency: String = "ETB",
    val email: String,
    val first_name: String,
    val last_name: String,
    val tx_ref: String,
    val callback_url: String?,
    val return_url: String?
)

data class ChapaInitResponse(
    val message: String,
    val status: String,
    val data: ChapaData?
)

data class ChapaData(
    val checkout_url: String
)
