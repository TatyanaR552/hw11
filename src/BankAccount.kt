class BankAccount(val id: String, var balance: Int) {

    fun transfer(to: BankAccount, amount: Int) {
        val firstLock = if (id < to.id) this else to

        val secondLock = if (id < to.id) to else this

        synchronized(firstLock) {
            synchronized(secondLock) {
                if (balance >= amount) {
                    balance -= amount
                    to.balance += amount
                }
            }
        }
    }
}

fun main() {

    val myCard = BankAccount("1234", 5000)

    println("Баланс: ${myCard.balance}")
    myCard.transfer(myCard, 1000)
    println("Осталось: ${myCard.balance}")
}