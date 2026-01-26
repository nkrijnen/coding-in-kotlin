package workshop

import kotlin.test.Test
import kotlin.test.assertEquals

class GreeterTest {
    @Test
    fun `greets by name`() {
        assertEquals("Hello, Kotlin fan!", Greeter.greet("Kotlin fan"))
    }
}
