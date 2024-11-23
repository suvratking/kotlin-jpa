package com.suvrat.kotlin.jpa.exception

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(Exception::class)
    fun handelException(ex: Exception): ResponseEntity<Any> {
        return ResponseEntity.internalServerError().body(mapOf("error_msg" to ex.message))
    }

}