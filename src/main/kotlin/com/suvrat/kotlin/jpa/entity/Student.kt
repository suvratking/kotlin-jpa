package com.suvrat.kotlin.jpa.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*
import org.hibernate.proxy.HibernateProxy

@Entity
@Table(name = "STUDENT", schema = "PUBLIC")
data class Student(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "STUDENT_ID")
    var studentId: Long?,

    @Column(name = "STUDENT_NAME")
    var name: String,

    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY, targetEntity = Subject::class)
    @JsonIgnore
    var subjects: List<Subject>? = mutableListOf()
) {

    final override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null) return false
        val oEffectiveClass =
            if (other is HibernateProxy) other.hibernateLazyInitializer.persistentClass else other.javaClass
        val thisEffectiveClass =
            if (this is HibernateProxy) this.hibernateLazyInitializer.persistentClass else this.javaClass
        if (thisEffectiveClass != oEffectiveClass) return false
        other as Student

        return studentId != null && studentId == other.studentId
    }

    final override fun hashCode(): Int =
        if (this is HibernateProxy) this.hibernateLazyInitializer.persistentClass.hashCode() else javaClass.hashCode()

    @Override
    override fun toString(): String {
        return this::class.simpleName + "(  studentId = $studentId )"
    }

    constructor(studentId: Long?, name: String) : this(studentId, name, null)
}