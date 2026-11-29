package com.iticbcn.kollect.auth.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.fragment.app.Fragment
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import com.iticbcn.kollect.R
import com.iticbcn.kollect.activities.AppActivity
import com.iticbcn.kollect.auth.register.RegisterFragment

/**
 * Mostra el formulari d'inici de sessió i observa els resultats de [LoginViewModel].
 *
 * Aquí s'actualitza la pantalla i es fa la navegació; les comprovacions
 * dels camps són al ViewModel.
 */
class LoginFragment : Fragment(R.layout.fragment_login) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val viewModel = ViewModelProvider(this)[LoginViewModel::class.java]
        val emailLayout = view.findViewById<TextInputLayout>(R.id.emailInput)
        val passwordLayout = view.findViewById<TextInputLayout>(R.id.passwordInput)
        val emailEditText = view.findViewById<TextInputEditText>(R.id.emailEditText)
        val passwordEditText = view.findViewById<TextInputEditText>(R.id.passwordEditText)

        // El Fragment observa l'estat mentre la seva vista està activa.
        viewModel.emailError.observe(viewLifecycleOwner) { isInvalid ->
            emailLayout.error = if (isInvalid) getString(R.string.invalid_email_format) else null
        }
        viewModel.passwordError.observe(viewLifecycleOwner) { isInvalid ->
            passwordLayout.error = if (isInvalid) getString(R.string.invalid_password_length) else null
        }
        viewModel.credentialsError.observe(viewLifecycleOwner) { hasError ->
            if (hasError) {
                Toast.makeText(requireContext(), R.string.login_invalid_credentials, Toast.LENGTH_SHORT).show()
            }
        }
        viewModel.loginSucceeded.observe(viewLifecycleOwner) { succeeded ->
            if (succeeded) openApp()
        }
        view.findViewById<View>(R.id.registerButton).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.authNavHost, RegisterFragment())
                .addToBackStack(null)
                .commit()
        }
        view.findViewById<View>(R.id.loginButton).setOnClickListener {
            emailLayout.error = null
            passwordLayout.error = null
            viewModel.login(
                emailEditText.text?.toString().orEmpty(),
                passwordEditText.text?.toString().orEmpty()
            )
        }
    }

    private fun openApp() {
        startActivity(Intent(requireContext(), AppActivity::class.java))
        requireActivity().finish()
    }
}