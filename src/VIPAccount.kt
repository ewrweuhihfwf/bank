class VIPAccount(
    accountNumber: String,
    ownerName: String,
    private val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        val balance = getInternalBalance()

        if (totalAmount <= balance) {
            setInternalBalance(balance - totalAmount)
            println("VIP გამოტანა წარმატებით შესრულდა: $amount$ + $transactionFee$(fee) = $totalAmount$ | ბალანსი: ${getBalance()}$")
        } else {
            println("არასაკმარისი თანხა ბალანსზე.")
        }
    }
}
