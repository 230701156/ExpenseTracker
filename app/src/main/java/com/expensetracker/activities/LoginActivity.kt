package com.expensetracker.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.expensetracker.databinding.ActivityLoginBinding
import com.google.firebase.auth.FirebaseAuth

/**
 * LoginActivity handles user authentication using Firebase Auth.
 *
 * Features:
 * - Email/password login
 * - New account registration
 * - Auto-skip if already logged in
 * - Input validation with helpful error messages
 */
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var auth: FirebaseAuth

    // Toggle between Login and Register modes
    private var isLoginMode = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        // If already logged in, skip to dashboard
        if (auth.currentUser != null) {
            navigateToDashboard()
            return
        }

        setupUI()
    }

    private fun setupUI() {
        // ── Primary Action Button (Login / Register) ──────────────────────────
        binding.btnAction.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            // Validate inputs
            if (!validateInputs(email, password)) return@setOnClickListener

            showLoading(true)

            if (isLoginMode) {
                loginUser(email, password)
            } else {
                registerUser(email, password)
            }
        }

        // ── Toggle Between Login / Register ──────────────────────────────────
        binding.tvToggleMode.setOnClickListener {
            isLoginMode = !isLoginMode
            updateUIForMode()
        }

        // ── Guest / Skip Login ────────────────────────────────────────────────
        binding.tvSkip.setOnClickListener {
            // Sign in anonymously for guest access
            showLoading(true)
            auth.signInAnonymously()
                .addOnSuccessListener {
                    showLoading(false)
                    navigateToDashboard()
                }
                .addOnFailureListener {
                    showLoading(false)
                    // Proceed without auth (local only)
                    navigateToDashboard()
                }
        }
    }

    // ─── Firebase Auth Operations ─────────────────────────────────────────────

    private fun loginUser(email: String, password: String) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                showLoading(false)
                if (task.isSuccessful) {
                    Toast.makeText(this, "Welcome back! 👋", Toast.LENGTH_SHORT).show()
                    navigateToDashboard()
                } else {
                    val msg = task.exception?.message ?: "Login failed"
                    showError(getFriendlyError(msg))
                }
            }
    }

    private fun registerUser(email: String, password: String) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                showLoading(false)
                if (task.isSuccessful) {
                    Toast.makeText(this, "Account created! Let's track expenses 🚀", Toast.LENGTH_SHORT).show()
                    navigateToDashboard()
                } else {
                    val msg = task.exception?.message ?: "Registration failed"
                    showError(getFriendlyError(msg))
                }
            }
    }

    // ─── Validation ───────────────────────────────────────────────────────────

    private fun validateInputs(email: String, password: String): Boolean {
        binding.tilEmail.error = null
        binding.tilPassword.error = null

        if (email.isEmpty()) {
            binding.tilEmail.error = "Email is required"
            return false
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.error = "Enter a valid email address"
            return false
        }
        if (password.isEmpty()) {
            binding.tilPassword.error = "Password is required"
            return false
        }
        if (password.length < 6) {
            binding.tilPassword.error = "Password must be at least 6 characters"
            return false
        }
        return true
    }

    // ─── UI Helpers ───────────────────────────────────────────────────────────

    private fun updateUIForMode() {
        if (isLoginMode) {
            binding.tvTitle.text = "Welcome Back"
            binding.tvSubtitle.text = "Sign in to track your expenses"
            binding.btnAction.text = "Sign In"
            binding.tvToggleMode.text = "Don't have an account? Register"
            binding.tilConfirmPassword.visibility = View.GONE
        } else {
            binding.tvTitle.text = "Create Account"
            binding.tvSubtitle.text = "Start managing your expenses today"
            binding.btnAction.text = "Create Account"
            binding.tvToggleMode.text = "Already have an account? Sign In"
            binding.tilConfirmPassword.visibility = View.VISIBLE
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        binding.btnAction.isEnabled = !isLoading
        binding.btnAction.alpha = if (isLoading) 0.7f else 1.0f
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    /** Converts Firebase error messages to user-friendly text. */
    private fun getFriendlyError(message: String): String {
        return when {
            message.contains("no user record") -> "No account found. Please register."
            message.contains("password is invalid") -> "Incorrect password. Try again."
            message.contains("email address is already") -> "This email is already registered."
            message.contains("network error") -> "No internet connection."
            else -> message
        }
    }

    private fun navigateToDashboard() {
        startActivity(Intent(this, MainActivity::class.java))
        finish() // Remove login from back stack
    }
}
