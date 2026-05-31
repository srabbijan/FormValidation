package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError

/**
 * Rule that checks if a string meets a minimum length.
 * @param minLength The minimum length required.
 * @param message The error message to use if validation fails.
 * @param field Optional field name for error reporting.
 */
class MinLengthRule(
    private val minLength: Int,
    private val message: String = "Minimum length is ",
    private val field: String? = null
) : ValidationRule<String> {
    override fun validate(value: String): ValidationResult {
        return if (value.length < minLength) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "min_length",
                    message = "$message$minLength",
                    field = field,
                    params = mapOf("minLength" to minLength)
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}