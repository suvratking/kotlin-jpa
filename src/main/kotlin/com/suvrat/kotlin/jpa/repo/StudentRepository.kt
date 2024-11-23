package com.suvrat.kotlin.jpa.repo

import com.suvrat.kotlin.jpa.entity.Student
import com.suvrat.kotlin.jpa.view.StudentView
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface StudentRepository: JpaRepository<Student, Long> {

    fun findByName(name: String) : List<StudentView>

}