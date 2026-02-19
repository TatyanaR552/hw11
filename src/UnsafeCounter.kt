package homework

import kotlinx.coroutines.*
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class UnsafeCounter {

    private var value = 0
    private val mutex = Mutex()

    suspend fun increment() {
        delay(1)
        mutex.withLock {
            value++
        }
    }

    fun getValue(): Int = value

    suspend fun runConcurrentIncrements(
        coroutineCount: Int = 10,
        incrementsPerCoroutine: Int = 1000
    ): Int = coroutineScope {

        val jobs = List(coroutineCount) {
            launch(Dispatchers.Default) {
                repeat(incrementsPerCoroutine) {
                    increment()
                }
            }
        }

        jobs.joinAll()

        getValue()
    }
}

fun main() = runBlocking {
    val counter = UnsafeCounter()

    val startTime = System.currentTimeMillis()

    val result = counter.runConcurrentIncrements(
        coroutineCount = 10,
        incrementsPerCoroutine = 1000
    )

    val endTime = System.currentTimeMillis()

    println("Результат: $result")
    println("Ожидалось: ${10 * 1000}")
}