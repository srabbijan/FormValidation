package bd.srabbijan.formvalidation.validation

/**
 * Represents the result of a validation operation.
 */
sealed interface ValidationResult {
    /**
     * Indicates the value is valid.
     */
    data object Valid : ValidationResult

    /**
     * Indicates the value is invalid, with one or more errors.
     */
    data class Invalid(val errors: List<ValidationError>) : ValidationResult {
        constructor(error: ValidationError) : this(listOf(error))
    }
}

/**
 * Represents a validation error, with support for error codes, field names, and localization.
 */
data class ValidationError(
    val code: String, // e.g., "required", "min_length"
    val message: String, // Human-readable message (can be localized)
    val field: String? = null, // Optional: field name for field-level errors
    val params: Map<String, Any?> = emptyMap() // Optional: parameters for message formatting/localization
)
