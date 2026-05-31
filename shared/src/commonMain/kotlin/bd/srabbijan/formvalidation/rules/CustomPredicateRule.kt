package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError

/**
 * Rule that checks a value using a custom predicate.
 * @param predicate The predicate function to apply.
 * @param code The error code to use if validation fails.
 * @param message The error message to use if validation fails.
 * @param field Optional field name for error reporting.
 */
class CustomPredicateRule<T>(
    private val predicate: (T) -> Boolean,
    private val code: String = "custom_predicate",
    private val message: String = "Invalid value",
    private val field: String? = null
) : ValidationRule<T> {
    override fun validate(value: T): ValidationResult {
        return if (!predicate(value)) {
            ValidationResult.Invalid(
                ValidationError(
                    code = code,
                    message = message,
                    field = field
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

