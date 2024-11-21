package com.suvrat.kotlin.jpa

import com.suvrat.kotlin.jpa.repo.StudentRepository
import jakarta.annotation.PostConstruct
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class KotlinJpaApplication()

fun main(args: Array<String>) {
    runApplication<KotlinJpaApplication>(*args)
}