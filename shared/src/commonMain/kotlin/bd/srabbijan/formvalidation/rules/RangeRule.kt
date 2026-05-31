package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError

/**
 * Rule that checks if a numeric value is within a specified range (inclusive).
 * @param min The minimum allowed value (inclusive).
 * @param max The maximum allowed value (inclusive).
 * @param message The error message to use if validation fails.
 * @param field Optional field name for error reporting.
 */
class RangeRule<T : Comparable<T>>(
    private val min: T,
    private val max: T,
    private val message: String = "Value must be between ",
    private val field: String? = null
) : ValidationRule<T> {
    override fun validate(value: T): ValidationResult {
        return if (value < min || value > max) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "range",
                    message = "$message$min and $max",
                    field = field,
                    params = mapOf("min" to min, "max" to max)
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

