package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult
import bd.srabbijan.formvalidation.validation.ValidationError

/**
 * Rule that checks if a collection has at least a minimum number of items.
 */
class MinItemsRule<T>(
    private val minItems: Int,
    private val message: String = "Must have at least ",
    private val field: String? = null
) : ValidationRule<Collection<T>> {
    override fun validate(value: Collection<T>): ValidationResult {
        return if (value.size < minItems) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "min_items",
                    message = "$message$minItems items",
                    field = field,
                    params = mapOf("minItems" to minItems)
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

/**
 * Rule that checks if a collection has at most a maximum number of items.
 */
class MaxItemsRule<T>(
    private val maxItems: Int,
    private val message: String = "Must have at most ",
    private val field: String? = null
) : ValidationRule<Collection<T>> {
    override fun validate(value: Collection<T>): ValidationResult {
        return if (value.size > maxItems) {
            ValidationResult.Invalid(
                ValidationError(
                    code = "max_items",
                    message = "$message$maxItems items",
                    field = field,
                    params = mapOf("maxItems" to maxItems)
                )
            )
        } else {
            ValidationResult.Valid
        }
    }
}

