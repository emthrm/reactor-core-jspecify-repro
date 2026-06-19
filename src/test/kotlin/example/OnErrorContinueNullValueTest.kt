package example

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import reactor.core.publisher.Flux

class OnErrorContinueNullValueTest {

    @Test
    fun `onErrorContinue accepts null value when error has no associated upstream value`() {
        assertDoesNotThrow {
            Flux.error<String>(RuntimeException("test"))
                .flatMap { Flux.just(it) }
                .onErrorContinue { _, value ->
                    // `value` is null when the error has no associated upstream value.
                    println("value=$value")
                }
                .blockLast()
        }
    }
}
