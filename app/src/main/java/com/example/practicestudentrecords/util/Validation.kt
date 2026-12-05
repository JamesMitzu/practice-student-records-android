package com.example.practicestudentrecords.util

object Validation {
    fun validateStudent(name: String, course: String, yearLevelStr: String): ValidationResult {
        if (name.isBlank()) {
            return ValidationResult(false, "Name cannot be empty")
        }
        if (course.isBlank()) {
            return ValidationResult(false, "Course cannot be empty")
        }
        val yearLevel = yearLevelStr.toIntOrNull()
        if (yearLevel == null || yearLevel <= 0) {
            return ValidationResult(false, "Invalid year level")
        }
        return ValidationResult(true, "")
    }
}

data class ValidationResult(val success: Boolean, val errorMessage: String)
