package com.iticbcn.kollect.auth.login

import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.iticbcn.kollect.auth.AuthRepository

/** Valida el formulari de login i comprova les credencials temporals al repositori. */
class LoginViewModel : ViewModel() {
    private val repository = AuthRepository()

    private val _emailError = MutableLiveData(false)
    val emailError: LiveData<Boolean> = _emailError

    private val _passwordError = MutableLiveData(false)
    val passwordError: LiveData<Boolean> = _passwordError

    private val _credentialsError = MutableLiveData(false)
    val credentialsError: LiveData<Boolean> = _credentialsError

    private val _loginSucceeded = MutableLiveData(false)
    val loginSucceeded: LiveData<Boolean> = _loginSucceeded

    fun login(email: String, password: String) {
        val validEmail = isValidEmail(email)
        val validPassword = isValidPassword(password)

        _emailError.value = !validEmail
        _passwordError.value = !validPassword
        _credentialsError.value = false
        _loginSucceeded.value = false

        if (!validEmail || !validPassword) return

        if (repository.login(email, password)) {
            _loginSucceeded.value = true
        } else {
            _credentialsError.value = true
        }
    }

    private fun isValidEmail(email: String): Boolean {
        val trimmedEmail = email.trim()
        val allowedDomain = trimmedEmail.substringAfterLast('@', "")
            .substringAfterLast('.', "")
            .lowercase()
        return Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches() &&
            allowedDomain in ALLOWED_EMAIL_DOMAINS
    }

    private fun isValidPassword(password: String): Boolean {
        return password.length >= MIN_PASSWORD_LENGTH &&
            password.any { !it.isLetterOrDigit() && !it.isWhitespace() }
    }

    companion object {
        private const val MIN_PASSWORD_LENGTH = 8
        private val ALLOWED_EMAIL_DOMAINS = setOf("com", "es", "cat")
    }
}