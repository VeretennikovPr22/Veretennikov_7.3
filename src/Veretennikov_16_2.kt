import kotlin.math.max
import kotlin.math.min

fun main() {
    try{

            print("Введите коэффициент a: ")
            val a = readLine()!!.toDouble()
            print("Введите коэффициент b: ")
            val b =readLine()!!.toDouble()
            print("Введите коэффициент c: ")
            val c = readLine()!!.toDouble()
            print("Введите левую границу u: ")
            val u = readLine()!!.toDouble()
            print("Введите правую границу v: ")
            val v =readLine()!!.toDouble()

                    fun f(x: Double) = a * x * x + b * x + c
                    var maxValue = max(f(u), f(v))
                    var minValue = min(f(u), f(v))
                    when {
                        a != 0.0 -> {
                            val x0 = -b / (2 * a)
                            when (x0) {
                                in u..v -> {
                                    maxValue = max(maxValue, f(x0))
                                    minValue = min(minValue, f(x0))
                                }
                            }
                        }
                    }
                    println("На отрезке [$u, $v]:")
                    println("Максимум: $maxValue")
                    println("Минимум: $minValue")

            }


    catch (e:Exception)
    {
        println("Ошибка")
    }

            }