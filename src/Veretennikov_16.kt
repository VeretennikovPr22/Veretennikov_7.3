fun main() {
    try{
            print("Введите скорость первого автомобиля V1 (км/ч) ")
            val v1 = readLine()!!.toDouble()
            print("Введите скорость второго автомобиля V2 (км/ч) ")
            val v2 = readLine()!!.toDouble()
            print("Введите начальное расстояние S (км) ")
            val s = readLine()!!.toDouble()
            print("Введите время t (ч) ")
            val t = readLine()!!.toDouble()
            when {
                v1 < 0 || v2 < 0 || s< 0 || t < 0 ->
                    println("Ошибка все значения должны быть числами")
                s < 0 ->
                    println("Ошибка расстояние не может быть отрицательным")
                t < 0 ->
                    println("Ошибка время не может быть отрицательным")
                v1 < 0 ->
                    println("Ошибка скорость не может быть отрицательной")
                    v2 < 0 ->
                        println("Ошибка скорость не может быть отрицательной")
                else -> {
                    val speed = v1 + v2
                    val distance = speed * t

                    val finalDistance = when {
                        distance >= s -> 0.0
                        else -> s - distance
                    }
                    println("")
                    println("Через $t ч расстояние между автомобилями $finalDistance км")
                    when {
                        distance >= s -> println("(Автомобили встретились)")
                    }
                }
            }




    }
    catch (e:Exception)
    {
        println("Ошибка")
    }
}
