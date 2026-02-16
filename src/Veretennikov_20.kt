import kotlin.math.max
import kotlin.math.min

fun main() {
    try{
            print("Введите букву графика (а, б, в, г) ")
            val z = readLine()?.lowercase()

            when (z) {
                else -> {
                    print("Введите значение x: ")
                    val x = readLine()!!.toDouble()

                            val y = when (z) {
                                "а" -> when {
                                    x < -2 -> -2.0
                                    x < 0 -> -1.0
                                    x < 2 -> 1.0
                                    x > 3 -> x - 1.0
                                    else -> 2.0
                                }
                                "б" -> when {
                                    x >= -2 && x <=2 -> 1.0
                                    x < -2 -> 0.0
                                    x < 0 -> x + 2.0
                                    x < 2 -> -x + 2.0
                                    else -> 0.0
                                }
                                "в" -> when {
                                    x >= -1 && x <= 0 -> 1.0
                                    x < 0.0 -> x + 1.0
                                    x <= 1.0 -> -x + 1.0
                                    x <= 3.0 -> 0.5 * x - 0.5

                                    else -> x - 2.0
                                }
                                "г" -> when {
                                    x < -3 -> 1.0
                                    x < -1 -> -x - 2.0
                                    x < 1 -> -1.0
                                    x < 3 -> x - 2.0

                                    else -> 1.0
                                }
                                else -> 0.0
                            }
                            println("График ${z}, x = $x → y = $y")
                        }
                    }
                }




    catch (e:Exception)
    {
        println("Ошибка")
    }

}