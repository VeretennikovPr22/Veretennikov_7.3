import kotlin.math.abs

fun main() {
    try {

    println("Расчет расстояния при равноускоренном движении")
    println("Формула: S = V0 * t + (a * t^2) / 2")
    println("")
    print("Введите начальную скорость (V0, м/с) ")
    val v0 = readLine()!!.toDouble()
    print("Введите ускорение (a, м/с^2) ")
    val a = readLine()!!.toDouble()
    print("Введите время движения (t, с) ")
    val t = readLine()!!.toDouble()
       if ( v0 < 0 || a < 0 || t < 0 ) {
           print("Ошибка что то меньше нуля")
       }
        else
       {
        val distance = v0 * t + (a * t * t) / 2
        println("")
        println("Результат")
        if (distance < 0) {
            println("Пройденное расстояние (путь) ${(distance)} м")
            println("(Тело двигалось в направлении, противоположном начальной скорости)")
        } else {
            println("Пройденное расстояние: $distance м")
        }
       }
    }
catch (e:Exception)
{
    println("Ошибка")
}
}