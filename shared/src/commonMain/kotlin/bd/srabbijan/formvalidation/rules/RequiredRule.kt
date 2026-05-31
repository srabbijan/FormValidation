package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError

/**
 * Rule that checks if a string is not blank.
 * @param message The error message to use if validation fails.
 * @param field Optional field name for error reporting.
 */
class RequiredRule(
    private val message: String = "Required field",
    private val field: String? = null
) : ValidationRule<String> {
    override fun validate(value: String): ValidationResult {
        return if (value.isBlank()) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "required",
                    message = message,
                    field = field
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}