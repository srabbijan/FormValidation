package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError

/**
 * Rule that checks if a value is greater than or equal to a minimum value.
 */
class MinRule<T : Comparable<T>>(
    private val min: T,
    private val message: String = "Value must be at least ",
    private val field: String? = null
) : ValidationRule<T> {
    override fun validate(value: T): ValidationResult {
        return if (value < min) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "min",
                    message = "$message$min",
                    field = field,
                    params = mapOf("min" to min)
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

/**
 * Rule that checks if a value is less than or equal to a maximum value.
 */
class MaxRule<T : Comparable<T>>(
    private val max: T,
    private val message: String = "Value must be at most ",
    private val field: String? = null
) : ValidationRule<T> {
    override fun validate(value: T): ValidationResult {
        return if (value > max) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "max",
                    message = "$message$max",
                    field = field,
                    params = mapOf("max" to max)
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

