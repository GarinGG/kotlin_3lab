// зад 1
//fun main() {
//    var number = 1
//    while (number <= 5) {
//        println("Число: $number")
//        number++
//    }
//}
//
// зад 2
//fun main() {
//    var number = 1
//    while (number <= 10) {
//        println(number)
//        number++
//        if (number == 5) {
//            println("Останавливаемся на $number")
//            break
//        }
//    }
//}
//
//fun main() {
//    var number = 0
//    while (number < 10) {
//        number++
//        if (number == 3) {
//            println("Останавливается на $number")
//            continue
//        }
//        println(number)
//    }
//}
//
//fun main() {
//    println("Напишите что-нибудь (для выхода введите 'выход'):")
//    while (true) {
//        val input = readLine()
//        if (input == "выход") {
//            println("До свидания!")
//            break
//        }
//        println("Вы ввели: $input")
//    }
//}
//
//fun main() {
//    var letter = 'A'
//    while (letter <= 'Z') {
//        print(letter)
//        letter++
//    }
//}
//
// зад 3
//fun main() {
//    var level = 0
//    println("Добро пожаловать в Подземелье!")
//
//    while (level < 5) {
//        println("\nВы на уровне $level.")
//        println("Выберите действие: [1] Вперёд | [2] Осмотреться | [0] Сдаться")
//
//        val input = readLine()
//
//        when (input) {
//            "1" -> {
//                level++
//                println("Вы продвинулись дальше!")
//            }
//            "2" -> {
//                println("Вы осматриваетесь. Тут ничего интересного.")
//                continue
//            }
//            "0" -> {
//                println("Вы сдались. Игра окончена.")
//                break
//            }
//            else -> {
//                println("Неверный ввод. Попробуйте снова.")
//                continue
//            }
//        }
//    }
//
//    if (level == 5) {
//        println("Поздравляем! Вы выбрались из подземелья!")
//    }
//}
//
// зад 4
//fun main() {
//    var number: Int
//    do {
//        print("Введите число больше 10: ")
//        number = readln().toInt()
//    } while (number <= 10)
//    println("Спасибо! Вы ввели $number.")
//}
//
//fun main() {
//    print("Введите пароль: ")
//    var password: String? = readln()
//
//    while (password != "qwerty") {
//        print("Введите пароль: ")
//        password = readln()
//    }
//
//    println("Доступ разрешён!")
//}
//
//fun main() {
//    var password: String?
//
//    do {
//        print("Введите пароль: ")
//        password = readln()
//    } while (password != "qwerty")
//
//    println("Доступ разрешён!")
//}
//
// зад 5
//fun main() {
//    for (i in 1..5) {
//        println("Шаг $i")
//    }
//}
//
//fun main() {
//    val fruits = listOf("apple", "banana", "cherry")
//    for (fruit in fruits) {
//        println("Фрукт: $fruit")
//    }
//}
//
// зад 6
//fun main() {
//    val sentence = "Kotlin is awesome"
//    val words = sentence.split(" ")
//    println(words)
//}
//
//fun main() {
//    print("Введите числа через пробел: ")
//    val input = readln()
//    val numbers = input.split(" ")
//    var sum = 0
//
//    for (number in numbers) {
//        sum += number.toInt()
//    }
//
//    println("Сумма чисел: $sum")
//}
//
// зад 7
//fun main() {
//    print("Введите первое число, знак операции и второе число через пробел: ")
//    val input = readln().split(" ")
//
//    val symbol = input[1]
//    val firstNumber = input[0].toDouble()
//    val secondNumber = input[2].toDouble()
//
//    var result = 0.0
//
//    when (symbol) {
//        "/" -> result = firstNumber / secondNumber
//        "*" -> result = firstNumber * secondNumber
//        "+" -> result = firstNumber + secondNumber
//        "-" -> result = firstNumber - secondNumber
//        else -> println("Некорректный ввод")
//    }
//
//    println("$firstNumber $symbol $secondNumber = $result")
//}
//
//// зад 8
//import kotlin.random.Random
//
//fun main() {
//    println(Random.nextInt())
//}
//
//fun main() {
//    println(Random.nextLong())
//    println(Random.nextFloat())
//    println(Random.nextDouble())
//}
//
//fun main() {
//    val target = Random.nextInt(from = 1, until = 100)
//    println("Угадай число от 1 до 100")
//
//    while (true) {
//        print("Введи число: ")
//        val input = readln().toInt()
//
//        when {
//            input < target -> println("Загаданное число больше.")
//            input > target -> println("Загаданное число меньше.")
//            else -> {
//                println("Поздравляю! Ты угадал число: $target")
//                break
//            }
//        }
//    }
//}
//
//fun main() {
//    val dice1 = Random.nextInt(from = 1, until = 7)
//    val dice2 = Random.nextInt(from = 1, until = 7)
//    val sum = dice1 + dice2
//
//    println("Первый кубик: $dice1")
//    println("Второй кубик: $dice2")
//    println("Сумма: $sum")
//}
//
// зад 9
//fun main() {
//    val part1 = arrayOf("Опытный", "Безумный", "Легендарный", "Скрытый", "Гигачад")
//    val part2 = arrayOf("стрелок", "геймер", "воин", "волшебник", "трейдер")
//    val part3 = arrayOf("из CS60", "на максималках", "из будущего", "в бане у Габена", "с проклятым лугом")
//
//    val rand1 = (Math.random() * part1.size).toInt()
//    val rand2 = (Math.random() * part2.size).toInt()
//    val rand3 = (Math.random() * part3.size).toInt()
//
//    val phrase = "${part1[rand1]} ${part2[rand2]} ${part3[rand3]}"
//    println("Ваш титул: $phrase")
//}

