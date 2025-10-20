fun main() {
    /*
    print("Введите первое число: ")
    val number1 = readln().toInt()
    print("Введите второе число: ")
    val number2 = readln().toInt()
    if (number1 > number2){
        println("Первое число больше ")
    }else if (number1 == number2){
        println("Числа равны:")
    }else{
        println("Второе число больше ")
    }
    val max = if (number1 > number2) number1 else number2
    println("Максимальное число: $max")
    */


//    val age = readln().toInt()
//    val status =  if (age >= 18) "Взрослый" else "Ребенок"
//    println(status)

//    val numbers = 1..100
//    val numbers2 = 100 downTo 1 step 5
//    val symbol = 'a'..'z'
//    for(i in numbers){
//        println(i)
    //}
//    print("Введите порядковый номер месяца (1-12): ")
//    val index = readln().toInt()
//    var month = ""
//    when (index) {
//        1 -> {
//            month = "январь"
//        }
//
//        2 -> {
//            month = "ффевраль"
//        }
//
//        3 -> {
//            month = "март"
//        }
//
//        4 -> {
//            month = "апрель"
//        }
//
//        5 -> {
//            month = "май"
//        }
//
//        6 -> {
//            month = "июнь"
//        }
//
//        7 -> {
//            month = "июль"
//        }
//
//        8 -> {
//            month = "август"
//        }
//
//        9 -> {
//            month = "сентябрь"
//        }
//
//        10 -> {
//            month = "октябрь"
//        }
//
//        11 -> {
//            month = "ноябрь"
//        }
//
//        12 -> {
//            month = "декабрь"
//
//        }
//
//        else -> "отсутствует месяц"
//    };
//    if (index in 1..12) {
//        println("Ваш индекс $index cоответствует месяцу $month")
//    }
//    else{
//        println("Индекс вне диапазона")
//    }

//    print("Введите ваш уровень: ")
//    val level = readln().toInt()
//    print("У вас VIP-статус? (true/false): ")
//    val hasVIP = readln().toBoolean()
//    if((level >= 30 && hasVIP) || level >= 50) {
//        println ("Доступ разрешен! ")
//
//    }else {
//        println ("Доступ запрещен!")
//    }
//    print ("Введите ваш уровень: ")
//    val level = readln().toInt()
//    print ("У вас есть VIP-статус? (true/false): ")
//    val hasVIP = readln().toBoolean()
//
//    print("Введите ваш уровень")
//    val level = readln().toInt()
//    if (level in 1..50){
//        println("Уровень $level соответствует требованиям! вы можете зайти в данж!")
//    }
//    else {
//        println("Высокий уровень! Вход запрещен!")
//    }
//    val deapazon = 'z'..'a'
//    val dip = 5..10
//    val dipp = 10..50 step 3
//    println("$deapazon $dip $dipp")

//    fun main() {
//    println("Начинаем ритуал защиты!")
//    println("Заклинание защиты активировано!")
//    println("Заклинание защиты активировано!")
//    println("Заклинание защиты активировано!")
//    println("Заклинание защиты активировано!")
//    println("Заклинание защиты активировано!")
//    println("Замок защищен!")
//
//
//        println("Начинаем ритуал защиты!")
//
//        repeat(times = 5){
//            println("Заклинание защиты активировано!")
//        }
//        println("Замок защищен!")

//    print("Введите ваш уровень: ")
//    val level = readln().toInt()
//    if (level in 1..50){
//        println("Уровень $level соответствует требованиям! Вы можете зайти в данж!")
//    }else {
//        println("Высокий уровень! Вход запрещён!")
//    }
//    val daysInMonth = listOf(31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31)
//    print("Введите номер месяца (1-12): ")
//    val input = readln().toInt()
//    if (input in 1..12) {
//        val days = daysInMonth[input - 1]
//        println("В этом месяце $days дней.")
//    } else {
//        println("Некорректный номер месяца.")
//    }
//    val languages = listOf("Python", "Kotlin", "C#", "C++", "Java")
//
//    println("Первый элемент: ${languages[0]}")
//    println("Размер списка: ${languages.size}")
//    println("Kotlin в списке: ${"Kotlin" in languages}")
//
//


//    val daysInMonth = listOf(31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31)
//
//    print("Введите номер месяца (1-12): ")
//    val input = readln().toInt()
//
//    if (input in 1..12) {
//        val days = daysInMonth[input - 1]
//        println("В этом месяце $days дней.")
//    } else {
//        println("Некорректный номер месяца.")
//    }


//    val lowerCaseLetter: Char = 'a'
//    val upperCaseLetter: Char = 'Q'
//    val number: Char = '1'
//    val space: Char = ' '
//    val dollar: Char = '$'
//    println("Символы: $lowerCaseLetter, $upperCaseLetter, $number, '$space', $dollar")
//
//
//    val ch = '\u0040'
//    println("Unicode символ: $ch")
//    val charA = 'a'
//    println("Код символа 'a': ${charA.code}")
//    val num = 97
//    println("Символ с кодом 97: ${num.toChar()}")
//
//    print("Введите один символ: ")
//    val inputChar: Char = readln().first()
//    println("Вы ввели: $inputChar")
//
//    val ch1 = 'b'
//    val ch2 = ch1 + 1
//    val ch3 = ch2 - 2
//    println("b + 1 = $ch2, c - 2 = $ch3")
//
//    var ch4 = 'A'
//    ch4 += 10
//    println("A + 10 = $ch4")
//    println("++K = ${++ch4}")
//
//    println("'a' < 'c': ${'a' < 'c'}")
//    println("'x' >= 'z': ${'x' >= 'z'}")
//    println("'D' == 'D': ${'D' == 'D'}")
//    println("'Q' != 'q': ${'Q' != 'q'}")
//    val one = '1'
//    println("'1'.isDigit(): ${one.isDigit()}")
//    println("'1'.isLetter(): ${one.isLetter()}")
//
//    val capital = 'A'
//    val small = 'e'
//    println("'A'.isUpperCase(): ${capital.isUpperCase()}")
//    println("'e'.isLowerCase(): ${small.isLowerCase()}")
//    println("'e'.uppercase(): ${small.uppercase()}")
//    println("'e'.uppercaseChar(): ${small.uppercaseChar()}")


//        // Задание 1
//        print("Введите ваш уровень: ")
//        val level = readln().toInt()
//    var status = ""
//    var bonus = 0
//    when {
//        level < 10 -> {
//            status = "Новичок"
//            bonus = 10
//        }
//        level < 50 -> {
//            status = "Опытный"
//            bonus = 30
//        }
//        else -> {
//            status = "Легенда"
//            bonus = 100
//        }
//    }
//        println("$status! Вы получаете +$bonus HP.")
//        // Задание 2
//        print("Введите ваш возраст: ")
//        val age = readln().toInt()
//
//        val age1 = if (age < 12) {
//            "Вы ребёнок"
//        } else if (age <= 17) {
//            "Вы подросток"
//        } else {
//            "Вы взрослый"
//        }
//        println(age1)
//
//        // Задание 3
//        print("Введите число от 1 до 100: ")
//        val number = readln().toInt()
//
//        if (number in 10..50) {
//            println("Число $number входит в диапазон от 10 до 50")
//        } else {
//            println("Число $number НЕ входит в диапазон от 10 до 50")
//        }
//
//        // Задание 4
//        print("Введите один символ: ")
//        val symvol = readln().first()
//
//        val symvolType = when {
//            symvol.isDigit() -> "Цифра"
//            symvol in 'a'..'z' || symvol in 'A'..'Z' -> "Буква латинского алфавита"
//            symvol == ' ' -> "Пробел"
//            else -> "Спецсимвол"
//        }
//        println("Символ '$symvol' - это $symvolType")
//
//        // Задание 5
//        println("Таблица умножения для 5:")
//        repeat(10) { i ->
//            val a = i + 1
//            println("5 × $a = ${5 * a}")
//        }
//
//        // Задание 6
//        val films = listOf("Интерстеллар", "Начало", "Матрица", "Побег из Шоушенка", "Крестный отец")
//
//        println("\nСписок фильмов:")
//        for (film in films) {
//            println("$film (${film.length} символов)")
//        }
//
    // Задание 7
    print("Введите ваше имя: ")
    val name = readln()
    print("Введите ваш возраст: ")
    val userAge = readln().toInt()
    print("Введите ваш любимый цвет: ")
    val color = readln()

    println("Привет, $name! Тебе $userAge год(а)/лет, и ты любишь $color.")
}
