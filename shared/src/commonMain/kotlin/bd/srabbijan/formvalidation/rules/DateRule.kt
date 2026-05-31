package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError
import kotlinx.datetime.LocalDate

/**
 * Rule that checks if a value is a valid date (non-null, optionally within a range).
 */
class DateRule(
    private val min: LocalDate? = null,
    private val max: LocalDate? = null,
    private val message: String = "Invalid date",
    private val field: String? = null
) : ValidationRule<LocalDate?> {
    override fun validate(value: LocalDate?): ValidationResult {
        if (value == null) {
            return ValidationResult.Invalid(
                ValidationError(
                    code = "date",
                    message = message,
                    field = field
                )
            )
        }
        if (min != null && value < min) {
            return ValidationResult.Invalid(
                ValidationError(
                    code = "date_min",
                    message = "Date must be after $min",
                    field = field,
                    params = mapOf("min" to min)
                )
            )
        }
        if (max != null && value > max) {
            return ValidationResult.Invalid(
                ValidationError(
                    code = "date_max",
                    message = "Date must be before $max",
                    field = field,
                    params = mapOf("max" to max)
                )
            )
        }
        return ValidationResult.Valid
    }
}

