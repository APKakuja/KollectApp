package com.iticbcn.kollect.auth

class AuthRepository {
    /**
     * Desa el correu i la contrasenya si encara no s'ha creat cap compte.
     *
     * @return `true` si s'ha desat el compte o `false` si ja n'hi havia un.
     */
    fun register(email: String, password: String): Boolean {
        if (registeredEmail != null) return false
        registeredEmail = email.trim()
        registeredPassword = password
        return true
    }

    /**
     * Comprova les dades introduïdes amb les del compte desat.
     *
     * @return `true` si coincideixen o `false` si no.
     */
    fun login(email: String, password: String): Boolean {
        return email.trim().equals(registeredEmail, ignoreCase = true) &&
            password == registeredPassword
    }

    companion object {
        /** Dades temporals compartides per les pantalles de registre i d'inici de sessió. */
        private var registeredEmail: String? = null
        private var registeredPassword: String? = null
    }
}
