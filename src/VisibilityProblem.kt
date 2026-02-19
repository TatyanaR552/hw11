class VisibilityProblem {
    private var running = true

    fun startWriter(): Thread {
        return Thread {

            synchronized(this) {
                running = false
            }
            println("Writer: установил running = false")
        }
    }

    fun startReader(): Thread {
        return Thread {
            println("Reader: начал работу (ждет running = false)")

            while (true) {
                synchronized(this) {
                    if (!running) break
                }
            }

            println("Reader: завершил работу (увидел running = false)")
        }
    }
}

fun main() {

    val problem = VisibilityProblem()

    val readerThread = problem.startReader()
    val writerThread = problem.startWriter()

    readerThread.start()
    writerThread.start()

    readerThread.join()
    writerThread.join()

}