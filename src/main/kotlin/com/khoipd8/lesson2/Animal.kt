package main.kotlin.com.khoipd8.lesson2

// Theo mặc định một lớp là final, để cho phép các lớp khác kế thừa nó, ta cho keyword open vào trước khai báo class.
open class Animal(var name: String) {
    fun speak() {
        println("Tên tôi là: $name")
    }
}

// Kế thừa được thể hiện bằng dấu hai chấm :, phía trước là lớp con phía sau là lớp cha.
class Cat(name: String, var weight: Float, var color: String) : Animal(name) {
    fun joinMissCatCatwalk() {
        println("Mèo $name $weight kg, màu $color đang dự cuộc thi siêu mẫu.")
    }
}