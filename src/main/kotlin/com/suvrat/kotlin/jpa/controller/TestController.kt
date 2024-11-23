package com.suvrat.kotlin.jpa.controller

import com.suvrat.kotlin.jpa.repo.StudentRepository
import com.suvrat.kotlin.jpa.view.StudentView
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
@Tag(name = "Auth Controller", description = "Authentication Controller")
class TestController(private var studentRepository: StudentRepository) {

    @GetMapping("/{name}")
    fun getByName(@PathVariable name: String): ResponseEntity<List<StudentView>> {
        val studentOpt = studentRepository.findByName(name)
        return if (studentOpt.isNotEmpty()) ResponseEntity.ok(studentOpt) else ResponseEntity.notFound().build()
    }

    @GetMapping("/ex")
    fun exCheck(): ResponseEntity<Any> {
        throw Exception("Test")
    }

}