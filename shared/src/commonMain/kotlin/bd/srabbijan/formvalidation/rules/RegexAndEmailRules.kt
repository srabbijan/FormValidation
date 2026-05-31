package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError

/**
 * Rule that checks if a string matches a regular expression.
 * @param pattern The regex pattern to match.
 * @param message The error message to use if validation fails.
 * @param field Optional field name for error reporting.
 */
class RegexRule(
    private val pattern: Regex,
    private val message: String = "Invalid format",
    private val field: String? = null
) : ValidationRule<String> {
    override fun validate(value: String): ValidationResult {
        return if (!pattern.matches(value)) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "regex",
                    message = message,
                    field = field,
                    params = mapOf("pattern" to pattern.pattern)
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

/**
 * Rule that checks if a string is a valid email address (simple regex-based).
 * @param message The error message to use if validation fails.
 * @param field Optional field name for error reporting.
 */
class EmailRule(
    private val message: String = "Invalid email address",
    private val field: String? = null
) : ValidationRule<String> {
    // Simple RFC 5322 compliant regex for demonstration (not exhaustive)
    private val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
    override fun validate(value: String): ValidationResult {
        return if (!emailRegex.matches(value)) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "email",
                    message = message,
                    field = field
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

