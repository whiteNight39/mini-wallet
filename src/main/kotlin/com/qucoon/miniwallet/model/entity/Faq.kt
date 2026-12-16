package com.qucoon.miniwallet.model.entity

import java.time.LocalDateTime

/** One row of mw_faq. Field names match the columns (faqQuestion = faqquestion), so JDBI can map them. */
data class Faq(
    val faqId: Int? = null,
    var faqQuestion: String? = null,
    var faqAnswer: String? = null,
    var faqCategory: String? = null,
    var faqOrder: Int? = null,
    var faqStatus: String? = null,
    var faqCreatedAt: LocalDateTime? = null,
)
