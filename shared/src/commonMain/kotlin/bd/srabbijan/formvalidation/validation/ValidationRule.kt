package bd.srabbijan.formvalidation.validation

/**
 * A rule that validates a value of type [T].
 * Returns a [ValidationResult] which may be valid or contain one or more errors.
 */
interface ValidationRule<T> {
    fun validate(value: T): ValidationResult
}