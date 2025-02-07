package main.kotlin.com.khoipd8.lesson2

import java.text.DecimalFormat

fun main() {
    // Obj BankAccount
    val bankAccount = BankAccount("Acc010123456", 9999999999)
    bankAccount.printInfo()

    // Animal - Cat
    val catNa = Cat("na", 2.9f, "White")
    catNa.joinMissCatCatwalk()
    catNa.speak()

    // biểu thức điều kiện
    val result = oddOrEven(200)
    println(result)

    // for
    val friends = listOf("Linh", "Nam", "Mai", "Hoa", "Quang")
    for (friend in friends) print("$friend ")
    println()
    for (index in friends.indices) println("Tên người bạn tại chỉ số $index là ${friends[index]}")

    var total = 0
    val n = 100
    for (i in 2..n) {
        if (i % 2 == 0) {
            total += i
        }
    }
    println("Tổng các số chẵn từ 1 đến $n: $total")

    // while
    var totalWhile = 0
    var number = 1
    while (number <= n) {
        if (number % 2 != 0) {
            totalWhile += number
        }
        number++
    }
    println("Tổng các số lẻ từ 1 đến $n: $totalWhile")

    // when ~ switch in Java 12+
    val month = 11
    println("Tháng $month là ${season(month)}")

    // Các khoảng
    val x = 121
    val length = 130
    if (x in 1..length) {
        println("$x nằm trong đoạn 1 đến $n")
    }
    if (x !in 1..length) {
        println("$x không nằm trong đoạn 1 đến $n")
    }

    // Ta có thể duyệt ngược khoảng với biên độ giảm k đơn vị mỗi lần:
    val start = 20
    val k = 5
    // duyệt ngược từ start xuống 0
    for (x in start downTo 0 step k) {
        println(x)
    }

    // duyệt tăng từ 1 lên n
    for (x in 1..n step 3) {
        println(x)
    }

    // Các tập hợp
    // tạo mảng kiểu Int
    val numberList = arrayOf(1, 2, 3, 4, 5, 6, 9, 8, 7)
    // tạo ArrayList chứa các String
    val frsList = arrayListOf("Nam", "Loan", "Phong", "Ánh")
    // tạo một List các String
    val brands = listOf("Apple", "Samsung", "Testla", "Microsoft", "Meta")

    // Giá trị có thể null và kiểm tra null
    var z: Int? = null // biến x có thể tham chiếu tới null
    z = null
    println("z = $z")
    z = 10
    println("z = $z")

    // Kiểm tra kiểu và ép kiểu tự động


    // print
    print("Hello, Kotlin! ")
    println("Hello, Kotlin!")
    print("Hello, Kotlin!\n")

    // read
    print("Enter full name: ")
    // val -> chỉ gán 1 lần
    val fullName: String = readln()
    println("-> Full Name: $fullName")
    println("-> Full Name in Upper Case: ${fullName.uppercase()}")

    // var -> có thể thay đổi, gán nhiều lần
    var sum: Int = 0
    val a = 20
    val b = 30

    sum = a + b

    // String
    val message = "Hello World!!!"
    println(message.lowercase())

    // $ in String
    println("Tổng $a + $b = ${a + b}")

    println(sum(3.242234, 2.toDouble()))
    val formatter = DecimalFormat("#,###.00")
    println("Tổng 2 số double đúng định dạng: ${formatter.format(sum(221136323.242234, 2.toDouble()))}")
}

fun sum(number1: Double, number2: Double): Double {
    return number1 + number2
}

fun sum(a: Int, b: Int) = a + b

// Kotlin, Unit ~ void
// ko Unit -> default Unit
fun printResult(str: String): Unit {
    println("Giá trị của str: $str")
}

//fun printResult(str: String) {
//    println("Giá trị của str: $str")
//}

fun oddOrEven(number: Int) =
    if (number % 2 == 0) "Số chẵn" else "Số lẻ"

fun season(month: Int): String? =
    when (month) {
        1, 2, 3 -> "Mùa Xuân"
        4, 5, 6 -> "Mùa Hè"
        7, 8, 9 -> "Mùa Thu"
        10, 11 -> "Mùa Đông"
        12 -> "Mùa Đông"
        else -> null
    }

fun getStringLength(obj: Any): Int? {
    if (obj is String) { // nếu obj là đối tượng kiểu String
        return obj.length // tự ép kiểu sang String và return độ dài String
    }
    return null // nếu obj không phải kiểu String thì return null
}

/**
 * fun getStringLength(obj: Any): Int? {
 *     if (obj !is String) { // nếu obj là đối tượng kiểu String
 *         return null // obj không phải kiểu String
 *     }
 *     return obj.length // tự ép kiểu sang String và return độ dài String
 * }
 */