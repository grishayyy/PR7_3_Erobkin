fun main()
{
    print("Введите x")
    val x = readLine()!!.toDouble()
    print("Введите y")
    val y = readLine()!!.toDouble()
    print("Введите z")
    val z = readLine()!!.toDouble()
    val U: Double
    if (x<z) {
        if (x>y) {
        U =x
        }
        else{U=y}


    }
    else {
        if (x>y) {
            U =y
        }
        else{U=x}
    }
    println("U = $U")
}