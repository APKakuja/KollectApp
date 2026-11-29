package com.iticbcn.kollect.auth.login

import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.iticbcn.kollect.auth.AuthRepository

/**
 * S'encarrega de comprovar el formulari d'inici de sessió.
 *
 * Rep les dades del Fragment, les valida i demana al repositori que compari
 * les credencials. Mostra els resultats amb LiveData perquè el Fragment hi
 * pugui reaccionar quan canviïn.
 */
class LoginViewModel : ViewModel() {
    private val repository = AuthRepository()

    /** Indica si el correu té un format no permès. */
    private val _emailError = MutableLiveData(false)
    /** Valor de només lectura que observa el Fragment per mostrar o amagar l'error del correu. */
    val emailError: LiveData<Boolean> = _emailError

    /** Indica si la contrasenya no compleix les condicions mínimes. */
    private val _passwordError = MutableLiveData(false)
    /** Valor de només lectura que observa el Fragment per mostrar o amagar l'error de contrasenya. */
    val passwordError: LiveData<Boolean> = _passwordError

    /** Indica que les credencials no coincideixen amb el compte registrat. */
    private val _credentialsError = MutableLiveData(false)
    /** El Fragment observa aquest valor i mostra un avís si les credencials no coincideixen. */
    val credentialsError: LiveData<Boolean> = _credentialsError

    /** Indica que l'inici de sessió ha anat bé i ja es pot obrir l'aplicació. */
    private val _loginSucceeded = MutableLiveData(false)
    /** Valor de només lectura perquè el Fragment obri la pantalla principal quan sigui `true`. */
    val loginSucceeded: LiveData<Boolean> = _loginSucceeded

    /**
     * Valida els camps i comprova el compte creat.
     *
     * @param email Correu escrit al formulari.
     * @param password Contrasenya escrita al formulari.
     */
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

    /** Comprova el format del correu i que acabi amb una extensió permesa. */
    private fun isValidEmail(email: String): Boolean {
        val trimmedEmail = email.trim()
        val allowedDomain = trimmedEmail.substringAfterLast('@', "")
            .substringAfterLast('.', "")
            .lowercase()
        return Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches() &&
            allowedDomain in ALLOWED_EMAIL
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