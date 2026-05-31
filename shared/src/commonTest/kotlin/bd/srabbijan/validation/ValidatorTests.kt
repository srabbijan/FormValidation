package bd.srabbijan.validation

import kotlin.test.Test
import kotlin.test.assertTrue
import kotlin.test.assertEquals

class ValidatorTests {
    data class User(val name: String, val email: String)

    @Test
    fun testNotBlank() {
        val validator = validator<User> {
            User::name {
                custom { if (it.isNotBlank()) valid() else error("not_blank") }
            }
        }
        val result = validator.validate(User("", "test@example.com"))
        assertTrue(result is ValidationResult.Invalid)
    }

    @Test
    fun testValidUser() {
        val validator = validator<User> {
            User::name {
                custom { if (it.isNotBlank()) valid() else error("not_blank") }
            }
        }
        val result = validator.validate(User("Alice", "test@example.com"))
        assertTrue(result is ValidationResult.Valid)
    }

    @Test
    fun testLocalization() {
        val error = ValidationError("not_blank")
        val message = error.localized(DefaultMessageProvider, "es")
        assertEquals("No debe estar vacío", message)
    }
}

