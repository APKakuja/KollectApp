package com.iticbcn.kollect.auth

/** Guarda una única cuenta temporal en memoria mientras el proceso de la app siga activo. */
class AuthRepository {
    fun register(email: String, password: String): Boolean {
        if (registeredEmail != null) return false
        registeredEmail = email.trim()
        registeredPassword = password
        return true
    }

    fun login(email: String, password: String): Boolean {
        return email.trim().equals(registeredEmail, ignoreCase = true) &&
            password == registeredPassword
    }

    companion object {
        private var registeredEmail: String? = null
        private var registeredPassword: String? = null
    }
}
