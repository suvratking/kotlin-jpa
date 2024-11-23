package com.suvrat.kotlin.jpa.service

import com.suvrat.kotlin.jpa.entity.Student
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Service
import java.util.stream.Collectors
import kotlin.streams.asStream

@Service
class TestService {

    @Async
    fun execute() {
        val students = generateSequence(Student(1L, "ABC")) { student ->
            Student(
                studentId = student.studentId?.plus(1),
                name = "ROLE_" + System.currentTimeMillis().toString().substring(0, 5)
            )
        }.take(200)
//        students.forEach { println(it) }
//        students.toCollection(mutableListOf())

        val collect =
            students.asStream().collect(Collectors.partitioningBy({ st -> st.studentId?.rem(3)?.equals(0L) ?: false }, Collectors.mapping({it.studentId}, Collectors.toList())))
        println(collect)

        Thread.sleep(3000)
        println("============= ${Thread.currentThread().name} = Async Service Executed =============")
    }

}