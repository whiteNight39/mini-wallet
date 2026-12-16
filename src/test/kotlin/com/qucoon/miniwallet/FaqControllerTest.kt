package com.qucoon.miniwallet

import com.qucoon.miniwallet.controller.FaqController
import com.qucoon.miniwallet.exception.GlobalExceptionHandler
import com.qucoon.miniwallet.service.FaqService
import org.junit.jupiter.api.Test
import org.mockito.Mockito.doAnswer
import org.mockito.Mockito.mock
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post
import org.springframework.test.web.servlet.setup.MockMvcBuilders

/** Calls the controller over HTTP (MockMvc), with the service mocked and no database. */
class FaqControllerTest {
    private val faqService = mock(FaqService::class.java)
    private val mvc = MockMvcBuilders.standaloneSetup(FaqController(faqService))
        .setControllerAdvice(GlobalExceptionHandler())
        .build()

    @Test
    fun `a failed @Valid is HTTP 200 with 106 and the field message`() {
        mvc.post("/api/faqs") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"question":"","answer":"From the Transfer screen."}"""
        }.andExpect {
            status { isOk() }
            jsonPath("$.responseCode") { value("106") }
            jsonPath("$.responseMessage") { value("Question is required") }
        }
    }

    @Test
    fun `an unexpected error is 22 and hides its details`() {
        doAnswer { throw IllegalStateException("secret internal detail") }.`when`(faqService).getFaqs(null)

        mvc.get("/api/faqs").andExpect {
            status { isOk() }
            jsonPath("$.responseCode") { value("22") }
            jsonPath("$.responseMessage") { value("Something went wrong") }
        }
    }
}
