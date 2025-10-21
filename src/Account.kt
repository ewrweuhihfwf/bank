open class Account(
    val accountNumber: String,
    var ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }
    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("დეპოზიტი წარმატებით შეივსო: $amount$ | ბალანსი: $balance$")
        } else {
            println("დეპოზიტის თანხა უნდა იყოს დადებითი!")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("გამოტანა: $amount$ | ბალანსი: $balance$")
        } else {
            println("გამოტანა ვერ შესრულდა, არასაკმარისი თანხა.")
        }
    }
    fun printInfo() {
        println("ანგარიშის ნომერი: $accountNumber | მფლობელი: $ownerName | ბალანსი: $balance$")
    }
    protected fun getInternalBalance(): Double = balance
    protected fun setInternalBalance(newBalance: Double) {
        balance = newBalance
    }
}
