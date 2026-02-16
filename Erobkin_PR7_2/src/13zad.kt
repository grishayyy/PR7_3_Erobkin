import kotlin.math.sqrt

fun main()
{
    try {
    println("Введите x1 y1")
    val x1 = readLine()!!.toDouble()
    val y1 = readLine()!!.toDouble()
    println("Введите x2 y2")
    val x2 = readLine()!!.toDouble()
    val y2 = readLine()!!.toDouble()
    println("Введите x3 y3")
    val x3 = readLine()!!.toDouble()
    val y3 = readLine()!!.toDouble()
    val a = sqrt((x2-x1)*(x2-x1)+(y2-y1)*(y2-y1))
    val b = sqrt((x3-x2)*(x3-x2)+(y3-y2)*(y3-y2))
    val c = sqrt((x1-x3)*(x1-x3)+(y1-y3)*(y1-y3))
    if (a+b>c && a+c >b && b+c > a)
    {
        val perimetr = a + b +c
        val p = perimetr/2
        val pl = sqrt(p*(p-a)*(p-b))
        println("Периметр $perimetr")
        println("Площадь $pl")
    } else {
        println("Треугольник с такими координатами не существует")
    }
    }
    catch (e:Exception)
    {
        println("Неккоректный ввод данных")
    }

}