//самостоятельные
//
//import java.util.*
//
//fun main() {
//    val scanner = Scanner(System.`in`)
//
//    // Задание 1
//    val randomNumber = (1..50).random()
//    println("Угадайте число от 1 до 50:")
//    var userGuess = 0
//    while (userGuess != randomNumber) {
//        userGuess = scanner.nextInt()
//        if (userGuess < randomNumber) {
//            println("Больше")
//        } else if (userGuess > randomNumber) {
//            println("Меньше")
//        }
//    }
//    println("Поздравляю! Вы угадали число $randomNumber")
//
//    // Задание 2
//    println("Введите строку:")
//    scanner.nextLine()
//    val text = scanner.nextLine()
//    var glasnyeCount = 0
//    for (char in text) {
//        if (char.toLowerCase() in "aeiouаеёиоуыэюя") {
//            glasnyeCount++
//        }
//    }
//    println("Количество гласных: $glasnyeCount")
//
//    // Задание 3
//    println("Введите число N:")
//    val n = scanner.nextInt()
//    var current = n
//    while (current >= 1) {
//        println(current)
//        current--
//    }
//
//    // Задание 4
//    val letters = "abcdefghijklmnopqrstuvwxyz"
//    val bigLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
//    val digits = "0123456789"
//    val symbols = "!@#$%^&*"
//    val allChars = letters + bigLetters + digits + symbols
//
//    val passwordLength = (8..16).random()
//    var password = ""
//
//    password += letters.random()
//    password += bigLetters.random()
//    password += digits.random()
//    password += symbols.random()
//
//    for (i in 1..(passwordLength - 4)) {
//        password += allChars.random()
//    }
//
//    val passwordArray = password.toCharArray()
//    passwordArray.shuffle()
//    val finalPassword = String(passwordArray)
//    println("Сгенерированный пароль: $finalPassword")
//
//    // Задание 5
//    scanner.nextLine()
//    println("Как тебя зовут?")
//    val name = scanner.nextLine()
//    println("Какой твой любимый цвет?")
//    val color = scanner.nextLine()
//    println("Какая твоя любимая еда?")
//    val food = scanner.nextLine()
//    println("Какой твой любимый фильм?")
//    val film = scanner.nextLine()
//
//    val otzyvy = listOf("Ты крутой!", "Хорошая работа!", "Молодец!", "Отлично!", "Супер!")
//    val randomOtzyv = otzyvy.random()
//
//    println("Имя: $name")
//    println("Любимый цвет: $color")
//    println("Любимая еда: $food")
//    println("Любимый фильм: $film")
//    println(randomOtzyv)
//
//    // Задание 6
//    println("Введите число N:")
//    val n2 = scanner.nextInt()
//    var summa = 0
//    for (i in 1..n2) {
//        summa += i
//    }
//    println("Сумма чисел от 1 до $n2 = $summa")
//
//    // Задание 7
//    println("10 бросков кубика:")
//    for (i in 1..10) {
//        val brosok = (1..6).random()
//        println("Бросок $i: $brosok")
//    }
//
//    // Задание 8
//    val num1 = (0..5).random()
//    val num2 = (0..5).random()
//    val num3 = (0..5).random()
//    println("Результаты слот-машины: $num1 $num2 $num3")
//    if (num1 == num2 && num2 == num3) {
//        println("Джекпот!")
//    }
//
//    // Задание 9
//    var balance = (100..1000).random()
//    println("Начальный баланс: $balance рублей")
//    var day = 1
//    while (balance > 0) {
//        val spisanie = (10..100).random()
//        if (spisanie > balance) {
//            println("День $day: снятие $balance рублей. Счёт пуст.")
//            balance = 0
//        } else {
//            balance -= spisanie
//            println("День $day: снято $spisanie рублей. Остаток: $balance рублей")
//        }
//        day++
//    }
//
//    // Задание 10
//    val daysOfWeek = listOf("Понедельник", "Вторник", "Среда", "Третьник", "Пятница", "Суббота", "Воскресенье")
//    val temperatures = mutableListOf<Int>()
//
//    for (day in daysOfWeek) {
//        val temp = (-10..30).random()
//        temperatures.add(temp)
//        println("$day: $temp°C")
//    }
//
//    println("Дни с температурой ниже нуля:")
//    for (i in daysOfWeek.indices) {
//        if (temperatures[i] < 0) {
//            println("${daysOfWeek[i]}: ${temperatures[i]}°C")
//        }
//    }
//}