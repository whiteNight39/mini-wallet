package com.qucoon.miniwallet.model.response

/** Every answer has a responseCode ("00" = success) and a responseMessage. */
open class BaseResponse(
    open var responseCode: String = "00",
    open var responseMessage: String = "Successful",
)

/** The same, with a result in data. */
data class BaseDataResponse(var responseCode: String, var responseMessage: String, var data: Any)
