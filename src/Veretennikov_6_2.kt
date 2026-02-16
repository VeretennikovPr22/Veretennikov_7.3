fun main() {
    try {
        {
        }
        print("Введите натуральное трехзначное число K ")
        val input = readLine()
        if (input != null && input.length == 3 && input.all { it.isDigit() }) {
            val k = input.toInt()
            val digit1 = k / 100
            val digit2 = (k / 10) % 10
            val digit3 = k % 10
            println("Цифры числа $digit1, $digit2, $digit3")
            val isIncreasing = digit1 < digit2 && digit2 < digit3
            val isDecreasing = digit1 > digit2 && digit2 > digit3
            if (isIncreasing || isDecreasing) {
                println("Цифры числа $k образуют упорядоченную последовательность")
            } else {
                println("Цифры числа $k не образуют упорядоченную последовательность")
            }

        } else {
            println("Ошибка введите корректное трехзначное число (например 123)")
        }
    }
    catch (e:Exception)
    {
        println("Ошибка")
    }
}
