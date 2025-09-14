fun main(){
    //задание 1
    val game = "Naruto"
    val num = 7
    val pi1 = 3.14
    val bykva = 'A'
    println(game)
    println(num)
    println(pi1)
    println(bykva)
    //задание 2
    val game1 = "na na na" //одинарные ковычки
    val numf: Float = 3.12f //f-формат
    println(game1) //скобка
    //задание 3
    val pi: Double = 3.14
    val radius: Int = 5
    println(pi * radius * radius)
    //задание 4
    print("Введите ваше имя ")
    val name = readln()
    print("Введите ваш - год рождения ")
    val year = readln().toInt()
    println("$name, вам ${2025 - year} лет")
    //задание 5
    print("Введите число 1 - ")
    val n1 = readln().toInt()
    print("Введите число 2 - ")
    val n2 = readln().toInt()
    println("$n1 + $n2 = ${n1+n2}")
    println("$n1 - $n2 = ${n1-n2}")
    println("$n1 * $n2 = ${n1*n2}")
    //задание 6
    print("Введите число(ex: 123) - ")
    val n3 = readln().toInt()
    val ch1 = n3 / 100
    val ch2 = (n3 /10) % 10
    val ch3 = n3 % 10
    println(ch1 + ch2 + ch3)
    //задание 7
    print("Введите строку-разделитель - ")
    val straz = readln().toString()
    print("Введите строку1 - ")
    val sym1 = readln()
    print("Введите строку2 - ")
    val sym2 = readln()
    print("Введите строку3 - ")
    val sym3 = readln()
    println(sym1+straz+sym2+straz+sym3)
    //задание 8
    print("Введите число - ")
    val chi1 = readln().toInt()
    println(chi1)
    println(chi1 + 1)
    println(chi1 + 2)
    //задание 9
    print("Введите число(ex: 123) - ")
    val n33 = readln().toInt()
    val ch11 = n33 / 100
    val ch22 = (n33 /10) % 10
    val ch33 = n33 % 10
    println("$ch33$ch22$ch11")
    //задание 10
    val number = 457789
    print((number/100) % 10)
}