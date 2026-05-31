package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError
import kotlinx.datetime.LocalDate
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn

/**
 * Rule that checks if a date is in the future.
 */
class FutureRule(
    private val message: String = "Date must be in the future",
    private val field: String? = null
) : ValidationRule<LocalDate> {
    override fun validate(value: LocalDate): ValidationResult {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
        return if (value <= today) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "future",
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
 * Rule that checks if a date is in the past.
 */
class PastRule(
    private val message: String = "Date must be in the past",
    private val field: String? = null
) : ValidationRule<LocalDate> {
    override fun validate(value: LocalDate): ValidationResult {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
        return if (value >= today) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "past",
                    message = message,
                    field = field
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

