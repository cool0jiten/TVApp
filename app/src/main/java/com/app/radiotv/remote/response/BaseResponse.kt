package com.app.radiotv.remote.response

abstract class BaseResponse<D : Any> {
    val status: Boolean = false

    val message: String = ""

    abstract val data: D

    override fun toString(): String {
        return "Status: $status\nMessage: $message\nData: $data"
    }
}

inline fun <D : Any> BaseResponse<D>.onSuccess(crossinline onSuccess: (D) -> Unit) {
    if (status) {
        onSuccess(data)
    }
}

suspend inline fun <D : Any> BaseResponse<D>.suspendOnSuccess(crossinline onSuccess: suspend (D) -> Unit) {
    if (status) {
        onSuccess(data)
    }
}
