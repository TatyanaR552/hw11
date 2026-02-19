package homework

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay

suspend fun <T, R> parallelTransform(
    items: List<T>,
    transform: suspend (T) -> R
): List<R> = coroutineScope {
    val deferredResults = items.map { element ->
        async {
            transform(element)
        }
    }

    deferredResults.map { it.await() }
}

suspend fun main() {
    val numbers = listOf(1, 2, 3, 4, 5)

    val doubledNumbers = parallelTransform(numbers) { number ->
        delay(1000)
        number * 2
    }

    println(doubledNumbers)
}