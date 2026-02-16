import kotlin.math.ceil

fun main()
{
    try {
    print("Введите длину окружности")
    val L = readLine()!!.toDouble()
    if (L>0)
    {
        val S = (L*L)/(4*3.14)

        println("Площадь круга = ${String.format("%.3f",S)}")
    }
    else{println("Длина окружности должна быть положительной")}
    }
    catch (e:Exception)
    {
        println("Ошибка")
    }
}
