package com.qucoon.miniwallet.model.request

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

/** What the client sends. @Valid in the controller checks these rules before the service runs. */
data class FaqCreateRequest(
    @field:NotBlank(message = "Question is required")
    @field:Size(max = 300, message = "Question must be at most 300 characters")
    val question: String = "",
    @field:NotBlank(message = "Answer is required")
    val answer: String = "",
    val category: String? = null,
)
