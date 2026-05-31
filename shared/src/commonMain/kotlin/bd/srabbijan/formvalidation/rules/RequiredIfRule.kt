package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError

/**
 * Rule that checks if a value is required if a condition is met.
 */
class RequiredIfRule<T>(
    private val condition: () -> Boolean,
    private val message: String = "Field is required",
    private val field: String? = null
) : ValidationRule<T?> {
    override fun validate(value: T?): ValidationResult {
        return if (condition() && (value == null || (value is String && value.isBlank()))) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "required_if",
                    message = message,
                    field = field
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

