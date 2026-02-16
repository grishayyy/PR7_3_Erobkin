import kotlin.math.sqrt

fun main()
{
    try {
    print("Введите номер варианта (a,б,в,г)")
    val variant = readln()
    print("Введите x")
    val x = readLine()!!.toDouble()
    val y = when (variant)
    {
        "а" -> when {
            x>=-1 && x<=1-> sqrt(1-x*x)
            x>1 -> x-1
            else -> 0.0
        }
        "б" -> when {
            x>=-1 && x<0-> x+1
            x>=0 && x<=3 ->1.0
            x>3 && x<=4 ->4-x
            else -> 0.0
        }
        "в" -> when {
            x>=-1 && x<=0-> x+1
            x>=0 && x<=1 ->1-x
            x>1 && x<=3 ->(x-1)/2
            else ->0.0
        }
        "г" -> when {
            x>=-1 && x<=0-> sqrt(1-(x+1))
            x>0 && x<=1 -> 1.0
            x>2 -> x-1
            else -> 0.0
        }
        else -> {
            println("Неверный вариант")
        return}
    }
    println("f(x) = ${String.format("%.3f",y)}")
    }
    catch (e:Exception)
    {
        println("Неверный ввод данных")}
}