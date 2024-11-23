package com.suvrat.kotlin.jpa

import com.suvrat.kotlin.jpa.repo.StudentRepository
import com.suvrat.kotlin.jpa.service.TestService
import jakarta.annotation.PostConstruct
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class KotlinJpaApplication(val testService: TestService): CommandLineRunner {

    @PostConstruct
    fun postTest() {
        testService.execute()
        println("========== ${Thread.currentThread().name} = PostConstruct ==========")
    }

    override fun run(vararg args: String?) {
        println("========== Command Line Runner ==========")
        args.forEach { println("Args ===== $it") }
    }
}

fun main(args: Array<String>) {
    runApplication<KotlinJpaApplication>(*args)
    println("========== Application started ==========")
}