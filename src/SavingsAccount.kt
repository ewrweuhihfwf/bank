class SavingsAccount(
    accountNumber: String,
    ownerName: String
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("გამოტანა ვერ შესრულდა: ლიმიტი 500$ ერთ ტრანზაქციაზე.")
        } else {
            super.withdraw(amount)
        }
    }
}
