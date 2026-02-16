import kotlin.math.sqrt

fun main()
{
    print("Введите k")
    val k = readLine()!!.toDouble()
    print("Введите b")
    val b = readLine()!!.toDouble()
    print("Введите a")
    val a = readLine()!!.toDouble()
    if (k == 0.0)
    {
        if (b==0.0)
        {
            println("Нет решний")
        }else {
            val x = a/b
            val y = k*x +b
            println("Одна точка пересечения")
            println("x = $x y = $y")
        }
    } else {
        val D =b*b+4*k*a
        if (D<0)
        {
            println("Точек пересечения нету")
        }
        else if (D == 0.0)
        {
            val x = -b/(2*k)
            val y = k*x+b
            println("Одна точка пересечения")
            println("x = $x y=$y")
        }
        else {
            val x1 = (-b + sqrt(D))/(2*k)
            val x2 = (-b + sqrt(D))/(2*k)
            val y1 = k*x1+b
            val y2 = k*x2+b
            println("Две точки пересечения")
            println("x1 = $x1 y1 = $y1")
            println("x2 = $x2 y2 = $y2")
        }
    }
}