package ru.stimmax.lesson08.homework
fun main() {
    exercise1("Удача")
    exercise2("Пользователь вошел в систему -> 2021-12-01 09:48:23")
    exercise3("4539 1488 0343 6467")
    exercise4("username@example.com")
    exercise5("C:/Пользователи/Документы/report.txt")
    exercise6("Котлин лучший язык программирования")
}

//1. Преобразование строк
//Создайте функцию, которая будет анализировать входящие фразы и применять к ним различные преобразования, делая текст более ироничным или забавным. Функция должна уметь распознавать ключевые слова или условия и соответственно изменять фразу.

fun exercise1(text: String) {
    //Если фраза содержит слово "невозможно":
    //Преобразование: Замените "невозможно" на "совершенно точно возможно, просто требует времени".
    //Если фраза начинается с "Я не уверен":
    //Преобразование: Добавьте в конец фразы ", но моя интуиция говорит об обратном".
    //Если фраза содержит слово "катастрофа":
    //Преобразование: Замените "катастрофа" на "интересное событие".
    //Если фраза заканчивается на "без проблем":
    //Преобразование: Замените "без проблем" на "с парой интересных вызовов на пути".
    //Если фраза содержит только одно слово:
    //Преобразование: Добавьте перед словом "Иногда," и после слова ", но не всегда".
    //val trash= listOf(" ", ",")

    when {
        text.contains("невозможно") -> println(text.replace("невозможно", "совершенно точно возможно, просто требует времени"))
        text.startsWith("Я не уверен") -> println(text + ", но моя интуиция говорит об обратном")
        text.contains("катастрофа") -> println(text.replace("катастрофа", "интересное событие"))
        text.endsWith("без проблем") -> println(text.replace("без проблем", "с парой интересных вызовов на пути"))
        //!text.trim().contains(trash) -> println("Иногда," + text + ", но не всегда")
        //!text.contains(" ") -> println("Иногда," + text + ", но не всегда")
        !text.trim().contains(" ") && !text.trim().contains(",")-> println("Иногда, " + text + ", но не всегда")
        else -> println(text)
    }
}

fun exercise2(text: String) {
//    2. Извлечение даты из строки лога
//    У вас есть строка лога, например "Пользователь вошел в систему -> 2021-12-01 09:48:23" (данные могут быть любыми, но формат всегда такой). Извлеките отдельно дату и время из этой строки и сразу распечатай их по очереди. Используй indexOf или split для получения правой части сообщения.

    val separator = " -> "
    val separatorIndex = text.indexOf(separator)

    if (separatorIndex != -1) {
        val dateTime = text.substring(separatorIndex + separator.length)
        val spaceIndex = dateTime.indexOf(" ")

        if (spaceIndex != -1) {
            val date = dateTime.substring(0, spaceIndex)
            val time = dateTime.substring(spaceIndex + 1)
            println("Дата: $date")
            println("Время: $time")
        }
    }
}

fun exercise3(text: String) {
//    3. Маскирование личных данных
//    Дана строка с номером кредитной карты, например "4539 1488 0343 6467". Замаскируйте все цифры, кроме последних четырех, символами "*".

    val cleanNumber = text.replace(" ", "")

    if (cleanNumber.length >= 4) {
        val lastFour = cleanNumber.takeLast(4)
        val masked = "*".repeat(cleanNumber.length - 4) + lastFour
        val newCard = masked.chunked(4).toString()
        println(newCard.replace(",", ""))
    } else {
        println("Неверный или короткий номер")
    }
}

fun exercise4(text: String) {
//    4. Форматирование адреса электронной почты.
//    У вас есть электронный адрес, например "username@example.com". Преобразуйте его в строку "username [at] example [dot] com", используя функцию replace()
    if(text.contains("@") && text.contains(".")) {
        val newMail = text.replace("@", " [at] ")
        println(newMail.replace(".", " [dot] "))
    }
    else {
        println("Неверный адрес")
    }

}

fun exercise5(text: String) {
//    5. Извлечение имени файла из пути.
//    Дан путь к файлу, например "C:/Пользователи/Документы/report.txt" или "D:/good.themes/dracula.theme" (может быть любым). Извлеките название файла с расширением.
    val fileName = text.substringAfterLast("/")
    println(fileName)
}

fun exercise6(text: String) {
//    6. Создание аббревиатуры из фразы.
//    У вас есть фраза, например "Котлин лучший язык программирования" (может быть любой с разделителями слов - пробел). Создайте аббревиатуру из начальных букв слов (например, "ООП").
//    Используйте split. Используйте for для перебора слов. Используйте var переменную для накопления первых букв.

    val words = text.split(" ")
    var abbrev = ""

    for (word in words) {
        if (word.isNotBlank()) {
            abbrev += word[0]
        }
    }

    println(abbrev.uppercase())
}