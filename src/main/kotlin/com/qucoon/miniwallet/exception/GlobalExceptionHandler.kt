package com.qucoon.miniwallet.exception

import com.qucoon.miniwallet.model.response.BaseResponse
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

private val logger = KotlinLogging.logger {}

/** Every error is HTTP 200 with BaseResponse(responseCode, responseMessage). Clients check responseCode. */
@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(BadRequestException::class)
    fun handleBadRequest(ex: BadRequestException) =
        response("106", ex.message ?: "Bad request")

    /** A failed @Valid: the field messages. */
    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException) =
        response("106", ex.bindingResult.allErrors.joinToString(", ") { it.defaultMessage.orEmpty() })

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleUnreadable(ex: HttpMessageNotReadableException) =
        response("106", "The request body is missing or malformed.")

    @ExceptionHandler(UnauthorizedAccessException::class, AccessNotAllowedException::class)
    fun handleAccessDenied(ex: Exception) =
        response("107", ex.message ?: "Access denied")

    @ExceptionHandler(UnableToLocateRecordException::class)
    fun handleNotFound(ex: UnableToLocateRecordException) =
        response("25", ex.message ?: "Unable to locate record")

    @ExceptionHandler(IncorrectPasswordException::class)
    fun handleIncorrectPassword(ex: IncorrectPasswordException) =
        response("86", ex.message ?: "Invalid credential")

    @ExceptionHandler(NotSufficientFundsException::class)
    fun handleInsufficientFunds(ex: NotSufficientFundsException) =
        response("51", ex.message ?: "Not sufficient funds")

    @ExceptionHandler(DuplicateTransactionException::class)
    fun handleDuplicate(ex: DuplicateTransactionException) =
        response("26", ex.message ?: "Duplicate transaction")

    @ExceptionHandler(RecordAlreadyExistException::class)
    fun handleRecordExists(ex: RecordAlreadyExistException) =
        response("117", ex.message ?: "Record already exists")

    /** Anything unexpected: logged in full here, but the client only sees a generic message. */
    @ExceptionHandler(Exception::class)
    fun handleGeneric(ex: Exception): ResponseEntity<BaseResponse> {
        logger.error(ex) { "Unhandled exception: ${ex.javaClass.simpleName}" }
        return response("22", "Something went wrong")
    }

    private fun response(code: String, message: String): ResponseEntity<BaseResponse> {
        logger.info { "[EXCEPTION_RESPONSE][responseCode=$code, responseMessage=$message]" }
        return ResponseEntity
            .status(HttpStatus.OK)
            .contentType(MediaType.APPLICATION_JSON)
            .body(BaseResponse(responseCode = code, responseMessage = message))
    }
}
