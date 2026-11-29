package com.iticbcn.kollect.auth.register

import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.iticbcn.kollect.auth.AuthRepository

/** Valida el formulari de registre i desa una única cuenta temporal en memòria. */
class RegisterViewModel : ViewModel() {
    private val repository = AuthRepository()

    private val _usernameError = MutableLiveData(false)
    val usernameError: LiveData<Boolean> = _usernameError

    private val _emailError = MutableLiveData(false)
    val emailError: LiveData<Boolean> = _emailError

    private val _passwordError = MutableLiveData(false)
    val passwordError: LiveData<Boolean> = _passwordError

    private val _accountAlreadyExists = MutableLiveData(false)
    val accountAlreadyExists: LiveData<Boolean> = _accountAlreadyExists

    private val _registrationSucceeded = MutableLiveData(false)
    val registrationSucceeded: LiveData<Boolean> = _registrationSucceeded

    fun register(username: String, email: String, password: String) {
        val validUsername = username.trim().isNotEmpty()
        val validEmail = isValidEmail(email)
        val validPassword = isValidPassword(password)

        _usernameError.value = !validUsername
        _emailError.value = !validEmail
        _passwordError.value = !validPassword
        _accountAlreadyExists.value = false
        _registrationSucceeded.value = false

        if (!validUsername || !validEmail || !validPassword) return

        if (repository.register(email.trim(), password)) {
            _registrationSucceeded.value = true
        } else {
            _accountAlreadyExists.value = true
        }
    }

    private fun isValidEmail(email: String): Boolean {
        val trimmedEmail = email.trim()
        val domainSuffix = trimmedEmail.substringAfterLast('@', "")
            .substringAfterLast('.', "")
            .lowercase()
        return Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches() &&
            domainSuffix in ALLOWED_EMAIL_DOMAINS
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