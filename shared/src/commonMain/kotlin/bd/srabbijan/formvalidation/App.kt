package bd.srabbijan.formvalidation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import bd.srabbijan.formvalidation.rules.MinLengthRule
import bd.srabbijan.formvalidation.rules.RequiredRule
import bd.srabbijan.formvalidation.validation.ValidationError
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.Validator

@Composable
@Preview
fun App() {
    MaterialTheme {
        var useName by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var errors by remember { mutableStateOf<List<ValidationError>>(emptyList()) }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            OutlinedTextField(
                value = useName,
                onValueChange = { useName = it },
                label = { Text("Username") },
                modifier = Modifier.fillMaxWidth(),
                isError = errors.any { it.field == "username" }
            )
            errors.filter { it.field == "username" }.forEach {
                Text(it.message, color = MaterialTheme.colorScheme.error)
            }
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                isError = errors.any { it.field == "email" }
            )
            errors.filter { it.field == "email" }.forEach {
                Text(it.message, color = MaterialTheme.colorScheme.error)
            }
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                isError = errors.any { it.field == "password" }
            )
            errors.filter { it.field == "password" }.forEach {
                Text(it.message, color = MaterialTheme.colorScheme.error)
            }
            Button(onClick = {
                errors = checkValidation(useName, email, password) ?: emptyList()
            }) {
                Text("Validate")
            }
        }
    }
}

fun checkValidation(username: String, email: String, password: String): List<ValidationError>? {
    val usernameValidator = Validator(
        listOf(
            RequiredRule(message = "Username is required", field = "username"),
            MinLengthRule(minLength = 4, message = "Username must be at least 4 characters", field = "username"),
            bd.srabbijan.formvalidation.rules.MaxLengthRule(maxLength = 12, message = "Username must be at most 12 characters", field = "username")
        ),
        failFast = true
    )
    val emailValidator = Validator(
        listOf(
            RequiredRule(message = "Email is required", field = "email"),
            bd.srabbijan.formvalidation.rules.EmailRule(message = "Invalid email address", field = "email")
        ),
        failFast = false
    )
    val passwordValidator = Validator(
        listOf(
            RequiredRule(message = "Password is required", field = "password"),
            bd.srabbijan.formvalidation.rules.StrongPasswordRule(message = "Password must be strong (min 8 chars, upper, lower, digit, special)", field = "password")
        ),
        failFast = false
    )
    val errors = mutableListOf<ValidationError>()
    (usernameValidator.validate(username) as? ValidationResult.Invalid)?.errors?.let { errors.addAll(it) }
    (emailValidator.validate(email) as? ValidationResult.Invalid)?.errors?.let { errors.addAll(it) }
    (passwordValidator.validate(password) as? ValidationResult.Invalid)?.errors?.let { errors.addAll(it) }
    return if (errors.isEmpty()) null else errors
}