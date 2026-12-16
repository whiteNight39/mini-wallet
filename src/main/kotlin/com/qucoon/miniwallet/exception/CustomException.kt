package com.qucoon.miniwallet.exception

// Throw one of these from a service. GlobalExceptionHandler turns it into its responseCode.
data class BadRequestException(override val message: String? = null) : RuntimeException(message)
data class UnauthorizedAccessException(override val message: String? = null) : RuntimeException(message)
data class AccessNotAllowedException(override val message: String? = null) : RuntimeException(message)
data class UnableToLocateRecordException(override val message: String? = null) : RuntimeException(message)
data class IncorrectPasswordException(override val message: String? = null) : RuntimeException(message)
data class NotSufficientFundsException(override val message: String? = null) : RuntimeException(message)
data class DuplicateTransactionException(override val message: String? = null) : RuntimeException(message)
data class RecordAlreadyExistException(override val message: String? = null) : RuntimeException(message)
