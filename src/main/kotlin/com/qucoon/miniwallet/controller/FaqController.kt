package com.qucoon.miniwallet.controller

import com.qucoon.miniwallet.model.request.FaqCreateRequest
import com.qucoon.miniwallet.model.response.BaseDataResponse
import com.qucoon.miniwallet.model.response.FaqListResponse
import com.qucoon.miniwallet.service.FaqService
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

/**
 * The example to copy. A controller stays thin: it takes the request and hands it to a service.
 * No business rules here.
 */
@Tag(name = "FAQ")
@RestController
@RequestMapping("/api/faqs")
class FaqController(private val faqService: FaqService) {

    @GetMapping
    fun getFaqs(@RequestParam(required = false) category: String?): FaqListResponse {
        return faqService.getFaqs(category)
    }

    @PostMapping
    fun create(@Valid @RequestBody request: FaqCreateRequest): BaseDataResponse {
        return faqService.create(request)
    }
}
