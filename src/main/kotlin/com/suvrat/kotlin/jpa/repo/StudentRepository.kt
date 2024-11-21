package com.suvrat.kotlin.jpa.repo

import com.suvrat.kotlin.jpa.entity.Student
import org.springframework.data.jpa.repository.JpaRepository

interface StudentRepository : JpaRepository<Student, Long> {
}