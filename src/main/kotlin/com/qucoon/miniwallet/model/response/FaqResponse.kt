package com.qucoon.miniwallet.model.response

data class FaqItem(
    val id: Int? = null,
    val question: String? = null,
    val answer: String? = null,
    val category: String? = null,
)

data class FaqListResponse(
    val responseCode: String? = null,
    val responseMessage: String? = null,
    val data: List<FaqItem> = emptyList(),
)
