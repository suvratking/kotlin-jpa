package com.suvrat.kotlin.jpa.service

import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Service

@Service
class TestService {

    @Async
    fun execute() {
        Thread.sleep(3000)
        println("============= ${Thread.currentThread().name} = Async Service Executed =============")
    }

}