package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError

/**
 * Rule that checks if a string is a valid phone number (simple regex-based, international format).
 */
class PhoneRule(
    private val message: String = "Invalid phone number",
    private val field: String? = null
) : ValidationRule<String> {
    // Simple international phone regex (starts with +, 10-15 digits)
    private val phoneRegex = Regex("^\\+?[1-9]\\d{9,14}$")
    override fun validate(value: String): ValidationResult {
        return if (!phoneRegex.matches(value)) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "phone",
                    message = message,
                    field = field
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

/**
 * Rule that checks if a string is a valid URL (simple regex-based).
 */
class UrlRule(
    private val message: String = "Invalid URL",
    private val field: String? = null
) : ValidationRule<String> {
    // Simple URL regex (http/https)
    private val urlRegex = Regex("^(https?://)[\\w.-]+(?:\\.[\\w.-]+)+[/#?]?.*$")
    override fun validate(value: String): ValidationResult {
        return if (!urlRegex.matches(value)) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "url",
                    message = message,
                    field = field
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

/**
 * Rule that checks if a string is the same as another value.
 */
class SameAsRule(
    private val other: () -> String,
    private val message: String = "Values do not match",
    private val field: String? = null
) : ValidationRule<String> {
    override fun validate(value: String): ValidationResult {
        return if (value != other()) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "same_as",
                    message = message,
                    field = field
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

