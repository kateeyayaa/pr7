fun main() {
    print("Введите длину окружности: ")
    val L = readLine()!!.toDouble()

    val S = L * L / (4 * Math.PI)

    println("Площадь круга = $S")
}
