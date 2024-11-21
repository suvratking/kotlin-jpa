package com.suvrat.kotlin.jpa

import com.suvrat.kotlin.jpa.entity.Student
import com.suvrat.kotlin.jpa.repo.StudentRepository
import jakarta.annotation.PostConstruct
import org.springframework.web.bind.annotation.RestController

@RestController
class TestController(private var studentRepository: StudentRepository) {

    @PostConstruct
    fun test(){
        val students = listOf(Student(name = "ABC"), Student(name = "DEF"), Student(name = "GHI"), Student(name = "JKL"))
        studentRepository.saveAll(students)
        val findAll = studentRepository.findAll()

        println("Size ================ " + findAll.size)

        findAll.forEach { println(it.name + " " + it.studentId) }
    }

}