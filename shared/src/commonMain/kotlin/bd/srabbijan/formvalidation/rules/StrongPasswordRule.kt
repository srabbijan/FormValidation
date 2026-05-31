package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError

/**
 * Rule that checks if a string is a strong password (min 8 chars, upper, lower, digit, special char).
 */
class StrongPasswordRule(
    private val message: String = "Password is not strong enough",
    private val field: String? = null
) : ValidationRule<String> {
    private val strongPasswordRegex = Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#${'$'}%^&+=!]).{8,}$")
    override fun validate(value: String): ValidationResult {
        return if (!strongPasswordRegex.matches(value)) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "strong_password",
                    message = message,
                    field = field
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

