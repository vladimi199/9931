package com.example.schedulemobile.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ScheduleItem(
    val id: Int,
    @SerialName("groupId") val groupId: Int,
    @SerialName("subjectId") val subjectId: Int,
    @SerialName("teacherId") val teacherId: Int,
    @SerialName("classroomId") val classroomId: Int,
    @SerialName("lessonTimeId") val lessonTimeId: Int,
    @SerialName("weekdayId") val weekdayId: Int,
    val group: Group? = null,
    val subject: Subject? = null,
    val teacher: Teacher? = null,
    val classroom: Classroom? = null,
    val lessonTime: LessonTime? = null,
    val weekday: Weekday? = null
)

@kotlinx.serialization.Serializable
data class Group(
    @kotlinx.serialization.SerialName("groupId")
    val id: Int,

    @kotlinx.serialization.SerialName("groupName")
    val name: String,

    // можешь оставить, если нужны потом
    @kotlinx.serialization.SerialName("course")
    val course: Int? = null,

    @kotlinx.serialization.SerialName("specialtyId")
    val specialtyId: Int? = null
)



@Serializable
data class Subject(val id: Int, val name: String)

@Serializable
data class Teacher(
    val id: Int,
    val firstName: String,
    val lastName: String
)

@Serializable
data class Classroom(
    val id: Int,
    val name: String
)

@Serializable
data class LessonTime(
    val id: Int,
    val startTime: String,
    val endTime: String,
    val number: Int
)

@Serializable
data class Weekday(
    val id: Int,
    val name: String
)
