package com.qucoon.miniwallet

import com.qucoon.miniwallet.exception.RecordAlreadyExistException
import com.qucoon.miniwallet.model.entity.Faq
import com.qucoon.miniwallet.model.request.FaqCreateRequest
import com.qucoon.miniwallet.repository.database.FaqRepository
import com.qucoon.miniwallet.service.FaqService
import com.qucoon.miniwallet.support.Fixture
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.mockito.Mockito.verify
import org.mockito.Mockito.verifyNoMoreInteractions
import org.mockito.Mockito.`when`

class FaqServiceTest {

    @Test
    fun `lists all FAQs, or one category`() {
        val f = Fixture(FaqService::class.java)
        val faqRepository = f.dependency(FaqRepository::class.java)
        `when`(faqRepository.readAll()).thenReturn(listOf(Faq(1, "Q1", "A1", "GENERAL"), Faq(2, "Q2", "A2", "TRANSFERS")))
        `when`(faqRepository.readByCategory("TRANSFERS")).thenReturn(listOf(Faq(2, "Q2", "A2", "TRANSFERS")))

        assertEquals(2, f.service.getFaqs().data.size)
        assertEquals("Q2", f.service.getFaqs("TRANSFERS").data.single().question)
        assertEquals("00", f.service.getFaqs().responseCode)
    }

    @Test
    fun `a question that is already there is refused and nothing is saved`() {
        val f = Fixture(FaqService::class.java)
        val faqRepository = f.dependency(FaqRepository::class.java)
        `when`(faqRepository.existsByQuestion("How do I send money?")).thenReturn(true)

        assertThrows<RecordAlreadyExistException> {
            f.service.create(FaqCreateRequest(question = " How do I send money? ", answer = "From the Transfer screen."))
        }
        verify(faqRepository).existsByQuestion("How do I send money?")
        verifyNoMoreInteractions(faqRepository)
    }
}
