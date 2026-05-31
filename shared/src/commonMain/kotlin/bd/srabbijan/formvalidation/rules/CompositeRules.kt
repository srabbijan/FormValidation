package bd.srabbijan.formvalidation.rules

import bd.srabbijan.formvalidation.validation.ValidationRule
import bd.srabbijan.formvalidation.validation.ValidationResult

/**
 * Composes multiple rules with logical AND. All rules must pass for the value to be valid.
 * Aggregates all errors if any rule fails.
 */
class AndRule<T>(
    private val rules: List<ValidationRule<T>>
) : ValidationRule<T> {
    override fun validate(value: T): ValidationResult {
        val errors = mutableListOf<bd.srabbijan.formvalidation.validation.ValidationError>()
        for (rule in rules) {
            when (val result = rule.validate(value)) {
                is ValidationResult.Valid -> continue
                is ValidationResult.Invalid -> errors.addAll(result.errors)
            }
        }
        return if (errors.isEmpty()) ValidationResult.Valid else ValidationResult.Invalid(errors)
    }
}

/**
 * Composes multiple rules with logical OR. Passes if any rule passes.
 * If all rules fail, aggregates all errors.
 */
class OrRule<T>(
    private val rules: List<ValidationRule<T>>
) : ValidationRule<T> {
    override fun validate(value: T): ValidationResult {
        val allErrors = mutableListOf<bd.srabbijan.formvalidation.validation.ValidationError>()
        for (rule in rules) {
            when (val result = rule.validate(value)) {
                is ValidationResult.Valid -> return ValidationResult.Valid
                is ValidationResult.Invalid -> allErrors.addAll(result.errors)
            }
        }
        return ValidationResult.Invalid(allErrors)
    }
}

