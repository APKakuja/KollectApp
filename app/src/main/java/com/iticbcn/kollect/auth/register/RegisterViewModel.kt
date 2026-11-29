package com.iticbcn.kollect.auth.register

import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.iticbcn.kollect.auth.AuthRepository

/**
 * S'encarrega de comprovar el formulari de registre.
 *
 * Comprova cada camp i demana al repositori que desi el compte temporal.
 * El Fragment observa els resultats per mostrar errors o tornar a l'inici de sessió.
 */
class RegisterViewModel : ViewModel() {
    private val repository = AuthRepository()

    /** Indica si falta el nombre de usuario. */
    private val _usernameError = MutableLiveData(false)
    /** Valor de només lectura que observa el Fragment per mostrar l'error del nom. */
    val usernameError: LiveData<Boolean> = _usernameError

    /** Indica si el correu no té el format esperat. */
    private val _emailError = MutableLiveData(false)
    /** Valor de només lectura que observa el Fragment per mostrar l'error del correu. */
    val emailError: LiveData<Boolean> = _emailError

    /** Indica si la contrasenya no compleix les condicions mínimes. */
    private val _passwordError = MutableLiveData(false)
    /** Valor de només lectura que observa el Fragment per mostrar l'error de contrasenya. */
    val passwordError: LiveData<Boolean> = _passwordError

    /** Indica que ja s'havia creat un compte durant aquesta execució de l'aplicació. */
    private val _accountAlreadyExists = MutableLiveData(false)
    /** El Fragment observa aquest valor i avisa si ja hi ha un compte temporal. */
    val accountAlreadyExists: LiveData<Boolean> = _accountAlreadyExists

    /** Indica que el registre s'ha completat correctament. */
    private val _registrationSucceeded = MutableLiveData(false)
    /** El Fragment observa aquest valor per mostrar l'avís i tornar a l'inici de sessió. */
    val registrationSucceeded: LiveData<Boolean> = _registrationSucceeded

    /**
     * Comprova els camps i, si són correctes, intenta desar el compte.
     *
     * @param username Nom escrit al formulari.
     * @param email Correu escrit al formulari.
     * @param password Contrasenya escrita al formulari.
     */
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

    /** Comprova el format del correu i que acabi amb una extensió permesa. */
    private fun isValidEmail(email: String): Boolean {
        val trimmedEmail = email.trim()
        val domainSuffix = trimmedEmail.substringAfterLast('@', "")
            .substringAfterLast('.', "")
            .lowercase()
        return Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches() &&
            domainSuffix in ALLOWED_EMAIL
    }

    /** Comprova que la contrasenya tingui almenys 8 caràcters i un símbol. */
    private fun isValidPassword(password: String): Boolean {
        return password.length >= MIN_PASSWORD_LENGTH &&
            password.any { !it.isLetterOrDigit() && !it.isWhitespace() }
    }

    companion object {
        private const val MIN_PASSWORD_LENGTH = 8
        private val ALLOWED_EMAIL = setOf("com", "es", "cat")
    }
}