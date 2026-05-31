package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError

/**
 * Rule that checks if a string is not blank (ignores whitespace).
 */
class NotBlankRule(
    private val message: String = "Field must not be blank",
    private val field: String? = null
) : ValidationRule<String> {
    override fun validate(value: String): ValidationResult {
        return if (value.isBlank()) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "not_blank",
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
 * Rule that checks if a string does not exceed a maximum length.
 */
class MaxLengthRule(
    private val maxLength: Int,
    private val message: String = "Maximum length is ",
    private val field: String? = null
) : ValidationRule<String> {
    override fun validate(value: String): ValidationResult {
        return if (value.length > maxLength) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "max_length",
                    message = "$message$maxLength",
                    field = field,
                    params = mapOf("maxLength" to maxLength)
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

