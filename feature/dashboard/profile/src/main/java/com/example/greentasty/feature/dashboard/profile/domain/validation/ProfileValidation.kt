package com.example.greentasty.feature.dashboard.profile.domain.validation

object ProfileValidation {

    fun isValidName(firstName: String): Boolean {
        val regex = Regex("^[A-Za-z'-]{1,50}$")
        return regex.matches(firstName)
    }
}