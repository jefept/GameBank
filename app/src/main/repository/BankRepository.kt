class BankRepository {

    var balance = 10000.0
    val transactions = mutableListOf<Transaction>()

    fun deposit(amount: Double) {
        balance += amount
        transactions.add(Transaction("Deposit", amount, "Today"))
    }

    fun withdraw(amount: Double) {
        balance -= amount
        transactions.add(Transaction("Withdraw", amount, "Today"))
    }
}