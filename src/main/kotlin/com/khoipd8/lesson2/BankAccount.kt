package main.kotlin.com.khoipd8.lesson2

class BankAccount(private var accNumber: String, private var balance: Long) {

    fun printInfo() {
        println("Số tài khoản: $accNumber")
        println("Số dư: $balance")
    }
}

// Rút gọn -> Convert to primary constructor