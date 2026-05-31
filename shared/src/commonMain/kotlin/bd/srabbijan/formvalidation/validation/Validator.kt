package bd.srabbijan.formvalidation.validation

/**
 * Validator that applies a list of rules to a value.
 * @param rules List of rules to apply.
 * @param failFast If true, returns on first error; if false, aggregates all errors.
 */
class Validator<T>(
    private val rules: List<ValidationRule<T>>,
    private val failFast: Boolean = true
) : ValidationRule<T> {
    override fun validate(value: T): ValidationResult {
        val errors = mutableListOf<ValidationError>()
        for (rule in rules) {
            when (val result = rule.validate(value)) {
                is ValidationResult.Valid -> continue
                is ValidationResult.Invalid -> {
                    errors.addAll(result.errors)
                    if (failFast) return ValidationResult.Invalid(errors)
                }
            }
        }
        return if (errors.isEmpty()) ValidationResult.Valid else ValidationResult.Invalid(errors)
    }
}