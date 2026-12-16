package com.qucoon.miniwallet.service

import com.qucoon.miniwallet.exception.RecordAlreadyExistException
import com.qucoon.miniwallet.model.entity.Faq
import com.qucoon.miniwallet.model.request.FaqCreateRequest
import com.qucoon.miniwallet.model.response.BaseDataResponse
import com.qucoon.miniwallet.model.response.FaqItem
import com.qucoon.miniwallet.model.response.FaqListResponse
import com.qucoon.miniwallet.repository.database.FaqRepository
import org.springframework.stereotype.Service

/** Business rules live in services. A service talks to repositories, never to SQL directly. */
@Service
class FaqService(
    private val faqRepository: FaqRepository,
) {

    fun getFaqs(category: String? = null): FaqListResponse {
        val faqs = if (category.isNullOrBlank()) {
            faqRepository.readAll()
        } else {
            faqRepository.readByCategory(category)
        }

        return FaqListResponse(
            responseCode = "00",
            responseMessage = "Success",
            data = faqs.map { it.toItem() },
        )
    }

    fun create(request: FaqCreateRequest): BaseDataResponse {
        val question = request.question.trim()
        if (faqRepository.existsByQuestion(question)) {
            throw RecordAlreadyExistException("This question is already in the FAQ.")
        }

        val created = faqRepository.create(
            Faq(
                faqQuestion = question,
                faqAnswer = request.answer.trim(),
                faqCategory = request.category?.trim()?.uppercase() ?: "GENERAL",
            )
        )
        return BaseDataResponse("00", "FAQ created.", created.toItem())
    }

    /** Entities never leave the service: they are turned into response classes first. */
    private fun Faq.toItem() = FaqItem(
        id = faqId,
        question = faqQuestion,
        answer = faqAnswer,
        category = faqCategory,
    )
}
