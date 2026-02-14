fun main() {
    print("Введите x: ")
    val x = readLine()!!.toDouble()

    print("Введите y: ")
    val y = readLine()!!.toDouble()

    var u: Double
    var z: Double

    if (x <= y) {
        u = maxOf(x, y)
        z = minOf(x, y)
    } else {
        u = maxOf(x, y)
        z = minOf(x, y)
    }

    println("u = $u")
    println("z = $z")
}