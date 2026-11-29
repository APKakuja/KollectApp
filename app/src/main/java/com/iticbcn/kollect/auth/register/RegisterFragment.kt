package com.iticbcn.kollect.auth.register

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import com.iticbcn.kollect.R

/**
 * Mostra el formulari de registre i observa els resultats de [RegisterViewModel].
 *
 * El Fragment recull els textos i actualitza la interfície; les comprovacions
 * són al ViewModel.
 */
class RegisterFragment : Fragment(R.layout.fragment_register) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val viewModel = ViewModelProvider(this)[RegisterViewModel::class.java]
        val usernameLayout = view.findViewById<TextInputLayout>(R.id.registerUsernameLayout)
        val emailLayout = view.findViewById<TextInputLayout>(R.id.registerEmailLayout)
        val passwordLayout = view.findViewById<TextInputLayout>(R.id.registerPasswordLayout)
        val usernameInput = view.findViewById<TextInputEditText>(R.id.registerUsernameEditText)
        val emailInput = view.findViewById<TextInputEditText>(R.id.registerEmailEditText)
        val passwordInput = view.findViewById<TextInputEditText>(R.id.registerPasswordEditText)

        viewModel.usernameError.observe(viewLifecycleOwner) { hasError ->
            usernameLayout.error = if (hasError) getString(R.string.username_required) else null
        }
        viewModel.emailError.observe(viewLifecycleOwner) { hasError ->
            emailLayout.error = if (hasError) getString(R.string.invalid_email_format) else null
        }
        viewModel.passwordError.observe(viewLifecycleOwner) { hasError ->
            passwordLayout.error = if (hasError) getString(R.string.password_requirements) else null
        }
        viewModel.accountAlreadyExists.observe(viewLifecycleOwner) { exists ->
            if (exists) {
                Toast.makeText(requireContext(), R.string.account_already_exists, Toast.LENGTH_SHORT).show()
            }
        }
        viewModel.registrationSucceeded.observe(viewLifecycleOwner) { succeeded ->
            if (succeeded) {
                Toast.makeText(requireContext(), R.string.account_created_login, Toast.LENGTH_SHORT).show()
                parentFragmentManager.popBackStack()
            }
        }

        view.findViewById<View>(R.id.registerBackButton).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        view.findViewById<View>(R.id.createAccountButton).setOnClickListener {
            usernameLayout.error = null
            emailLayout.error = null
            passwordLayout.error = null
            viewModel.register(
                usernameInput.text?.toString().orEmpty(),
                emailInput.text?.toString().orEmpty(),
                passwordInput.text?.toString().orEmpty()
            )
        }
    }
}