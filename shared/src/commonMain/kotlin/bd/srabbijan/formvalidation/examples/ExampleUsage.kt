package bd.srabbijan.formvalidation.examples

import bd.srabbijan.formvalidation.rules.RequiredRule
import bd.srabbijan.formvalidation.rules.MinLengthRule
import bd.srabbijan.formvalidation.rules.AndRule
import bd.srabbijan.formvalidation.validation.Validator
import bd.srabbijan.formvalidation.validation.ValidationResult

fun main() {
    // Example: Validate a username field
    val usernameValidator = Validator(
        listOf(
            RequiredRule(message = "Username is required", field = "username"),
            MinLengthRule(minLength = 4, message = "Username must be at least 4 characters", field = "username")
        ),
        failFast = false // collect all errors
    )

    val input = ""
    val result = usernameValidator.validate(input)

    when (result) {
        is ValidationResult.Valid -> println("Valid username!")
        is ValidationResult.Invalid -> {
            println("Invalid username:")
            result.errors.forEach { error ->
                println("- [${error.field}] ${error.code}: ${error.message}")
            }
        }
    }
}

